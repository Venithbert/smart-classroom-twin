**Submission 2 scenario inputs, expected results and verification record — Group 26**

This document specifies eleven JSON scenarios for testing the Smart Classroom Twin simulation and records the verification results obtained against the standalone Java simulator (`feat/java-simulator`, commit `0d0b11d`). The suite covers the required ENG-101 scenario, comparison boundaries, temporal conditions, rule reactivation, DC-11 occupancy validation and model-dependent execution.

**Execution status:** All eleven JSON scenarios and three model-modification tests have been executed against the Java simulator (`0d0b11d`) via CLI on OpenJDK 25. **Xtext DSL integration, Xtext-to-simulator model handoff, Eclipse EMF/OCL runtime validation and end-to-end Eclipse IDE tests have not been executed yet and remain BLOCKED / NOT RUN.**

**Model and scenario responsibilities**

The baseline model is [eng101-valid.xmi](../cmp453.group26.classroom/examples/eng101-valid.xmi), an instance of the [Ecore metamodel](../cmp453.group26.classroom/model/classroom.ecore). The model supplies classroom capacity, equipment, sensors and measurement intervals, courses, schedules, simulation settings, conditions and actions. JSON supplies initial measurements and timestamped sensor inputs for the selected classroom. Rule definitions and device settings remain in the model.

Each JSON file contains `scenarioName`, `classroomId`, `initialState` and `events`. `initialState` defines initial `occupancy`, `temperature` and `illuminance`. Each event contains `time`, `sensorId`, `metric`, `value` and `note`. Each `sensorId` must belong to the selected classroom, and its sensor type must match `metric`. `note` describes the input and has no execution semantics.

ENG-101 has capacity 120. OS1 measures occupancy, TS1 temperature in Celsius and IS1 illuminance in lux, each with a five-minute interval. The simulation runs from 09:00 to 11:00 in five-minute steps and defines three automation rules.

| Rule | Condition | Action |
|---|---|---|
| R-01 | Occupancy remains zero for ten consecutive minutes. | Switch L1 off (`TURN_OFF`). |
| R-02 | Occupancy > 0 AND temperature > 26°C. | Set AC1 to `COOLING`. |
| R-03 | Occupancy exceeds 90% of classroom capacity. | Generate a capacity warning notification. |

Omitted model attributes use Ecore defaults, including OS1's `OCCUPANCY` type, the `MONDAY` schedule day, zero thresholds and zero condition durations. Initial equipment states are model-defined: equipment defaults to `ACTIVE` and AC1's mode defaults to `OFF`. In simulator revision `0d0b11d`, executing `SetHvacModeAction` sets AC1's state to `ACTIVE` for non-`OFF` modes and `INACTIVE` for `OFF`. No scenario adds an implicit device action or a rule for P1.

Default scenario initial measurements are occupancy 0, temperature 22.0°C and illuminance 300.0 lux. S06 starts at 27.0°C, S10 starts empty without an occupancy event before 09:15, and S11 starts with occupancy -1.

**Required evaluation behavior and DC-11 handling**

The simulation clock continues through the full window after the final JSON event. Measurements retain their last valid value until updated. Temporal conditions measure elapsed simulation time and reset when the condition becomes false. A rule activates once per continuous qualifying period and rearms after its condition becomes false and then true. A valid `initialState` applies at simulation start, including the start of an empty period.

DC-11 requires occupancy to be an integer in `[0, capacity]` for both `initialState` and sensor events. The four files in `invalid/` are syntactically valid JSON with one deliberate occupancy defect each. In simulator revision `0d0b11d`, initial-state and mid-simulation DC-11 violations are handled differently:

