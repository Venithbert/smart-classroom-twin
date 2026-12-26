/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ClassroomFactoryImpl extends EFactoryImpl implements ClassroomFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static ClassroomFactory init() {
		try {
			ClassroomFactory theClassroomFactory = (ClassroomFactory) EPackage.Registry.INSTANCE
					.getEFactory(ClassroomPackage.eNS_URI);
			if (theClassroomFactory != null) {
				return theClassroomFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new ClassroomFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ClassroomFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case ClassroomPackage.CAMPUS_TWIN:
			return createCampusTwin();
		case ClassroomPackage.CLASSROOM:
			return createClassroom();
		case ClassroomPackage.LIGHT:
			return createLight();
		case ClassroomPackage.HVAC:
			return createHVAC();
		case ClassroomPackage.PROJECTOR:
			return createProjector();
		case ClassroomPackage.SENSOR:
			return createSensor();
		case ClassroomPackage.COURSE:
			return createCourse();
		case ClassroomPackage.SCHEDULE_SLOT:
			return createScheduleSlot();
		case ClassroomPackage.SIMULATION:
			return createSimulation();
		case ClassroomPackage.AUTOMATION_RULE:
			return createAutomationRule();
		case ClassroomPackage.CONDITION:
			return createCondition();
		case ClassroomPackage.NOTIFY_ACTION:
			return createNotifyAction();
		case ClassroomPackage.POWER_ACTION:
			return createPowerAction();
		case ClassroomPackage.SET_HVAC_MODE_ACTION:
			return createSetHvacModeAction();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
		case ClassroomPackage.OPERATIONAL_STATE:
			return createOperationalStateFromString(eDataType, initialValue);
		case ClassroomPackage.SENSOR_TYPE:
			return createSensorTypeFromString(eDataType, initialValue);
		case ClassroomPackage.METRIC_TYPE:
			return createMetricTypeFromString(eDataType, initialValue);
		case ClassroomPackage.DAY_OF_WEEK:
			return createDayOfWeekFromString(eDataType, initialValue);
		case ClassroomPackage.HVAC_MODE:
			return createHvacModeFromString(eDataType, initialValue);
		case ClassroomPackage.COMPARISON_OP:
			return createComparisonOpFromString(eDataType, initialValue);
		case ClassroomPackage.POWER_COMMAND:
			return createPowerCommandFromString(eDataType, initialValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
		case ClassroomPackage.OPERATIONAL_STATE:
			return convertOperationalStateToString(eDataType, instanceValue);
		case ClassroomPackage.SENSOR_TYPE:
			return convertSensorTypeToString(eDataType, instanceValue);
		case ClassroomPackage.METRIC_TYPE:
			return convertMetricTypeToString(eDataType, instanceValue);
		case ClassroomPackage.DAY_OF_WEEK:
			return convertDayOfWeekToString(eDataType, instanceValue);
		case ClassroomPackage.HVAC_MODE:
			return convertHvacModeToString(eDataType, instanceValue);
		case ClassroomPackage.COMPARISON_OP:
			return convertComparisonOpToString(eDataType, instanceValue);
		case ClassroomPackage.POWER_COMMAND:
			return convertPowerCommandToString(eDataType, instanceValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CampusTwin createCampusTwin() {
		CampusTwinImpl campusTwin = new CampusTwinImpl();
		return campusTwin;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Classroom createClassroom() {
		ClassroomImpl classroom = new ClassroomImpl();
		return classroom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Light createLight() {
		LightImpl light = new LightImpl();
		return light;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HVAC createHVAC() {
		HVACImpl hvac = new HVACImpl();
		return hvac;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Projector createProjector() {
		ProjectorImpl projector = new ProjectorImpl();
		return projector;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Sensor createSensor() {
		SensorImpl sensor = new SensorImpl();
		return sensor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Course createCourse() {
		CourseImpl course = new CourseImpl();
		return course;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScheduleSlot createScheduleSlot() {
		ScheduleSlotImpl scheduleSlot = new ScheduleSlotImpl();
		return scheduleSlot;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Simulation createSimulation() {
		SimulationImpl simulation = new SimulationImpl();
		return simulation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AutomationRule createAutomationRule() {
		AutomationRuleImpl automationRule = new AutomationRuleImpl();
		return automationRule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Condition createCondition() {
		ConditionImpl condition = new ConditionImpl();
		return condition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotifyAction createNotifyAction() {
		NotifyActionImpl notifyAction = new NotifyActionImpl();
		return notifyAction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PowerAction createPowerAction() {
		PowerActionImpl powerAction = new PowerActionImpl();
		return powerAction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SetHvacModeAction createSetHvacModeAction() {
		SetHvacModeActionImpl setHvacModeAction = new SetHvacModeActionImpl();
		return setHvacModeAction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OperationalState createOperationalStateFromString(EDataType eDataType, String initialValue) {
		OperationalState result = OperationalState.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertOperationalStateToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SensorType createSensorTypeFromString(EDataType eDataType, String initialValue) {
		SensorType result = SensorType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSensorTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetricType createMetricTypeFromString(EDataType eDataType, String initialValue) {
		MetricType result = MetricType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertMetricTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DayOfWeek createDayOfWeekFromString(EDataType eDataType, String initialValue) {
		DayOfWeek result = DayOfWeek.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertDayOfWeekToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HvacMode createHvacModeFromString(EDataType eDataType, String initialValue) {
		HvacMode result = HvacMode.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertHvacModeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ComparisonOp createComparisonOpFromString(EDataType eDataType, String initialValue) {
		ComparisonOp result = ComparisonOp.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertComparisonOpToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PowerCommand createPowerCommandFromString(EDataType eDataType, String initialValue) {
		PowerCommand result = PowerCommand.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertPowerCommandToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ClassroomPackage getClassroomPackage() {
		return (ClassroomPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static ClassroomPackage getPackage() {
		return ClassroomPackage.eINSTANCE;
	}

} //ClassroomFactoryImpl
