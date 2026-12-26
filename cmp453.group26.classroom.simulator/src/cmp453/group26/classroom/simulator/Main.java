package cmp453.group26.classroom.simulator;

import cmp453.group26.classroom.simulator.JsonEventLoader.ScenarioInput;
import cmp453.group26.classroom.simulator.SimulationEngine.SimulationResult;
import cmp453.group26.classroom.simulator.SimulationModel.CampusTwin;

/**
 * Entry point to execute a Smart Classroom Twin simulation directly from an
 * EMF/XMI model file (.xmi / .classroom) and a JSON events file.
 *
 * Usage:
 *   java cmp453.group26.classroom.simulator.Main [modelPath] [eventsJsonPath] [outputLogJsonPath]
 *
 * Defaults (when run directly in Eclipse with no arguments):
 *   modelPath      = ../cmp453.group26.classroom/examples/eng101-valid.xmi
 *   eventsJsonPath = events/eng101-events.json
 *   outputLogPath  = output/eng101-log.json
 */
public class Main {

    public static void main(String[] args) throws Exception {
        String modelPath = args.length >= 1
                ? args[0]
                : "../cmp453.group26.classroom/examples/eng101-valid.xmi";
        String eventsPath = args.length >= 2
                ? args[1]
                : "events/eng101-events.json";
        String outputLogPath = args.length >= 3
                ? args[2]
                : "output/simulation-log.json";

        System.out.println("Loading model  : " + modelPath);
        System.out.println("Loading events : " + eventsPath);

        CampusTwin model = XmiModelLoader.load(modelPath);
        ScenarioInput scenario = JsonEventLoader.load(eventsPath);

        SimulationResult result = SimulationEngine.run(model, scenario);
        SimulationEngine.writeJsonLog(result, outputLogPath);
        System.out.println("JSON event log saved to: " + outputLogPath);
    }
}