- **Initial-state DC-11 violation (`S11`):** Checked before the simulation loop starts. The simulator immediately rejects the run with an `IllegalArgumentException` (`exit code 1`) and does not initialize a fallback occupancy or execute any rules.
- **Mid-simulation event DC-11 violation (`S07`–`S09`):** Checked when the event is processed. The simulator logs a `DC11_VIOLATION`, rejects the invalid reading and retains the previous valid occupancy (`0`), then continues running to completion (`exit code 0`). Because occupancy remains `0` from 09:00, R-01 activates at 09:10 in S07–S09.

Both paths satisfy the core DC-11 requirement that an invalid reading is detected and never accepted as classroom state. Whether mid-simulation DC-11 violations should continue in skip-and-retain mode or terminate the run with a non-zero exit code remains an explicit team policy decision to finalize during integration.

**Scenario catalog**

All event lists below are complete. Initial measurements use the defaults above unless stated otherwise. Counts are given in R-01/R-02/R-03 order for the full 09:00–11:00 run.

| ID and input | Purpose and complete events | Expected behavior | Requirements |
|---|---|---|---|
| S01 [eng101-standard.json](../cmp453.group26.classroom/examples/scenarios/valid/eng101-standard.json) | 09:00 OS1=95, 09:30 TS1=27.0, 10:00 OS1=110, 10:30 OS1=0 | R-02 09:30, R-03 10:00, R-01 10:40 (no 10:40 JSON event). Counts 1/1/1. | Required ENG-101 scenario, R-01–03, retained readings, elapsed time, logging |
| S02 [eng101-alternative.json](../cmp453.group26.classroom/examples/scenarios/valid/eng101-alternative.json) | 09:00 OS1=60, 09:15 TS1=29.0, 09:20 IS1=180.0, 09:45 OS1=109, 10:00 TS1=24.0, 10:15 OS1=0 | R-02 09:15, R-03 09:45, R-01 10:25. No implicit HVAC-OFF at 10:00. Counts 1/1/1. | All sensor types, state updates, reusable automation rules |
| S03 [temperature-boundary.json](../cmp453.group26.classroom/examples/scenarios/valid/temperature-boundary.json) | 09:00 OS1=1, 09:10 TS1=26.0, 09:20 TS1=26.5 | No R-02 at 26.0. One R-02 at 09:20. Counts 0/1/0. | Strict `> 26`, logical AND with nonzero occupancy, single activation |
| S04 [capacity-boundary.json](../cmp453.group26.classroom/examples/scenarios/valid/capacity-boundary.json) | 09:00 OS1=95, 09:10 OS1=108, 09:20 OS1=109, 09:30 OS1=120 | No R-03 at 108 (90.0%). One R-03 at 09:20 (90.8%). None added at 120. Counts 0/0/1. | Strict `> 90%`, floating-point percentage, DC-11 upper bound, single activation |
| S05 [empty-duration-reset.json](../cmp453.group26.classroom/examples/scenarios/valid/empty-duration-reset.json) | 09:00 OS1=95, 09:10 OS1=0, 09:15 OS1=1, 09:20 OS1=0 | Empty timer resets at 09:15; one R-01 at 09:30. Counts 1/0/0. | Ten consecutive empty minutes, timer reset on interruption |
| S06 [rule-retrigger.json](../cmp453.group26.classroom/examples/scenarios/valid/rule-retrigger.json) | Initial temperature **27.0**. 09:00 OS1=110, 09:15 OS1=0, 09:35 OS1=110, 09:50 OS1=0 | R-02 and R-03 at 09:00 and 09:35; R-01 at 09:25 and 10:00. Counts 2/2/2. | One activation per continuous period, rearming for all three rules, retained temperature |
| S07 [occupancy-negative.json](../cmp453.group26.classroom/examples/scenarios/invalid/occupancy-negative.json) | 09:00 OS1=-1 | Detect negative occupancy; never accept -1 as classroom state. | DC-11 non-negative occupancy |
| S08 [occupancy-over-capacity.json](../cmp453.group26.classroom/examples/scenarios/invalid/occupancy-over-capacity.json) | 09:00 OS1=121 | Detect 121 > capacity 120; never accept 121 as classroom state. | DC-11 capacity upper bound |
| S09 [occupancy-fractional.json](../cmp453.group26.classroom/examples/scenarios/invalid/occupancy-fractional.json) | 09:00 OS1=1.5 | Detect fractional occupancy; never accept 1.5 as classroom state. | DC-11 integer occupancy |
| S10 [initial-empty-temperature-retrigger.json](../cmp453.group26.classroom/examples/scenarios/valid/initial-empty-temperature-retrigger.json) | Initial occupancy 0. 09:05 TS1=27.0, 09:15 OS1=95, 09:25 TS1=26.0, 09:35 TS1=27.0 | R-01 at 09:10 (no 09:10 event); no R-02 while empty; R-02 at 09:15 and 09:35 (rearmed at 09:25). Counts 1/2/0. | Initial-state empty timer, R-02 logical AND, temperature-driven rearming |
| S11 [initial-occupancy-negative.json](../cmp453.group26.classroom/examples/scenarios/invalid/initial-occupancy-negative.json) | Initial occupancy **-1**. 09:05 TS1=22.0 | Detect invalid initial occupancy without waiting for an OS1 event; never accept -1. | DC-11 validation of `initialState` |

