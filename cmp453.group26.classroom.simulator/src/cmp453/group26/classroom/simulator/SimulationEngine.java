package cmp453.group26.classroom.simulator;

import cmp453.group26.classroom.simulator.JsonEventLoader.ScenarioInput;
import cmp453.group26.classroom.simulator.JsonEventLoader.SensorEvent;
import cmp453.group26.classroom.simulator.SimulationModel.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Core Digital Twin simulation engine for the Smart Classroom Twin DSL.
 *
 * Implements:
 * - Static model validation before execution (ModelValidator: DC-01..DC-15, WF-01..WF-10)
 * - Strict scenario validation (classroomId, sensorId, sensorType <-> metric match, initial DC-11)
 * - OR-01: Timestamped sensor readings & periodic sensor polls according to measurement intervals
 * - OR-02: Classroom digital state updates from sensor readings
 * - OR-03: Automation rule evaluation (=, >, <, implicit AND, OCCUPANCY_PERCENT)
 * - OR-04: Action execution (PowerAction, SetHvacModeAction, NotifyAction)
 * - OR-05: Temporal conditions with elapsed simulation time and reset on false
 * - OR-06: Structured event logging (console output + JSON log export)
 * - DC-11: Runtime occupancy validation (non-negative integer <= classroom capacity)
 * - Assumption 7: Edge-triggered latch (triggers once per continuous qualifying period)
 */
public class SimulationEngine {

    public static class LogEntry {
        public final int minute;
        public final String time;
        public final String category;
        public final String detail;

        public LogEntry(int minute, String category, String detail) {
            this.minute = minute;
            this.time = SimulationModel.formatTime(minute);
            this.category = category;
            this.detail = detail;
        }
    }

    public static class ClassroomRuntimeState {
        public int occupancy;
        public double temperature;
        public double illuminance;
        public final Map<String, Equipment> equipmentById = new LinkedHashMap<>();
    }

    public static class SimulationResult {
        public final String simulationName;
        public final String scenarioName;
        public final String classroomId;
        public final ClassroomRuntimeState finalState;
        public final List<LogEntry> eventLog = new ArrayList<>();
        public final List<String> triggeredRuleSummary = new ArrayList<>();
        public final List<String> notifications = new ArrayList<>();
        public final List<String> dc11Violations = new ArrayList<>();

        public SimulationResult(String simulationName, String scenarioName, String classroomId, ClassroomRuntimeState finalState) {
            this.simulationName = simulationName;
            this.scenarioName = scenarioName;
            this.classroomId = classroomId;
            this.finalState = finalState;
        }
    }

    /**
     * Validates the model, resolves the simulation matching scenario.classroomId (strictly if specified),
     * and executes the digital twin simulation.
     */
    public static SimulationResult run(CampusTwin twin, ScenarioInput scenario) {
        ModelValidator.validateOrThrow(twin);

        if (twin.simulations.isEmpty()) {
            throw new IllegalArgumentException("Model contains no Simulation configuration.");
        }

        SimulationConfig chosenSim = null;
        if (scenario.classroomId != null && !scenario.classroomId.trim().isEmpty()) {
            String requestedId = scenario.classroomId.trim();
            for (SimulationConfig s : twin.simulations) {
                if (s.classroom != null && requestedId.equals(s.classroom.id)) {
                    chosenSim = s;
                    break;
                }
            }
            if (chosenSim == null) {
                throw new IllegalArgumentException("Scenario classroomId '" + requestedId
                        + "' does not match any Simulation target classroom in the model.");
            }
        } else {
            chosenSim = twin.simulations.get(0);
        }

        return runValidated(twin, chosenSim, scenario);
    }

    /**
     * Executes a specific SimulationConfig against a ScenarioInput JSON payload.
     */
    public static SimulationResult run(CampusTwin twin, SimulationConfig sim, ScenarioInput scenario) {
        ModelValidator.validateOrThrow(twin);
        return runValidated(twin, sim, scenario);
    }

