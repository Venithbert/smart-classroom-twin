package cmp453.group26.classroom.simulator;

import cmp453.group26.classroom.simulator.SimulationModel.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Loads any EMF/XMI model conforming to classroom.ecore (including dynamic .xmi
 * models from Submission 1 and Sirius .classroom models) directly into SimulationModel.
 * Respects all EMF default attribute values defined in classroom.ecore.
 */
public class XmiModelLoader {

    private static final Pattern CLASSROOM_REF_PATTERN = Pattern.compile("@classrooms(?:\\.(\\d+))?");
    private static final Pattern EQUIPMENT_REF_PATTERN = Pattern.compile("@classrooms(?:\\.(\\d+))?/@equipment(?:\\.(\\d+))?");

    public static CampusTwin load(String xmiFilePath) throws Exception {
        File file = new File(xmiFilePath);
        if (!file.exists()) {
            throw new IllegalArgumentException("Model file not found: " + file.getAbsolutePath());
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);
        Element root = doc.getDocumentElement();

        CampusTwin twin = new CampusTwin();
        twin.name = getAttr(root, "name", file.getName());

        // 1. Parse Classrooms (with contained Equipment and Sensors)
        for (Element clsEl : directChildren(root, "classrooms")) {
            Classroom c = new Classroom();
            c.id = getAttr(clsEl, "id", "");
            c.name = getAttr(clsEl, "name", "");
            c.capacity = getIntAttr(clsEl, "capacity", 0);
            c.floor = getIntAttr(clsEl, "floor", 0);

            for (Element eqEl : directChildren(clsEl, "equipment")) {
                String xsiType = getXsiType(eqEl);
                EquipmentKind kind;
                if (xsiType.endsWith("Projector")) {
                    kind = EquipmentKind.PROJECTOR;
                } else if (xsiType.endsWith("Light")) {
                    kind = EquipmentKind.LIGHT;
                } else if (xsiType.endsWith("HVAC")) {
                    kind = EquipmentKind.HVAC;
                } else {
                    throw new IllegalArgumentException("Unknown equipment xsi:type: " + xsiType);
                }
                String eqId = getAttr(eqEl, "id", "");
                OperationalState state = OperationalState.valueOf(getAttr(eqEl, "state", "ACTIVE"));
                HvacMode mode = HvacMode.valueOf(getAttr(eqEl, "mode", "OFF"));
                c.equipment.add(new Equipment(eqId, kind, state, mode));
            }

            for (Element sEl : directChildren(clsEl, "sensors")) {
                String sId = getAttr(sEl, "id", "");
                SensorType sType = SensorType.valueOf(getAttr(sEl, "type", "OCCUPANCY"));
                int interval = getIntAttr(sEl, "intervalMinutes", 5);
                c.sensors.add(new Sensor(sId, sType, interval));
            }

            twin.classrooms.add(c);
        }

        // 2. Parse Courses & ScheduleSlots
        for (Element courseEl : directChildren(root, "courses")) {
            Course course = new Course();
            course.code = getAttr(courseEl, "code", "");
            course.name = getAttr(courseEl, "name", "");
            course.enrolledCount = getIntAttr(courseEl, "enrolledCount", 0);

            for (Element slotEl : directChildren(courseEl, "slots")) {
                ScheduleSlot slot = new ScheduleSlot();
                slot.day = DayOfWeek.valueOf(getAttr(slotEl, "day", "MONDAY"));
                slot.startMinute = getIntAttr(slotEl, "startMinute", 0);
                slot.endMinute = getIntAttr(slotEl, "endMinute", 0);
                slot.classroom = resolveClassroom(twin, getAttr(slotEl, "classroom", ""));
                course.slots.add(slot);
            }
            twin.courses.add(course);
        }

        // 3. Parse AutomationRules (with Conditions and Actions)
        for (Element ruleEl : directChildren(root, "rules")) {
            AutomationRule rule = new AutomationRule();
            rule.name = getAttr(ruleEl, "name", "");
            rule.classroom = resolveClassroom(twin, getAttr(ruleEl, "classroom", ""));

            for (Element condEl : directChildren(ruleEl, "conditions")) {
                MetricType metric = MetricType.valueOf(getAttr(condEl, "metric", "OCCUPANCY"));
                ComparisonOp op = ComparisonOp.valueOf(getAttr(condEl, "operator", "EQUALS"));
                double threshold = getDoubleAttr(condEl, "threshold", 0.0);
                int duration = getIntAttr(condEl, "durationMinutes", 0);
                rule.conditions.add(new Condition(metric, op, threshold, duration));
            }

            for (Element actEl : directChildren(ruleEl, "actions")) {
                String xsiType = getXsiType(actEl);
                if (xsiType.endsWith("PowerAction")) {
                    Equipment target = resolveEquipment(twin, getAttr(actEl, "equipment", ""));
                    PowerCommand cmd = PowerCommand.valueOf(getAttr(actEl, "command", "TURN_ON"));
                    rule.actions.add(new PowerAction(target, cmd));
                } else if (xsiType.endsWith("SetHvacModeAction")) {
                    Equipment target = resolveEquipment(twin, getAttr(actEl, "equipment", ""));
                    HvacMode targetMode = HvacMode.valueOf(getAttr(actEl, "targetMode", "OFF"));
                    rule.actions.add(new SetHvacModeAction(target, targetMode));
                } else if (xsiType.endsWith("NotifyAction")) {
                    String msg = getAttr(actEl, "message", "");
                    rule.actions.add(new NotifyAction(msg));
                } else {
                    throw new IllegalArgumentException("Unknown action xsi:type: " + xsiType);
                }
            }

            twin.rules.add(rule);
        }

        // 4. Parse Simulations
        for (Element simEl : directChildren(root, "simulations")) {
            SimulationConfig sim = new SimulationConfig();
            sim.name = getAttr(simEl, "name", "Default Simulation");
            sim.startMinute = getIntAttr(simEl, "startMinute", 540);
            sim.durationMinutes = getIntAttr(simEl, "durationMinutes", 120);
            sim.stepMinutes = getIntAttr(simEl, "stepMinutes", 5);
            sim.classroom = resolveClassroom(twin, getAttr(simEl, "classroom", ""));
            twin.simulations.add(sim);
        }

        return twin;
    }

