package cmp453.group26.classroom.simulator;

import java.util.ArrayList;
import java.util.List;

/**
 * Plain Java representation of the Smart Classroom Twin metamodel (classroom.ecore).
 * Can be populated directly from an XMI/EMF model via XmiModelLoader,
 * from EMF/Xtext Java objects via an adapter, or from Xtend-generated code.
 */
public class SimulationModel {

    // --- Enumerations (matching classroom.ecore exactly) ---

    public enum OperationalState { ACTIVE, INACTIVE }
    public enum HvacMode { OFF, HEATING, COOLING, AUTOMATIC }
    public enum SensorType { OCCUPANCY, TEMPERATURE, ILLUMINANCE }
    public enum MetricType { OCCUPANCY, OCCUPANCY_PERCENT, TEMPERATURE, ILLUMINANCE }
    public enum ComparisonOp { EQUALS, GREATER_THAN, LESS_THAN }
    public enum PowerCommand { TURN_ON, TURN_OFF }
    public enum DayOfWeek { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }
    public enum EquipmentKind { PROJECTOR, LIGHT, HVAC }

    // --- Model Classes ---

    public static class CampusTwin {
        public String name = "";
        public final List<Classroom> classrooms = new ArrayList<>();
        public final List<Course> courses = new ArrayList<>();
        public final List<AutomationRule> rules = new ArrayList<>();
        public final List<SimulationConfig> simulations = new ArrayList<>();

        public Classroom findClassroomById(String id) {
            for (Classroom c : classrooms) {
                if (id != null && id.equals(c.id)) {
                    return c;
                }
            }
            return null;
        }
    }

    public static class Classroom {
        public String id;
        public String name;
        public int capacity;
        public int floor;
        public final List<Equipment> equipment = new ArrayList<>();
        public final List<Sensor> sensors = new ArrayList<>();

        public Equipment findEquipmentById(String id) {
            for (Equipment e : equipment) {
                if (id != null && id.equals(e.id)) {
                    return e;
                }
            }
            return null;
        }

        public Sensor findSensorById(String id) {
            for (Sensor s : sensors) {
                if (id != null && id.equals(s.id)) {
                    return s;
                }
            }
            return null;
        }
    }

    public static class Equipment {
        public String id;
        public EquipmentKind kind;
        public OperationalState state = OperationalState.ACTIVE;
        public HvacMode hvacMode = HvacMode.OFF; // Used only when kind == HVAC

        public Equipment(String id, EquipmentKind kind, OperationalState state, HvacMode hvacMode) {
            this.id = id;
            this.kind = kind;
            this.state = state != null ? state : OperationalState.ACTIVE;
            this.hvacMode = hvacMode != null ? hvacMode : HvacMode.OFF;
        }

        public Equipment copy() {
            return new Equipment(this.id, this.kind, this.state, this.hvacMode);
        }
    }

    public static class Sensor {
        public String id;
        public SensorType type = SensorType.OCCUPANCY;
        public int intervalMinutes = 5;

        public Sensor(String id, SensorType type, int intervalMinutes) {
            this.id = id;
            this.type = type != null ? type : SensorType.OCCUPANCY;
            this.intervalMinutes = intervalMinutes;
        }
    }

    public static class Course {
        public String code;
        public String name;
        public int enrolledCount;
        public final List<ScheduleSlot> slots = new ArrayList<>();
    }

    public static class ScheduleSlot {
        public DayOfWeek day = DayOfWeek.MONDAY;
        public int startMinute;
        public int endMinute;
        public Classroom classroom;
    }

    public static class AutomationRule {
        public String name;
        public Classroom classroom;
        public final List<Condition> conditions = new ArrayList<>();
        public final List<Action> actions = new ArrayList<>();
    }

    public static class Condition {
        public MetricType metric = MetricType.OCCUPANCY;
        public ComparisonOp operator = ComparisonOp.EQUALS;
        public double threshold = 0.0;
        public int durationMinutes = 0;

        public Condition(MetricType metric, ComparisonOp operator, double threshold, int durationMinutes) {
            this.metric = metric != null ? metric : MetricType.OCCUPANCY;
            this.operator = operator != null ? operator : ComparisonOp.EQUALS;
            this.threshold = threshold;
            this.durationMinutes = durationMinutes;
        }

        public String describe() {
            String opSymbol;
            switch (operator) {
                case EQUALS: opSymbol = "=="; break;
                case GREATER_THAN: opSymbol = ">"; break;
                case LESS_THAN: opSymbol = "<"; break;
                default: opSymbol = operator.name();
            }
            String base = metric.name() + " " + opSymbol + " " + threshold;
            return durationMinutes > 0 ? base + " for " + durationMinutes + " min" : base;
        }
    }

    public static abstract class Action {
        public abstract String describe();
    }

    public static class PowerAction extends Action {
        public Equipment targetEquipment;
        public PowerCommand command = PowerCommand.TURN_ON;

        public PowerAction(Equipment targetEquipment, PowerCommand command) {
            this.targetEquipment = targetEquipment;
            this.command = command != null ? command : PowerCommand.TURN_ON;
        }

        @Override
        public String describe() {
            return command.name() + "(" + (targetEquipment != null ? targetEquipment.id : "null") + ")";
        }
    }

    public static class SetHvacModeAction extends Action {
        public Equipment targetEquipment;
        public HvacMode targetMode = HvacMode.OFF;

        public SetHvacModeAction(Equipment targetEquipment, HvacMode targetMode) {
            this.targetEquipment = targetEquipment;
            this.targetMode = targetMode != null ? targetMode : HvacMode.OFF;
        }

        @Override
        public String describe() {
            return "SET_MODE(" + (targetEquipment != null ? targetEquipment.id : "null") + " -> " + targetMode.name() + ")";
        }
    }

    public static class NotifyAction extends Action {
        public String message;

        public NotifyAction(String message) {
            this.message = message;
        }

        @Override
        public String describe() {
            return "NOTIFY(\"" + message + "\")";
        }
    }

    public static class SimulationConfig {
        public String name;
        public int startMinute;
        public int durationMinutes;
        public int stepMinutes = 5;
        public Classroom classroom;
    }

    public static String formatTime(int minuteOfDay) {
        int h = (minuteOfDay / 60) % 24;
        int m = minuteOfDay % 60;
        return String.format("%02d:%02d", h, m);
    }
}
