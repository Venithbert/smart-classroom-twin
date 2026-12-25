package cmp453.group26.classroom.simulator;

import cmp453.group26.classroom.simulator.SimulationModel.MetricType;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Zero-dependency pure-Java JSON parser for Smart Classroom Twin scenario input files.
 * Strictly validates JSON syntax (no duplicate keys, no trailing content),
 * strict numeric types (rejects null/string/boolean for numbers), required sensorId,
 * valid HH:MM timestamps, and raw sensor metrics.
 */
public class JsonEventLoader {

    public static class InitialState {
        public double occupancy = 0;
        public double temperature = 22.0;
        public double illuminance = 300.0;
    }

    public static class SensorEvent {
        public int minute;
        public String sensorId;
        public MetricType metric;
        public double value;
        public String note;
    }

    public static class ScenarioInput {
        public String scenarioName = "Unnamed Scenario";
        public String classroomId = "";
        public InitialState initialState = new InitialState();
        public final List<SensorEvent> events = new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    public static ScenarioInput load(String jsonFilePath) throws Exception {
        String content = Files.readString(Path.of(jsonFilePath), StandardCharsets.UTF_8);
        SimpleJsonParser parser = new SimpleJsonParser(content);
        Object parsed = parser.parseRoot();
        if (!(parsed instanceof Map)) {
            throw new IllegalArgumentException("JSON root must be an object.");
        }
        Map<String, Object> root = (Map<String, Object>) parsed;
        ScenarioInput scenario = new ScenarioInput();

        if (root.containsKey("scenarioName")) {
            scenario.scenarioName = requireString(root.get("scenarioName"), "scenarioName");
        }
        if (root.containsKey("classroomId")) {
            scenario.classroomId = requireString(root.get("classroomId"), "classroomId");
        }
        if (root.containsKey("initialState")) {
            Object initObj = root.get("initialState");
            if (!(initObj instanceof Map)) {
                throw new IllegalArgumentException("'initialState' must be a JSON object.");
            }
            Map<String, Object> init = (Map<String, Object>) initObj;
            if (init.containsKey("occupancy")) {
                scenario.initialState.occupancy = requireNumber(init.get("occupancy"), "initialState.occupancy");
            }
            if (init.containsKey("temperature")) {
                scenario.initialState.temperature = requireNumber(init.get("temperature"), "initialState.temperature");
            }
            if (init.containsKey("illuminance")) {
                scenario.initialState.illuminance = requireNumber(init.get("illuminance"), "initialState.illuminance");
            }
        }
        if (root.containsKey("events")) {
            Object eventsObj = root.get("events");
            if (!(eventsObj instanceof List)) {
                throw new IllegalArgumentException("'events' must be a JSON array.");
            }
            List<Object> rawEvents = (List<Object>) eventsObj;
            for (int i = 0; i < rawEvents.size(); i++) {
                Object item = rawEvents.get(i);
                if (!(item instanceof Map)) {
                    throw new IllegalArgumentException("Event #" + i + " must be a JSON object.");
                }
                Map<String, Object> evMap = (Map<String, Object>) item;
                SensorEvent ev = new SensorEvent();

                Object timeRaw = evMap.containsKey("time") ? evMap.get("time") : evMap.get("minute");
                ev.minute = parseTimeToMinutes(timeRaw);

                if (!evMap.containsKey("sensorId")) {
                    throw new IllegalArgumentException("Event #" + i + " at " + SimulationModel.formatTime(ev.minute) + " is missing required field 'sensorId'.");
                }
                ev.sensorId = requireNonBlankString(evMap.get("sensorId"), "events[" + i + "].sensorId");

                if (!evMap.containsKey("metric")) {
                    throw new IllegalArgumentException("Event #" + i + " at " + SimulationModel.formatTime(ev.minute) + " is missing required field 'metric'.");
                }
                String metricStr = requireNonBlankString(evMap.get("metric"), "events[" + i + "].metric").toUpperCase();
                ev.metric = MetricType.valueOf(metricStr);
                if (ev.metric == MetricType.OCCUPANCY_PERCENT) {
                    throw new IllegalArgumentException("OCCUPANCY_PERCENT is a derived metric and cannot be provided as a raw sensor event.");
                }

                if (!evMap.containsKey("value")) {
                    throw new IllegalArgumentException("Event #" + i + " at " + SimulationModel.formatTime(ev.minute) + " is missing required field 'value'.");
                }
                ev.value = requireNumber(evMap.get("value"), "events[" + i + "].value");

                if (evMap.containsKey("note") && evMap.get("note") != null) {
                    ev.note = requireString(evMap.get("note"), "events[" + i + "].note");
                } else {
                    ev.note = "";
                }
                scenario.events.add(ev);
            }
        }
        scenario.events.sort(Comparator.comparingInt(e -> e.minute));
        return scenario;
    }