    private static SimulationResult runValidated(CampusTwin twin, SimulationConfig sim, ScenarioInput scenario) {

        Classroom classroom = sim.classroom;
        if (classroom == null) {
            throw new IllegalArgumentException("Simulation '" + sim.name + "' has no target Classroom.");
        }
        if (scenario.classroomId != null && !scenario.classroomId.trim().isEmpty()
                && !scenario.classroomId.trim().equals(classroom.id)) {
            throw new IllegalArgumentException("Scenario classroomId '" + scenario.classroomId
                    + "' does not match simulation classroom '" + classroom.id + "'.");
        }

        // Validate initial occupancy strictly with DC-11 before starting simulation
        if (!isValidOccupancy(scenario.initialState.occupancy, classroom.capacity)) {
            throw new IllegalArgumentException(String.format(Locale.US,
                    "DC-11 VIOLATION in initialState: occupancy=%s is invalid for classroom '%s' (must be integer in [0, %d]).",
                    formatNum(scenario.initialState.occupancy), classroom.id, classroom.capacity));
        }

        // Validate all event sensorIds (required) and sensorType <-> metric compatibility upfront
        for (SensorEvent ev : scenario.events) {
            if (ev.sensorId == null || ev.sensorId.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing or blank sensorId at "
                        + SimulationModel.formatTime(ev.minute) + " for metric " + ev.metric.name() + ".");
            }
            Sensor sensor = classroom.findSensorById(ev.sensorId.trim());
            if (sensor == null) {
                throw new IllegalArgumentException("Invalid sensorId '" + ev.sensorId
                        + "' at " + SimulationModel.formatTime(ev.minute)
                        + ": no such sensor exists in classroom '" + classroom.id + "'.");
            }
            if (!sensor.type.name().equals(ev.metric.name())) {
                throw new IllegalArgumentException("Sensor type mismatch at " + SimulationModel.formatTime(ev.minute)
                        + ": sensor '" + sensor.id + "' has type " + sensor.type.name()
                        + " but event specifies metric " + ev.metric.name() + ".");
            }
        }

        // Collect rules scoped to this classroom
        List<AutomationRule> scopedRules = new ArrayList<>();
        for (AutomationRule r : twin.rules) {
            if (r.classroom != null && classroom.id.equals(r.classroom.id)) {
                scopedRules.add(r);
            }
        }

        // Initialize runtime state (deep copy of equipment so original design-time model is never mutated)
        ClassroomRuntimeState state = new ClassroomRuntimeState();
        for (Equipment eq : classroom.equipment) {
            state.equipmentById.put(eq.id, eq.copy());
        }
        state.occupancy = (int) scenario.initialState.occupancy;
        state.temperature = scenario.initialState.temperature;
        state.illuminance = scenario.initialState.illuminance;

        SimulationResult result = new SimulationResult(sim.name, scenario.scenarioName, classroom.id, state);

        // Print model & scenario header
        printHeader(sim, classroom, scopedRules, scenario);

        log(result, sim.startMinute, "INIT",
                String.format(Locale.US, "Initial state loaded: occupancy=%d/%d, temperature=%.1f C, illuminance=%.1f lux",
                        state.occupancy, classroom.capacity, state.temperature, state.illuminance));

        // Per-condition temporal timers: condition -> minute when it continuously became true (null if currently false)
        Map<Condition, Integer> conditionTrueSince = new HashMap<>();
        // Per-rule edge-trigger latch (Assumption 7): rule -> whether already triggered for current qualifying period
        Map<AutomationRule, Boolean> ruleTriggered = new HashMap<>();
        for (AutomationRule r : scopedRules) {
            ruleTriggered.put(r, false);
        }

        int endMinute = sim.startMinute + sim.durationMinutes;

        // Partition events: ignore out-of-window events with explicit warning
        List<SensorEvent> inWindowEvents = new ArrayList<>();
        for (SensorEvent ev : scenario.events) {
            if (ev.minute < sim.startMinute || ev.minute > endMinute) {
                log(result, sim.startMinute, "OUT_OF_WINDOW",
                        String.format(Locale.US, "Ignored event at %s (%s=%s): outside simulation window [%s, %s].",
                                SimulationModel.formatTime(ev.minute), ev.metric.name(), formatNum(ev.value),
                                SimulationModel.formatTime(sim.startMinute), SimulationModel.formatTime(endMinute)));
            } else {
                inWindowEvents.add(ev);
            }
        }

