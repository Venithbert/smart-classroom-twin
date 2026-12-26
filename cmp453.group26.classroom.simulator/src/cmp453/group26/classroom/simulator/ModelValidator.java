package cmp453.group26.classroom.simulator;

import cmp453.group26.classroom.simulator.SimulationModel.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Validates all static domain constraints (DC-01..DC-15 except runtime DC-11)
 * and well-formedness rules (WF-01..WF-10) on a SimulationModel.CampusTwin
 * before simulation execution begins.
 */
public class ModelValidator {

    public static List<String> validate(CampusTwin twin) {
        List<String> errors = new ArrayList<>();
        if (twin == null) {
            errors.add("Model root (CampusTwin) is null.");
            return errors;
        }

        // DC-01: Unique non-blank classroom IDs
        Set<String> classroomIds = new HashSet<>();
        for (Classroom c : twin.classrooms) {
            if (isBlank(c.id)) {
                errors.add("DC01_UniqueClassroomId: Classroom has missing or blank id.");
            } else if (!classroomIds.add(c.id)) {
                errors.add("DC01_UniqueClassroomId: Duplicate classroom id '" + c.id + "'.");
            }

            // WF-08: Required non-blank classroom name
            if (isBlank(c.name)) {
                errors.add("WF08_RequiredClassroomName: Classroom '" + safe(c.id) + "' has missing or blank name.");
            }

            // DC-02: Positive classroom capacity
            if (c.capacity <= 0) {
                errors.add("DC02_PositiveCapacity: Classroom '" + safe(c.id) + "' capacity must be > 0 (was " + c.capacity + ").");
            }

            // DC-03: Unique non-blank equipment IDs within classroom
            Set<String> eqIds = new HashSet<>();
            for (Equipment eq : c.equipment) {
                if (isBlank(eq.id)) {
                    errors.add("DC03_UniqueEquipmentId: Equipment in classroom '" + safe(c.id) + "' has missing or blank id.");
                } else if (!eqIds.add(eq.id)) {
                    errors.add("DC03_UniqueEquipmentId: Duplicate equipment id '" + eq.id + "' in classroom '" + safe(c.id) + "'.");
                }
                if (eq.kind == null) {
                    errors.add("DC07_ValidEquipmentType: Equipment '" + safe(eq.id) + "' has no valid type.");
                }
            }

            // DC-04 & WF-03: Unique non-blank sensor IDs and positive measurement interval
            Set<String> sensorIds = new HashSet<>();
            for (Sensor s : c.sensors) {
                if (isBlank(s.id)) {
                    errors.add("DC04_UniqueSensorId: Sensor in classroom '" + safe(c.id) + "' has missing or blank id.");
                } else if (!sensorIds.add(s.id)) {
                    errors.add("DC04_UniqueSensorId: Duplicate sensor id '" + s.id + "' in classroom '" + safe(c.id) + "'.");
                }
                if (s.type == null) {
                    errors.add("DC06_ValidSensorType: Sensor '" + safe(s.id) + "' has no valid type.");
                }
                if (s.intervalMinutes <= 0) {
                    errors.add("WF03_PositiveSensorInterval: Sensor '" + safe(s.id) + "' intervalMinutes must be > 0 (was " + s.intervalMinutes + ").");
                }
            }
        }

        // Courses: WF-02, WF-04, WF-09, DC-08, DC-10
        Set<String> courseCodes = new HashSet<>();
        for (Course course : twin.courses) {
            if (isBlank(course.code)) {
                errors.add("WF02_UniqueCourseCode: Course has missing or blank code.");
            } else if (!courseCodes.add(course.code)) {
                errors.add("WF02_UniqueCourseCode: Duplicate course code '" + course.code + "'.");
            }
            if (isBlank(course.name)) {
                errors.add("WF09_RequiredCourseName: Course '" + safe(course.code) + "' has missing or blank name.");
            }
            if (course.enrolledCount < 0) {
                errors.add("WF04_NonNegativeEnrollment: Course '" + safe(course.code) + "' enrolledCount must be >= 0 (was " + course.enrolledCount + ").");
            }
            for (ScheduleSlot slot : course.slots) {
                if (slot.classroom == null) {
                    errors.add("ScheduleSlot in course '" + safe(course.code) + "' has no assigned classroom.");
                } else if (course.enrolledCount > slot.classroom.capacity) {
                    errors.add("DC10_EnrollmentWithinCapacity: Course '" + safe(course.code) + "' enrolledCount ("
                            + course.enrolledCount + ") exceeds classroom '" + safe(slot.classroom.id)
                            + "' capacity (" + slot.classroom.capacity + ").");
                }
                if (slot.startMinute < 0 || slot.endMinute > 1440 || slot.startMinute >= slot.endMinute) {
                    errors.add("DC08_StartBeforeEnd: ScheduleSlot in course '" + safe(course.code)
                            + "' has invalid time range [" + slot.startMinute + ", " + slot.endMinute + "].");
                }
            }
        }

        // DC-09: No overlapping schedules between two different courses in same classroom on same day
        for (int i = 0; i < twin.courses.size(); i++) {
            Course c1 = twin.courses.get(i);
            for (int j = i + 1; j < twin.courses.size(); j++) {
                Course c2 = twin.courses.get(j);
                for (ScheduleSlot s1 : c1.slots) {
                    for (ScheduleSlot s2 : c2.slots) {
                        if (s1.classroom != null && s1.classroom == s2.classroom && s1.day == s2.day) {
                            boolean overlaps = !(s1.endMinute <= s2.startMinute || s2.endMinute <= s1.startMinute);
                            if (overlaps) {
                                errors.add("DC09_NoScheduleConflict: Courses '" + safe(c1.code) + "' and '" + safe(c2.code)
                                        + "' overlap in classroom '" + safe(s1.classroom.id) + "' on " + s1.day + ".");
                            }
                        }
                    }
                }
            }
        }

        // Rules: WF-01, DC-12, DC-13, DC-14, WF-05, WF-07
        Set<String> ruleNames = new HashSet<>();
        for (AutomationRule rule : twin.rules) {
            if (isBlank(rule.name)) {
                errors.add("WF01_UniqueRuleName: AutomationRule has missing or blank name.");
            } else if (!ruleNames.add(rule.name)) {
                errors.add("WF01_UniqueRuleName: Duplicate automation rule name '" + rule.name + "'.");
            }
            if (rule.classroom == null) {
                errors.add("AutomationRule '" + safe(rule.name) + "' has no target classroom.");
            }
            if (rule.conditions.isEmpty()) {
                errors.add("DC12_RuleCompleteness: Rule '" + safe(rule.name) + "' must contain at least one condition.");
            }
            if (rule.actions.isEmpty()) {
                errors.add("DC12_RuleCompleteness: Rule '" + safe(rule.name) + "' must contain at least one action.");
            }
            for (Condition cond : rule.conditions) {
                if (cond.durationMinutes < 0) {
                    errors.add("WF05_ValidConditionParams: Rule '" + safe(rule.name)
                            + "' condition durationMinutes must be >= 0 (was " + cond.durationMinutes + ").");
                }
                if (cond.metric == MetricType.OCCUPANCY_PERCENT && (cond.threshold < 0.0 || cond.threshold > 100.0)) {
                    errors.add("WF05_ValidConditionParams: Rule '" + safe(rule.name)
                            + "' OCCUPANCY_PERCENT threshold must be in [0.0, 100.0] (was " + cond.threshold + ").");
                }
            }
            for (Action act : rule.actions) {
                if (act instanceof PowerAction) {
                    PowerAction pa = (PowerAction) act;
                    if (pa.targetEquipment == null) {
                        errors.add("DC13_ActionTargetsClassroomEquipment: PowerAction in rule '" + safe(rule.name) + "' has no target equipment.");
                    } else if (rule.classroom != null && !rule.classroom.equipment.contains(pa.targetEquipment)) {
                        errors.add("DC13_ActionTargetsClassroomEquipment: PowerAction in rule '" + safe(rule.name)
                                + "' targets equipment '" + safe(pa.targetEquipment.id)
                                + "' not owned by classroom '" + safe(rule.classroom.id) + "'.");
                    }
                } else if (act instanceof SetHvacModeAction) {
                    SetHvacModeAction ha = (SetHvacModeAction) act;
                    if (ha.targetEquipment == null) {
                        errors.add("DC13_ActionTargetsClassroomEquipment: SetHvacModeAction in rule '" + safe(rule.name) + "' has no target equipment.");
                    } else {
                        if (rule.classroom != null && !rule.classroom.equipment.contains(ha.targetEquipment)) {
                            errors.add("DC13_ActionTargetsClassroomEquipment: SetHvacModeAction in rule '" + safe(rule.name)
                                    + "' targets equipment '" + safe(ha.targetEquipment.id)
                                    + "' not owned by classroom '" + safe(rule.classroom.id) + "'.");
                        }
                        if (ha.targetEquipment.kind != EquipmentKind.HVAC) {
                            errors.add("DC14_SetHvacModeTargetsHvac: SetHvacModeAction in rule '" + safe(rule.name)
                                    + "' targets non-HVAC device '" + safe(ha.targetEquipment.id)
                                    + "' (" + ha.targetEquipment.kind + ").");
                        }
                    }
                } else if (act instanceof NotifyAction) {
                    NotifyAction na = (NotifyAction) act;
                    if (isBlank(na.message)) {
                        errors.add("WF07_NonEmptyNotification: NotifyAction in rule '" + safe(rule.name) + "' has missing or blank message.");
                    }
                }
            }
        }

        // Simulations: DC-15, WF-06
        for (SimulationConfig sim : twin.simulations) {
            if (sim.classroom == null) {
                errors.add("Simulation '" + safe(sim.name) + "' has no target classroom.");
            }
            if (sim.durationMinutes <= 0 || sim.stepMinutes <= 0) {
                errors.add("DC15_PositiveSimulationParams: Simulation '" + safe(sim.name)
                        + "' durationMinutes (" + sim.durationMinutes + ") and stepMinutes (" + sim.stepMinutes + ") must be > 0.");
            }
            if (sim.startMinute < 0 || sim.startMinute >= 1440 || (sim.durationMinutes > 0 && sim.stepMinutes > sim.durationMinutes)) {
                errors.add("WF06_ValidSimulationBounds: Simulation '" + safe(sim.name)
                        + "' has invalid startMinute (" + sim.startMinute + ") or stepMinutes > durationMinutes.");
            }
        }

        return errors;
    }

    public static void validateOrThrow(CampusTwin twin) {
        List<String> errors = validate(twin);
        if (!errors.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Model validation failed with ").append(errors.size()).append(" error(s):");
            for (String err : errors) {
                sb.append("\n  - ").append(err);
            }
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static String safe(String s) {
        return s != null ? s : "<null>";
    }
}