    public static int parseTimeToMinutes(Object raw) {
        if (raw == null) {
            throw new IllegalArgumentException("Event is missing 'time' field.");
        }
        if (raw instanceof Long) {
            long mins = (Long) raw;
            if (mins < 0 || mins > 1440) {
                throw new IllegalArgumentException("Event minute out of valid day range [0, 1440]: " + mins);
            }
            return (int) mins;
        }
        if (raw instanceof Double) {
            throw new IllegalArgumentException("Event minute must be an integer, got decimal: " + raw);
        }
        if (!(raw instanceof String)) {
            throw new IllegalArgumentException("Event 'time' must be a HH:MM string or integer minute.");
        }
        String s = ((String) raw).trim();
        if (s.contains(":")) {
            String[] parts = s.split(":");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid HH:MM time format: '" + s + "'");
            }
            int hours = Integer.parseInt(parts[0].trim());
            int mins = Integer.parseInt(parts[1].trim());
            if (hours == 24 && mins == 0) {
                return 1440;
            }
            if (hours < 0 || hours > 23 || mins < 0 || mins > 59) {
                throw new IllegalArgumentException("Invalid HH:MM time value: '" + s + "'");
            }
            return hours * 60 + mins;
        }
        int mins = Integer.parseInt(s);
        if (mins < 0 || mins > 1440) {
            throw new IllegalArgumentException("Event minute out of valid day range [0, 1440]: " + mins);
        }
        return mins;
    }

    private static double requireNumber(Object obj, String fieldName) {
        if (!(obj instanceof Number)) {
            throw new IllegalArgumentException("Field '" + fieldName + "' must be a JSON number, got: "
                    + (obj == null ? "null" : obj.getClass().getSimpleName() + " (" + obj + ")"));
        }
        double val = ((Number) obj).doubleValue();
        if (Double.isNaN(val) || Double.isInfinite(val)) {
            throw new IllegalArgumentException("Field '" + fieldName + "' must be a finite number.");
        }
        return val;
    }