        int eventCursor = 0;

        // Main discrete-time simulation loop
        for (int t = sim.startMinute; t <= endMinute; t += sim.stepMinutes) {
            // 1. Apply all scheduled JSON sensor events up to current tick t
            List<SensorEvent> tickEvents = new ArrayList<>();
            while (eventCursor < inWindowEvents.size() && inWindowEvents.get(eventCursor).minute <= t) {
                tickEvents.add(inWindowEvents.get(eventCursor));
                eventCursor++;
            }

            Set<String> reportedSensorsThisTick = new HashSet<>();

            for (SensorEvent ev : tickEvents) {
                if (ev.minute != t) {
                    log(result, t, "UNALIGNED_EVENT",
                            String.format(Locale.US, "Event timestamp %s (%s) is not aligned to step interval (%d min); processed at simulation tick %s.",
                                    SimulationModel.formatTime(ev.minute), ev.sensorId, sim.stepMinutes, SimulationModel.formatTime(t)));
                }
                reportedSensorsThisTick.add(ev.sensorId.trim());

                String sensorLabel = ev.sensorId.trim();
                String noteSuffix = (ev.note != null && !ev.note.isEmpty()) ? " (" + ev.note + ")" : "";
                log(result, t, "SENSOR_READING",
                        String.format(Locale.US, "Sensor %s [%s] = %s%s",
                                sensorLabel, ev.metric.name(), formatNum(ev.value), noteSuffix));

                switch (ev.metric) {
                    case OCCUPANCY:
                        if (!isValidOccupancy(ev.value, classroom.capacity)) {
                            String msg = String.format(Locale.US,
                                    "DC-11 VIOLATION: Rejected occupancy reading %s from %s (must be integer in [0, %d]). Keeping occupancy=%d.",
                                    formatNum(ev.value), sensorLabel, classroom.capacity, state.occupancy);
                            result.dc11Violations.add(SimulationModel.formatTime(t) + " - " + msg);
                            log(result, t, "DC11_VIOLATION", msg);
                        } else {
                            int newOcc = (int) ev.value;
                            if (newOcc != state.occupancy) {
                                int oldOcc = state.occupancy;
                                state.occupancy = newOcc;
                                double pct = (state.occupancy * 100.0) / classroom.capacity;
                                log(result, t, "STATE_CHANGE",
                                        String.format(Locale.US, "Classroom %s occupancy: %d -> %d (%.1f%% of capacity %d)",
                                                classroom.id, oldOcc, state.occupancy, pct, classroom.capacity));
                            }
                        }
                        break;
                    case TEMPERATURE:
                        if (Math.abs(ev.value - state.temperature) > 1e-9) {
                            double oldTemp = state.temperature;
                            state.temperature = ev.value;
                            log(result, t, "STATE_CHANGE",
                                    String.format(Locale.US, "Classroom %s temperature: %.1f C -> %.1f C",
                                            classroom.id, oldTemp, state.temperature));
                        }
                        break;
                    case ILLUMINANCE:
                        if (Math.abs(ev.value - state.illuminance) > 1e-9) {
                            double oldLux = state.illuminance;
                            state.illuminance = ev.value;
                            log(result, t, "STATE_CHANGE",
                                    String.format(Locale.US, "Classroom %s illuminance: %.1f lux -> %.1f lux",
                                            classroom.id, oldLux, state.illuminance));
                        }
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported sensor metric: " + ev.metric);
                }
            }

            // 2. Emit periodic SENSOR_POLL readings (OR-01) for every due sensor that did not already have an explicit event at tick t
            int elapsedFromStart = t - sim.startMinute;
            for (Sensor sensor : classroom.sensors) {
                boolean due = sensor.intervalMinutes > 0 && (elapsedFromStart % sensor.intervalMinutes == 0);
                boolean alreadyReported = reportedSensorsThisTick.contains(sensor.id);
                if (due && !alreadyReported) {
                    double val = currentSensorValue(sensor.type, state);
                    result.eventLog.add(new LogEntry(t, "SENSOR_POLL",
                            String.format(Locale.US, "Sensor %s [%s] = %s", sensor.id, sensor.type.name(), formatNum(val))));
                }
            }

            // 3. Evaluate all automation rules scoped to this classroom (OR-03, OR-05, Assumption 7)
            for (AutomationRule rule : scopedRules) {
                boolean allConditionsSatisfied = true;

                for (Condition cond : rule.conditions) {
                    double actual = readMetric(cond.metric, state, classroom.capacity);
                    boolean instantTrue = compare(actual, cond.operator, cond.threshold);

                    if (cond.durationMinutes > 0) {
                        if (instantTrue) {
                            Integer startedAt = conditionTrueSince.get(cond);
                            if (startedAt == null) {
                                conditionTrueSince.put(cond, t);
                                startedAt = t;
                                log(result, t, "TEMPORAL_START",
                                        String.format(Locale.US, "Rule '%s': condition (%s) became true; timer started (0/%d min).",
                                                rule.name, cond.describe(), cond.durationMinutes));
                            }
                            int elapsed = t - startedAt;
                            if (elapsed < cond.durationMinutes) {
                                if (elapsed > 0) {
                                    log(result, t, "TEMPORAL_WAIT",
                                            String.format(Locale.US, "Rule '%s': condition (%s) holds continuously (%d/%d min).",
                                                    rule.name, cond.describe(), elapsed, cond.durationMinutes));
                                }
                                allConditionsSatisfied = false;
                            }
                        } else {
                            if (conditionTrueSince.containsKey(cond)) {
                                conditionTrueSince.remove(cond);
                                log(result, t, "TEMPORAL_RESET",
                                        String.format(Locale.US, "Rule '%s': condition (%s) became false; temporal counter reset to 0 min.",
                                                rule.name, cond.describe()));
                            }
                            allConditionsSatisfied = false;
                        }
                    } else {
                        if (!instantTrue) {
                            allConditionsSatisfied = false;
                        }
                    }
                }

                boolean alreadyTriggered = ruleTriggered.get(rule);
                if (allConditionsSatisfied && !alreadyTriggered) {
                    ruleTriggered.put(rule, true);
                    String triggerSummary = SimulationModel.formatTime(t) + " | " + rule.name;
                    result.triggeredRuleSummary.add(triggerSummary);
                    log(result, t, "RULE_TRIGGERED", "Rule '" + rule.name + "' triggered.");

                    for (Action action : rule.actions) {
                        executeAction(result, state, t, rule, action);
                    }
                } else if (!allConditionsSatisfied && alreadyTriggered) {
                    ruleTriggered.put(rule, false);
                    log(result, t, "RULE_REARMED",
                            "Rule '" + rule.name + "' condition no longer holds; re-armed for future triggers.");
                }
            }
        }