    private static Classroom resolveClassroom(CampusTwin twin, String ref) {
        if (ref == null || ref.isEmpty()) return null;
        Matcher m = CLASSROOM_REF_PATTERN.matcher(ref);
        if (m.find()) {
            int idx = m.group(1) != null ? Integer.parseInt(m.group(1)) : 0;
            if (idx >= 0 && idx < twin.classrooms.size()) {
                return twin.classrooms.get(idx);
            }
        }
        // Fallback: lookup by classroom ID directly
        return twin.findClassroomById(ref);
    }

    private static Equipment resolveEquipment(CampusTwin twin, String ref) {
        if (ref == null || ref.isEmpty()) return null;
        Matcher m = EQUIPMENT_REF_PATTERN.matcher(ref);
        if (m.find()) {
            int cIdx = m.group(1) != null ? Integer.parseInt(m.group(1)) : 0;
            int eIdx = m.group(2) != null ? Integer.parseInt(m.group(2)) : 0;
            if (cIdx >= 0 && cIdx < twin.classrooms.size()) {
                Classroom c = twin.classrooms.get(cIdx);
                if (eIdx >= 0 && eIdx < c.equipment.size()) {
                    return c.equipment.get(eIdx);
                }
            }
        }
        // Fallback: lookup by equipment ID across classrooms
        for (Classroom c : twin.classrooms) {
            Equipment eq = c.findEquipmentById(ref);
            if (eq != null) return eq;
        }
        return null;
    }

    private static List<Element> directChildren(Element parent, String localName) {
        List<Element> result = new ArrayList<>();
        NodeList nodes = parent.getChildNodes();
        for (int i = 0; i < nodes.getLength(); i++) {
            Node n = nodes.item(i);
            if (n.getNodeType() == Node.ELEMENT_NODE) {
                Element el = (Element) n;
                String name = el.getLocalName() != null ? el.getLocalName() : el.getTagName();
                if (localName.equals(name)) {
                    result.add(el);
                }
            }
        }
        return result;
    }

    private static String getXsiType(Element el) {
        String val = el.getAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "type");
        if (val == null || val.isEmpty()) {
            val = el.getAttribute("xsi:type");
        }
        return val != null ? val : "";
    }

    private static String getAttr(Element el, String name, String defaultVal) {
        if (!el.hasAttribute(name)) return defaultVal;
        String val = el.getAttribute(name);
        return (val == null || val.isEmpty()) ? defaultVal : val;
    }

    private static int getIntAttr(Element el, String name, int defaultVal) {
        if (!el.hasAttribute(name)) return defaultVal;
        String val = el.getAttribute(name);
        return (val == null || val.isEmpty()) ? defaultVal : Integer.parseInt(val.trim());
    }

    private static double getDoubleAttr(Element el, String name, double defaultVal) {
        if (!el.hasAttribute(name)) return defaultVal;
        String val = el.getAttribute(name);
        return (val == null || val.isEmpty()) ? defaultVal : Double.parseDouble(val.trim());
    }
}