**Observed simulation results (`feat/java-simulator`, commit `0d0b11d`)**

Each scenario was executed in a separate JVM process against [eng101-valid.xmi](../cmp453.group26.classroom/examples/eng101-valid.xmi) with clean initial runtime state.

| ID | Exit | Observed activations and diagnostics | Observed final state (classroom / equipment) | Result |
|---|---|---|---|---|
| S01 | 0 | 09:30 R-02 (`AC1: OFF -> COOLING`), 10:00 R-03 (notification), 10:30 R-01 timer start, 10:35 wait (5/10 min), 10:40 R-01 (`L1: ACTIVE -> INACTIVE`). Counts 1/1/1. Periodic `SENSOR_POLL` recorded for non-event sensors at every 5-min tick. | `occ=0/120, temp=27.0 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[INACTIVE]`, `AC1[ACTIVE, mode=COOLING]` | **PASS** |
| S02 | 0 | 09:15 R-02, 09:20 `illuminance 300.0 -> 180.0` (no action), 09:45 R-03 (notification), 10:00 R-02 rearmed (no HVAC-OFF), 10:15 R-01 timer start, 10:25 R-01. Counts 1/1/1. | `occ=0/120, temp=24.0 C, illum=180.0 lux`; `P1[ACTIVE]`, `L1[INACTIVE]`, `AC1[ACTIVE, mode=COOLING]` | **PASS** |
| S03 | 0 | No activation at 09:10 (`26.0`). 09:20 R-02 (`26.5 > 26.0`, retained `occ=1`). No further activations. Counts 0/1/0. | `occ=1/120, temp=26.5 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[ACTIVE]`, `AC1[ACTIVE, mode=COOLING]` | **PASS** |
| S04 | 0 | No activation at 09:10 (`108 = 90.0%`). 09:20 R-03 (`109 = 90.8%`, 1 notification). 09:30 `120/120` accepted without second warning. Counts 0/0/1. | `occ=120/120, temp=22.0 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[ACTIVE]`, `AC1[ACTIVE, mode=OFF]` | **PASS** |
| S05 | 0 | 09:10 R-01 timer start, 09:15 `TEMPORAL_RESET` (`occ=1`), 09:20 timer restart, 09:25 wait (5/10 min), 09:30 R-01 (`L1 -> INACTIVE`). Counts 1/0/0. | `occ=0/120, temp=22.0 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[INACTIVE]`, `AC1[ACTIVE, mode=OFF]` | **PASS** |
| S06 | 0 | 09:00 R-02 and R-03, 09:15 rearm + R-01 start, 09:25 R-01, 09:35 R-01 reset/rearm + R-02 and R-03, 09:50 rearm + R-01 start, 10:00 R-01. Action requests logged on repeated triggers (`COOLING -> COOLING`, `INACTIVE -> INACTIVE`). Counts 2/2/2 (2 notifications). | `occ=0/120, temp=27.0 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[INACTIVE]`, `AC1[ACTIVE, mode=COOLING]` | **PASS** |
| S07 | 0 | 09:00 `DC11_VIOLATION`: rejected `-1` from OS1 (`Keeping occupancy=0`). Run continued and triggered R-01 at 09:10. | `occ=0/120, temp=22.0 C, illum=300.0 lux`; `L1[INACTIVE]` | **PASS (DC-11 detection)**¹ |
| S08 | 0 | 09:00 `DC11_VIOLATION`: rejected `121` from OS1 (`Keeping occupancy=0`). Run continued and triggered R-01 at 09:10. | `occ=0/120, temp=22.0 C, illum=300.0 lux`; `L1[INACTIVE]` | **PASS (DC-11 detection)**¹ |
| S09 | 0 | 09:00 `DC11_VIOLATION`: rejected `1.5` from OS1 (`Keeping occupancy=0`). Run continued and triggered R-01 at 09:10. | `occ=0/120, temp=22.0 C, illum=300.0 lux`; `L1[INACTIVE]` | **PASS (DC-11 detection)**¹ |
| S10 | 0 | 09:00 R-01 timer start from `initialState`, 09:05 `TS1=27.0` (no R-02 while empty), 09:10 R-01 (`L1 -> INACTIVE`), 09:15 `OS1=95` (R-01 reset + R-02 #1), 09:25 `TS1=26.0` (R-02 rearm), 09:35 `TS1=27.0` (R-02 #2). Counts 1/2/0. | `occ=95/120, temp=27.0 C, illum=300.0 lux`; `P1[ACTIVE]`, `L1[INACTIVE]`, `AC1[ACTIVE, mode=COOLING]` | **PASS** |
| S11 | 1 | Rejected before simulation start: `IllegalArgumentException: DC-11 VIOLATION in initialState: occupancy=-1 is invalid for classroom 'ENG-101' (must be integer in [0, 120]).` No state accepted and no rules executed. | Simulation aborted before start | **PASS (DC-11 rejection)**¹ |

¹ Invalid-input tests verify DC-11 detection and rejection of illegal occupancy values; they do not represent valid simulation runs.

**Model modification test results (`0d0b11d`)**

To verify that simulation outcomes depend dynamically on the loaded model rather than hard-coded constants, three tests were executed using separate modified XMI copies (leaving [eng101-valid.xmi](../cmp453.group26.classroom/examples/eng101-valid.xmi) unchanged):

| Test | Model change and input | Expected result | Observed result (`0d0b11d`) | Result |
|---|---|---|---|---|
| Temperature threshold mutation | Change R-02 `Condition.threshold` from `26.0` to `28.0`; run S01. | Retained `27.0` does not satisfy `> 28.0`: no R-02 (`AC1` stays `OFF`); R-03 at 10:00, R-01 at 10:40. Counts 1/0/1. | `exit=0`. No R-02 activation (`AC1[ACTIVE, mode=OFF]`). Triggered: 10:00 R-03 (1 notification), 10:40 R-01 (`L1[INACTIVE]`). Counts 1/0/1. | **PASS** |
| Capacity mutation | Change ENG-101 `capacity` from `120` to `130`; run S01. | Enrollment 95 remains valid; 90% boundary is 117 (`> 90%` requires at least 118). S01 peaks at 110 (84.6%), so no R-03; R-02 at 09:30, R-01 at 10:40. Counts 1/1/0. | `exit=0`. 10:00 logged `84.6% of capacity 130`; no R-03 notification. Triggered: 09:30 R-02 (`AC1[ACTIVE, mode=COOLING]`), 10:40 R-01 (`L1[INACTIVE]`). Counts 1/1/0. | **PASS** |
| Custom model identifiers | Separate model with classroom `LAB-204` (capacity 50, window 08:00–09:30), equipment `PRJ-A`/`LGT-A`/`HVAC-A`, sensors `OCC-A`/`TMP-A`/`LUX-A`, rules `LAB-R1` (empty 10 min), `LAB-R2` (`> 24.0°C`), `LAB-R3` (`> 80%`); matching JSON (`08:00 OCC-A=30`, `08:10 TMP-A=25.0`, `08:20 OCC-A=41`, `08:30 OCC-A=0`). | 08:10 `LAB-R2` (`HVAC-A COOLING`), 08:20 `LAB-R3` (82% notification), 08:40 `LAB-R1` (`LGT-A TURN_OFF`). Counts 1/1/1. | `exit=0`. Triggered: 08:10 `LAB-R2` (`HVAC-A[ACTIVE, mode=COOLING]`), 08:20 `LAB-R3` (1 notification), 08:40 `LAB-R1` (`LGT-A[INACTIVE]`). Counts 1/1/1. | **PASS** |

**Overall verification record**

| Verification area | Status | Observed evidence / notes |
|---|---|---|
| JSON syntax, schema and model-reference checks (S01–S11) | **PASS** | All 11 files verified against `classroom.ecore`, `eng101-valid.xmi` and `JsonEventLoader` (`0d0b11d`). |
| Standard scenario event list (S01) | **PASS** | Confirmed exactly 09:00, 09:30, 10:00 and 10:30 events; no synthetic 10:40 event. |
| Standalone Java simulation of valid scenarios (S01–S06, S10) | **PASS** | Executed via CLI against `0d0b11d`; all activation times, counts, actions, state transitions, notifications and `SENSOR_POLL` entries matched expectations. |
| Standalone Java DC-11 validation (S07–S09, S11) | **PASS (detection)** | `S11` aborted before start (`exit 1`); `S07`–`S09` logged `DC11_VIOLATION` and retained `occupancy=0` (`exit 0`). Mid-run abort vs. skip policy to be finalized by the team. |
| Model-dependency tests (threshold, capacity, custom IDs) | **PASS** | Executed against `0d0b11d`; all three runs reflected the modified model parameters and identifiers dynamically. |
| Xtext `.cdsl` parsing and live editor validation | **NOT RUN / BLOCKED** | Requires Eclipse Modeling / Xtext runtime environment and integration with `feat/dsl-xtext`. |
| Xtext-to-simulator model handoff (`.cdsl` → `.xmi` or EMF adapter) | **NOT RUN / BLOCKED** | Export/adapter bridge is not yet implemented and integrated across branches. |
| Eclipse EMF/OCL runtime validation and Eclipse IDE end-to-end execution | **NOT RUN / BLOCKED** | Pending integration and rehearsal in Eclipse IDE; standalone simulator's `ModelValidator` is a pre-flight safeguard and does not replace EMF/OCL validation. |

**Remaining integration items and open decisions**

1. **Xtext-to-simulator integration:** Implement and verify the `.cdsl` → `.xmi` export (or direct EMF adapter) so models edited in the Xtext editor execute directly in the Java simulator and reflect live edits (such as threshold `26.0 → 28.0`).
2. **End-to-end Eclipse verification:** Execute the full demo sequence inside Eclipse IDE, including live Xtext editing, EMF/OCL validation failure demonstration, model export/reload and simulator execution.
3. **Policy confirmations:** Confirm team policy for mid-simulation DC-11 violations (skip-and-retain with `exit 0` vs. abort with non-zero exit), integral-valued decimals such as `95.0`, unaligned event timestamps (currently logged as `UNALIGNED_EVENT` and processed at the next tick) and negative illuminance values.
4. **Additional post-integration checks:** Exercise simultaneous events at the same timestamp, events landing exactly on the 11:00 endpoint and initial-state DC-11 tests for over-capacity and fractional occupancy once integrated.