        printFooterSummary(result, classroom);
        return result;
    }

    private static void executeAction(SimulationResult result, ClassroomRuntimeState state, int t, AutomationRule rule, Action action) {
        if (action instanceof PowerAction) {
            PowerAction pa = (PowerAction) action;
            Equipment eq = pa.targetEquipment != null ? state.equipmentById.get(pa.targetEquipment.id) : null;
            if (eq == null) {
                log(result, t, "ERROR", "PowerAction target equipment not found in classroom state.");
                return;
            }
            OperationalState beforeState = eq.state;
            OperationalState afterState = (pa.command == PowerCommand.TURN_ON) ? OperationalState.ACTIVE : OperationalState.INACTIVE;
            eq.state = afterState;
            if (eq.kind == EquipmentKind.HVAC && pa.command == PowerCommand.TURN_OFF) {
                eq.hvacMode = HvacMode.OFF;
            }
            log(result, t, "ACTION_EXECUTED",
                    String.format("%s on %s (%s): state %s -> %s",
                            pa.command.name(), eq.id, eq.kind.name(), beforeState.name(), afterState.name()));

        } else if (action instanceof SetHvacModeAction) {
            SetHvacModeAction ha = (SetHvacModeAction) action;
            Equipment eq = ha.targetEquipment != null ? state.equipmentById.get(ha.targetEquipment.id) : null;
            if (eq == null || eq.kind != EquipmentKind.HVAC) {
                log(result, t, "ERROR", "DC-14 violation at runtime: SetHvacModeAction target is not an HVAC unit.");
                return;
            }
            HvacMode beforeMode = eq.hvacMode;
            OperationalState beforeState = eq.state;
            eq.hvacMode = ha.targetMode;
            eq.state = (ha.targetMode == HvacMode.OFF) ? OperationalState.INACTIVE : OperationalState.ACTIVE;
            log(result, t, "ACTION_EXECUTED",
                    String.format("SET_MODE on %s (HVAC): mode %s -> %s, state %s -> %s",
                            eq.id, beforeMode.name(), eq.hvacMode.name(), beforeState.name(), eq.state.name()));

        } else if (action instanceof NotifyAction) {
            NotifyAction na = (NotifyAction) action;
            String notif = SimulationModel.formatTime(t) + " | [" + rule.name + "] " + na.message;
            result.notifications.add(notif);
            log(result, t, "NOTIFICATION", na.message);
        }
    }

    private static boolean isValidOccupancy(double val, int capacity) {
        return val == Math.floor(val) && !Double.isInfinite(val) && val >= 0 && val <= capacity;
    }

    private static double currentSensorValue(SensorType type, ClassroomRuntimeState state) {
        switch (type) {
            case OCCUPANCY: return state.occupancy;
            case TEMPERATURE: return state.temperature;
            case ILLUMINANCE: return state.illuminance;
            default: return 0.0;
        }
    }

    private static double readMetric(MetricType metric, ClassroomRuntimeState state, int capacity) {
        switch (metric) {
            case OCCUPANCY: return state.occupancy;
            case OCCUPANCY_PERCENT: return capacity > 0 ? (state.occupancy * 100.0) / capacity : 0.0;
            case TEMPERATURE: return state.temperature;
            case ILLUMINANCE: return state.illuminance;
            default: return 0.0;
        }
    }

    private static boolean compare(double actual, ComparisonOp op, double threshold) {
        switch (op) {
            case EQUALS: return Math.abs(actual - threshold) < 1e-9;
            case GREATER_THAN: return actual > threshold;
            case LESS_THAN: return actual < threshold;
            default: return false;
        }
    }

    private static void log(SimulationResult result, int minute, String category, String detail) {
        LogEntry entry = new LogEntry(minute, category, detail);
        result.eventLog.add(entry);
        System.out.printf("[%s] %-16s | %s%n", entry.time, entry.category, entry.detail);
    }

    private static void printHeader(SimulationConfig sim, Classroom c, List<AutomationRule> rules, ScenarioInput scenario) {
        System.out.println("================================================================================");
        System.out.println("  SMART CLASSROOM DIGITAL TWIN SIMULATION");
        System.out.println("================================================================================");
        System.out.printf("  Simulation : %s (%s -> %s, step %d min)%n",
                sim.name, SimulationModel.formatTime(sim.startMinute),
                SimulationModel.formatTime(sim.startMinute + sim.durationMinutes), sim.stepMinutes);
        System.out.printf("  Scenario   : %s%n", scenario.scenarioName);
        System.out.printf("  Classroom  : %s (%s) | Capacity: %d | Floor: %d%n", c.id, c.name, c.capacity, c.floor);
        System.out.print("  Equipment  : ");
        for (int i = 0; i < c.equipment.size(); i++) {
            Equipment eq = c.equipment.get(i);
            String extra = eq.kind == EquipmentKind.HVAC ? ", mode=" + eq.hvacMode : "";
            System.out.print(eq.id + "[" + eq.kind + ", state=" + eq.state + extra + "]");
            if (i < c.equipment.size() - 1) System.out.print(" | ");
        }
        System.out.println();
        System.out.println("  Rules      :");
        for (AutomationRule r : rules) {
            StringBuilder conds = new StringBuilder();
            for (int i = 0; i < r.conditions.size(); i++) {
                if (i > 0) conds.append(" AND ");
                conds.append(r.conditions.get(i).describe());
            }
            StringBuilder acts = new StringBuilder();
            for (int i = 0; i < r.actions.size(); i++) {
                if (i > 0) acts.append(", ");
                acts.append(r.actions.get(i).describe());
            }
            System.out.printf("    - %s: IF (%s) THEN [%s]%n", r.name, conds, acts);
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    private static void printFooterSummary(SimulationResult result, Classroom c) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("  SIMULATION SUMMARY");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf(Locale.US, "  Final Classroom State : occupancy=%d/%d, temperature=%.1f C, illuminance=%.1f lux%n",
                result.finalState.occupancy, c.capacity, result.finalState.temperature, result.finalState.illuminance);
        System.out.print("  Final Equipment State : ");
        int idx = 0;
        for (Equipment eq : result.finalState.equipmentById.values()) {
            String extra = eq.kind == EquipmentKind.HVAC ? ", mode=" + eq.hvacMode : "";
            System.out.print(eq.id + "[" + eq.state + extra + "]");
            if (++idx < result.finalState.equipmentById.size()) System.out.print(" | ");
        }
        System.out.println();
        System.out.println("  Triggered Rules (" + result.triggeredRuleSummary.size() + "):");
        for (String s : result.triggeredRuleSummary) {
            System.out.println("    * " + s);
        }
        if (!result.notifications.isEmpty()) {
            System.out.println("  Notifications (" + result.notifications.size() + "):");
            for (String n : result.notifications) {
                System.out.println("    ! " + n);
            }
        }
        if (!result.dc11Violations.isEmpty()) {
            System.out.println("  DC-11 Runtime Violations (" + result.dc11Violations.size() + "):");
            for (String v : result.dc11Violations) {
                System.out.println("    X " + v);
            }
        }
        System.out.println("================================================================================");
    }

    /**
     * Exports the full OR-06 simulation event log as a clean JSON file.
     */
    public static void writeJsonLog(SimulationResult result, String outputJsonPath) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"simulationName\": \"").append(escapeJson(result.simulationName)).append("\",\n");
        sb.append("  \"scenarioName\": \"").append(escapeJson(result.scenarioName)).append("\",\n");
        sb.append("  \"classroomId\": \"").append(escapeJson(result.classroomId)).append("\",\n");
        sb.append("  \"finalState\": {\n");
        sb.append("    \"occupancy\": ").append(result.finalState.occupancy).append(",\n");
        sb.append("    \"temperature\": ").append(String.format(Locale.US, "%.1f", result.finalState.temperature)).append(",\n");
        sb.append("    \"illuminance\": ").append(String.format(Locale.US, "%.1f", result.finalState.illuminance)).append("\n");
        sb.append("  },\n");
        sb.append("  \"eventLog\": [\n");
        for (int i = 0; i < result.eventLog.size(); i++) {
            LogEntry e = result.eventLog.get(i);
            sb.append("    { \"time\": \"").append(e.time)
              .append("\", \"category\": \"").append(escapeJson(e.category))
              .append("\", \"detail\": \"").append(escapeJson(e.detail)).append("\" }");
            if (i < result.eventLog.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("  ]\n");
        sb.append("}\n");

        Path out = Path.of(outputJsonPath);
        if (out.getParent() != null) {
            Files.createDirectories(out.getParent());
        }
        Files.writeString(out, sb.toString(), StandardCharsets.UTF_8);
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }

    private static String formatNum(double v) {
        if (v == Math.floor(v) && !Double.isInfinite(v)) {
            return String.valueOf((long) v);
        }
        return String.format(Locale.US, "%.1f", v);
    }
}
