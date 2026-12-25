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
 * Supports the team's agreed JSON schema:
 * {
 *   "scenarioName": "...",
 *   "classroomId": "ENG-101",
 *   "initialState": { "occupancy": 0, "temperature": 22.0, "illuminance": 300.0 },
 *   "events": [
 *     { "time": "09:00", "sensorId": "OS1", "metric": "OCCUPANCY", "value": 95, "note": "..." }
 *   ]
 * }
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

        if (root.containsKey("scenarioName") && root.get("scenarioName") != null) {
            scenario.scenarioName = root.get("scenarioName").toString();
        }
        if (root.containsKey("classroomId") && root.get("classroomId") != null) {
            scenario.classroomId = root.get("classroomId").toString();
        }
        if (root.get("initialState") instanceof Map) {
            Map<String, Object> init = (Map<String, Object>) root.get("initialState");
            scenario.initialState.occupancy = toDouble(init.get("occupancy"), 0.0);
            scenario.initialState.temperature = toDouble(init.get("temperature"), 22.0);
            scenario.initialState.illuminance = toDouble(init.get("illuminance"), 300.0);
        }
        if (root.get("events") instanceof List) {
            List<Object> rawEvents = (List<Object>) root.get("events");
            for (Object item : rawEvents) {
                if (!(item instanceof Map)) {
                    throw new IllegalArgumentException("Each item in 'events' must be a JSON object.");
                }
                Map<String, Object> evMap = (Map<String, Object>) item;
                SensorEvent ev = new SensorEvent();
                ev.minute = parseTimeToMinutes(evMap.containsKey("time") ? evMap.get("time") : evMap.get("minute"));
                ev.sensorId = evMap.get("sensorId") != null ? evMap.get("sensorId").toString().trim() : "";
                String metricStr = evMap.get("metric") != null ? evMap.get("metric").toString().trim().toUpperCase() : "";
                if (metricStr.isEmpty()) {
                    throw new IllegalArgumentException("Event at " + SimulationModel.formatTime(ev.minute) + " is missing 'metric'.");
                }
                ev.metric = MetricType.valueOf(metricStr);
                if (ev.metric == MetricType.OCCUPANCY_PERCENT) {
                    throw new IllegalArgumentException("OCCUPANCY_PERCENT is a derived metric and cannot be provided as a raw sensor event.");
                }
                if (!evMap.containsKey("value") || evMap.get("value") == null) {
                    throw new IllegalArgumentException("Event at " + SimulationModel.formatTime(ev.minute) + " is missing 'value'.");
                }
                ev.value = toDouble(evMap.get("value"), 0.0);
                ev.note = evMap.get("note") != null ? evMap.get("note").toString() : "";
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
        if (raw instanceof Number) {
            int mins = ((Number) raw).intValue();
            if (mins < 0 || mins > 1440) {
                throw new IllegalArgumentException("Event minute out of valid day range [0, 1440]: " + mins);
            }
            return mins;
        }
        String s = raw.toString().trim();
        if (s.contains(":")) {
            String[] parts = s.split(":");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid HH:MM time format: '" + s + "'");
            }
            int hours = Integer.parseInt(parts[0].trim());
            int mins = Integer.parseInt(parts[1].trim());
            if ((hours == 24 && mins == 0)) {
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

    private static double toDouble(Object obj, double defaultVal) {
        if (obj == null) return defaultVal;
        if (obj instanceof Number) return ((Number) obj).doubleValue();
        return Double.parseDouble(obj.toString().trim());
    }

    // --- Minimal recursive-descent JSON parser (RFC 8259 subset) ---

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
            while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
            boolean isFloat = false;
            if (peek('.')) {
                isFloat = true;
                pos++;
                while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
            }
            if (peek('e') || peek('E')) {
                isFloat = true;
                pos++;
                if (peek('+') || peek('-')) pos++;
                while (pos < src.length() && Character.isDigit(src.charAt(pos))) pos++;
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