    private static String requireString(Object obj, String fieldName) {
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException("Field '" + fieldName + "' must be a JSON string, got: "
                    + (obj == null ? "null" : obj.getClass().getSimpleName()));
        }
        return (String) obj;
    }

    private static String requireNonBlankString(Object obj, String fieldName) {
        String s = requireString(obj, fieldName).trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("Field '" + fieldName + "' cannot be blank.");
        }
        return s;
    }

    // --- Strict recursive-descent JSON parser (RFC 8259 subset, rejects duplicate keys) ---

    private static class SimpleJsonParser {
        private final String src;
        private int pos = 0;

        SimpleJsonParser(String src) {
            this.src = src;
        }

        Object parseRoot() {
            Object val = parseValue();
            skipWhitespace();
            if (pos < src.length()) {
                throw new IllegalArgumentException("Unexpected trailing content in JSON at position " + pos);
            }
            return val;
        }

        Object parseValue() {
            skipWhitespace();
            if (pos >= src.length()) {
                throw new IllegalArgumentException("Unexpected end of JSON.");
            }
            char c = src.charAt(pos);
            if (c == '{') return parseObject();
            if (c == '[') return parseArray();
            if (c == '"') return parseString();
            if (c == 't' || c == 'f') return parseBoolean();
            if (c == 'n') return parseNull();
            if (c == '-' || Character.isDigit(c)) return parseNumber();
            throw new IllegalArgumentException("Unexpected char '" + c + "' at position " + pos);
        }

        private Map<String, Object> parseObject() {
            expect('{');
            Map<String, Object> map = new LinkedHashMap<>();
            skipWhitespace();
            if (peek('}')) {
                pos++;
                return map;
            }
            while (true) {
                skipWhitespace();
                String key = parseString();
                if (map.containsKey(key)) {
                    throw new IllegalArgumentException("Duplicate JSON key: '" + key + "'");
                }
                skipWhitespace();
                expect(':');
                Object val = parseValue();
                map.put(key, val);
                skipWhitespace();
                if (peek(',')) {
                    pos++;
                } else {
                    expect('}');
                    break;
                }
            }
            return map;
        }

        private List<Object> parseArray() {
            expect('[');
            List<Object> list = new ArrayList<>();
            skipWhitespace();
            if (peek(']')) {
                pos++;
                return list;
            }
            while (true) {
                list.add(parseValue());
                skipWhitespace();
                if (peek(',')) {
                    pos++;
                } else {
                    expect(']');
                    break;
                }
            }
            return list;
        }

        private String parseString() {
            expect('"');
            StringBuilder sb = new StringBuilder();
            while (pos < src.length()) {
                char c = src.charAt(pos++);
                if (c == '"') return sb.toString();
                if (c == '\\') {
                    if (pos >= src.length()) throw new IllegalArgumentException("Unterminated escape.");
                    char esc = src.charAt(pos++);
                    switch (esc) {
                        case '"': sb.append('"'); break;
                        case '\\': sb.append('\\'); break;
                        case '/': sb.append('/'); break;
                        case 'b': sb.append('\b'); break;
                        case 'f': sb.append('\f'); break;
                        case 'n': sb.append('\n'); break;
                        case 'r': sb.append('\r'); break;
                        case 't': sb.append('\t'); break;
                        case 'u':
                            String hex = src.substring(pos, pos + 4);
                            sb.append((char) Integer.parseInt(hex, 16));
                            pos += 4;
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid escape: \\" + esc);
                    }
                } else {
                    sb.append(c);
                }
            }
            throw new IllegalArgumentException("Unterminated JSON string.");
        }

        private Number parseNumber() {
            int start = pos;
            if (peek('-')) pos++;
            int digitsStart = pos;
            while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
            if (pos == digitsStart) {
                throw new IllegalArgumentException("Invalid JSON number at position " + start);
            }
            boolean isFloat = false;
            if (peek('.')) {
                isFloat = true;
                pos++;
                int fracStart = pos;
                while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
                if (pos == fracStart) {
                    throw new IllegalArgumentException("Invalid JSON decimal number at position " + start);
                }
            }
            if (peek('e') || peek('E')) {
                isFloat = true;
                pos++;
                if (peek('+') || peek('-')) pos++;
                int expStart = pos;
                while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
                if (pos == expStart) {
                    throw new IllegalArgumentException("Invalid JSON exponent at position " + start);
                }
            }
            String numStr = src.substring(start, pos);
            return isFloat ? Double.parseDouble(numStr) : Long.parseLong(numStr);
        }

        private Boolean parseBoolean() {
            if (src.startsWith("true", pos)) {
                pos += 4;
                return Boolean.TRUE;
            }
            if (src.startsWith("false", pos)) {
                pos += 5;
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException("Invalid boolean at position " + pos);
        }

        private Object parseNull() {
            if (src.startsWith("null", pos)) {
                pos += 4;
                return null;
            }
            throw new IllegalArgumentException("Invalid null at position " + pos);
        }

        private void skipWhitespace() {
            while (pos < src.length() && Character.isWhitespace(src.charAt(pos))) pos++;
        }

        private boolean peek(char expected) {
            return pos < src.length() && src.charAt(pos) == expected;
        }

        private void expect(char expected) {
            if (pos >= src.length() || src.charAt(pos) != expected) {
                throw new IllegalArgumentException("Expected '" + expected + "' at position " + pos);
            }
            pos++;
        }
    }
}
