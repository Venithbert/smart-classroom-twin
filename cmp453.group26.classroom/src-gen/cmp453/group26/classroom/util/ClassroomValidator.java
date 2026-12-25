/**
 */
package cmp453.group26.classroom.util;

import cmp453.group26.classroom.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see cmp453.group26.classroom.ClassroomPackage
 * @generated
 */
public class ClassroomValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ClassroomValidator INSTANCE = new ClassroomValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "cmp453.group26.classroom";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC01 Unique Classroom Id' of 'Campus Twin'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CAMPUS_TWIN__DC01_UNIQUE_CLASSROOM_ID = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF01 Unique Rule Name' of 'Campus Twin'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CAMPUS_TWIN__WF01_UNIQUE_RULE_NAME = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF02 Unique Course Code' of 'Campus Twin'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CAMPUS_TWIN__WF02_UNIQUE_COURSE_CODE = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC09 No Schedule Conflict' of 'Campus Twin'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CAMPUS_TWIN__DC09_NO_SCHEDULE_CONFLICT = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC02 Positive Capacity' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC02_POSITIVE_CAPACITY = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF08 Required Classroom Name' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__WF08_REQUIRED_CLASSROOM_NAME = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC03 Unique Equipment Id' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC03_UNIQUE_EQUIPMENT_ID = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC04 Unique Sensor Id' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC04_UNIQUE_SENSOR_ID = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC05 Sensor Belongs To Classroom' of 'Sensor'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SENSOR__DC05_SENSOR_BELONGS_TO_CLASSROOM = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF03 Positive Sensor Interval' of 'Sensor'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SENSOR__WF03_POSITIVE_SENSOR_INTERVAL = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC10 Enrollment Within Capacity' of 'Course'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COURSE__DC10_ENROLLMENT_WITHIN_CAPACITY = 11;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF04 Non Negative Enrollment' of 'Course'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COURSE__WF04_NON_NEGATIVE_ENROLLMENT = 12;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF09 Required Course Name' of 'Course'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COURSE__WF09_REQUIRED_COURSE_NAME = 13;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC08 Start Before End' of 'Schedule Slot'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SCHEDULE_SLOT__DC08_START_BEFORE_END = 14;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF10 Schedule Slot Belongs To Course' of 'Schedule Slot'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SCHEDULE_SLOT__WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE = 15;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC15 Positive Simulation Params' of 'Simulation'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIMULATION__DC15_POSITIVE_SIMULATION_PARAMS = 16;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF06 Valid Simulation Bounds' of 'Simulation'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIMULATION__WF06_VALID_SIMULATION_BOUNDS = 17;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC13 Action Targets Classroom Equipment' of 'Automation Rule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATION_RULE__DC13_ACTION_TARGETS_CLASSROOM_EQUIPMENT = 18;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF05 Valid Condition Params' of 'Condition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CONDITION__WF05_VALID_CONDITION_PARAMS = 19;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'WF07 Non Empty Notification' of 'Notify Action'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int NOTIFY_ACTION__WF07_NON_EMPTY_NOTIFICATION = 20;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC14 Set Hvac Mode Targets Hvac' of 'Set Hvac Mode Action'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SET_HVAC_MODE_ACTION__DC14_SET_HVAC_MODE_TARGETS_HVAC = 21;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 21;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ClassroomValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return ClassroomPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case ClassroomPackage.CAMPUS_TWIN:
			return validateCampusTwin((CampusTwin) value, diagnostics, context);
		case ClassroomPackage.CLASSROOM:
			return validateClassroom((Classroom) value, diagnostics, context);
		case ClassroomPackage.EQUIPMENT:
			return validateEquipment((Equipment) value, diagnostics, context);
		case ClassroomPackage.LIGHT:
			return validateLight((Light) value, diagnostics, context);
		case ClassroomPackage.HVAC:
			return validateHVAC((HVAC) value, diagnostics, context);
		case ClassroomPackage.PROJECTOR:
			return validateProjector((Projector) value, diagnostics, context);
		case ClassroomPackage.SENSOR:
			return validateSensor((Sensor) value, diagnostics, context);
		case ClassroomPackage.COURSE:
			return validateCourse((Course) value, diagnostics, context);
		case ClassroomPackage.SCHEDULE_SLOT:
			return validateScheduleSlot((ScheduleSlot) value, diagnostics, context);
		case ClassroomPackage.SIMULATION:
			return validateSimulation((Simulation) value, diagnostics, context);
		case ClassroomPackage.AUTOMATION_RULE:
			return validateAutomationRule((AutomationRule) value, diagnostics, context);
		case ClassroomPackage.CONDITION:
			return validateCondition((Condition) value, diagnostics, context);
		case ClassroomPackage.ACTION:
			return validateAction((Action) value, diagnostics, context);
		case ClassroomPackage.DEVICE_ACTION:
			return validateDeviceAction((DeviceAction) value, diagnostics, context);
		case ClassroomPackage.NOTIFY_ACTION:
			return validateNotifyAction((NotifyAction) value, diagnostics, context);
		case ClassroomPackage.POWER_ACTION:
			return validatePowerAction((PowerAction) value, diagnostics, context);
		case ClassroomPackage.SET_HVAC_MODE_ACTION:
			return validateSetHvacModeAction((SetHvacModeAction) value, diagnostics, context);
		case ClassroomPackage.OPERATIONAL_STATE:
			return validateOperationalState((OperationalState) value, diagnostics, context);
		case ClassroomPackage.SENSOR_TYPE:
			return validateSensorType((SensorType) value, diagnostics, context);
		case ClassroomPackage.METRIC_TYPE:
			return validateMetricType((MetricType) value, diagnostics, context);
		case ClassroomPackage.DAY_OF_WEEK:
			return validateDayOfWeek((DayOfWeek) value, diagnostics, context);
		case ClassroomPackage.HVAC_MODE:
			return validateHvacMode((HvacMode) value, diagnostics, context);
		case ClassroomPackage.COMPARISON_OP:
			return validateComparisonOp((ComparisonOp) value, diagnostics, context);
		case ClassroomPackage.POWER_COMMAND:
			return validatePowerCommand((PowerCommand) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCampusTwin(CampusTwin campusTwin, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(campusTwin, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCampusTwin_DC09_NoScheduleConflict(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCampusTwin_DC01_UniqueClassroomId(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCampusTwin_WF01_UniqueRuleName(campusTwin, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCampusTwin_WF02_UniqueCourseCode(campusTwin, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC09_NoScheduleConflict constraint of '<em>Campus Twin</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCampusTwin_DC09_NoScheduleConflict(CampusTwin campusTwin, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return campusTwin.DC09_NoScheduleConflict(diagnostics, context);
	}

	/**
	 * Validates the DC01_UniqueClassroomId constraint of '<em>Campus Twin</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCampusTwin_DC01_UniqueClassroomId(CampusTwin campusTwin, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return campusTwin.DC01_UniqueClassroomId(diagnostics, context);
	}

	/**
	 * Validates the WF01_UniqueRuleName constraint of '<em>Campus Twin</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCampusTwin_WF01_UniqueRuleName(CampusTwin campusTwin, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return campusTwin.WF01_UniqueRuleName(diagnostics, context);
	}

	/**
	 * Validates the WF02_UniqueCourseCode constraint of '<em>Campus Twin</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCampusTwin_WF02_UniqueCourseCode(CampusTwin campusTwin, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return campusTwin.WF02_UniqueCourseCode(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom(Classroom classroom, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(classroom, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC04_UniqueSensorId(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC02_PositiveCapacity(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_WF08_RequiredClassroomName(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC03_UniqueEquipmentId(classroom, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC04_UniqueSensorId constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC04_UniqueSensorId(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC04_UniqueSensorId(diagnostics, context);
	}

	/**
	 * Validates the DC02_PositiveCapacity constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC02_PositiveCapacity(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC02_PositiveCapacity(diagnostics, context);
	}

	/**
	 * Validates the WF08_RequiredClassroomName constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_WF08_RequiredClassroomName(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.WF08_RequiredClassroomName(diagnostics, context);
	}

	/**
	 * Validates the DC03_UniqueEquipmentId constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC03_UniqueEquipmentId(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC03_UniqueEquipmentId(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEquipment(Equipment equipment, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(equipment, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLight(Light light, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(light, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateHVAC(HVAC hvac, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(hvac, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProjector(Projector projector, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(projector, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor(Sensor sensor, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(sensor, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSensor_WF03_PositiveSensorInterval(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSensor_DC05_SensorBelongsToClassroom(sensor, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF03_PositiveSensorInterval constraint of '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor_WF03_PositiveSensorInterval(Sensor sensor, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return sensor.WF03_PositiveSensorInterval(diagnostics, context);
	}

	/**
	 * Validates the DC05_SensorBelongsToClassroom constraint of '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor_DC05_SensorBelongsToClassroom(Sensor sensor, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return sensor.DC05_SensorBelongsToClassroom(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse(Course course, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(course, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCourse_WF09_RequiredCourseName(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCourse_DC10_EnrollmentWithinCapacity(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCourse_WF04_NonNegativeEnrollment(course, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF09_RequiredCourseName constraint of '<em>Course</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse_WF09_RequiredCourseName(Course course, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return course.WF09_RequiredCourseName(diagnostics, context);
	}

	/**
	 * Validates the DC10_EnrollmentWithinCapacity constraint of '<em>Course</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse_DC10_EnrollmentWithinCapacity(Course course, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return course.DC10_EnrollmentWithinCapacity(diagnostics, context);
	}

	/**
	 * Validates the WF04_NonNegativeEnrollment constraint of '<em>Course</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse_WF04_NonNegativeEnrollment(Course course, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return course.WF04_NonNegativeEnrollment(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScheduleSlot(ScheduleSlot scheduleSlot, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(scheduleSlot, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateScheduleSlot_WF10_ScheduleSlotBelongsToCourse(scheduleSlot, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateScheduleSlot_DC08_StartBeforeEnd(scheduleSlot, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF10_ScheduleSlotBelongsToCourse constraint of '<em>Schedule Slot</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScheduleSlot_WF10_ScheduleSlotBelongsToCourse(ScheduleSlot scheduleSlot,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return scheduleSlot.WF10_ScheduleSlotBelongsToCourse(diagnostics, context);
	}

	/**
	 * Validates the DC08_StartBeforeEnd constraint of '<em>Schedule Slot</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScheduleSlot_DC08_StartBeforeEnd(ScheduleSlot scheduleSlot, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return scheduleSlot.DC08_StartBeforeEnd(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation(Simulation simulation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(simulation, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSimulation_WF06_ValidSimulationBounds(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSimulation_DC15_PositiveSimulationParams(simulation, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF06_ValidSimulationBounds constraint of '<em>Simulation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation_WF06_ValidSimulationBounds(Simulation simulation, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return simulation.WF06_ValidSimulationBounds(diagnostics, context);
	}

	/**
	 * Validates the DC15_PositiveSimulationParams constraint of '<em>Simulation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation_DC15_PositiveSimulationParams(Simulation simulation, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return simulation.DC15_PositiveSimulationParams(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomationRule(AutomationRule automationRule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(automationRule, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutomationRule_DC13_ActionTargetsClassroomEquipment(automationRule, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC13_ActionTargetsClassroomEquipment constraint of '<em>Automation Rule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomationRule_DC13_ActionTargetsClassroomEquipment(AutomationRule automationRule,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return automationRule.DC13_ActionTargetsClassroomEquipment(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCondition(Condition condition, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(condition, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(condition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCondition_WF05_ValidConditionParams(condition, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF05_ValidConditionParams constraint of '<em>Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCondition_WF05_ValidConditionParams(Condition condition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return condition.WF05_ValidConditionParams(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction(Action action, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(action, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDeviceAction(DeviceAction deviceAction, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(deviceAction, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateNotifyAction(NotifyAction notifyAction, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(notifyAction, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(notifyAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateNotifyAction_WF07_NonEmptyNotification(notifyAction, diagnostics, context);
		return result;
	}

	/**
	 * Validates the WF07_NonEmptyNotification constraint of '<em>Notify Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateNotifyAction_WF07_NonEmptyNotification(NotifyAction notifyAction,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return notifyAction.WF07_NonEmptyNotification(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePowerAction(PowerAction powerAction, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(powerAction, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSetHvacModeAction(SetHvacModeAction setHvacModeAction, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(setHvacModeAction, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(setHvacModeAction, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSetHvacModeAction_DC14_SetHvacModeTargetsHvac(setHvacModeAction, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC14_SetHvacModeTargetsHvac constraint of '<em>Set Hvac Mode Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSetHvacModeAction_DC14_SetHvacModeTargetsHvac(SetHvacModeAction setHvacModeAction,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return setHvacModeAction.DC14_SetHvacModeTargetsHvac(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOperationalState(OperationalState operationalState, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensorType(SensorType sensorType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMetricType(MetricType metricType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDayOfWeek(DayOfWeek dayOfWeek, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateHvacMode(HvacMode hvacMode, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonOp(ComparisonOp comparisonOp, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePowerCommand(PowerCommand powerCommand, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //ClassroomValidator
