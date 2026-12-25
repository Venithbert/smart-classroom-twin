/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.Action;
import cmp453.group26.classroom.AutomationRule;
import cmp453.group26.classroom.CampusTwin;
import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomFactory;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ComparisonOp;
import cmp453.group26.classroom.Condition;
import cmp453.group26.classroom.Course;
import cmp453.group26.classroom.DayOfWeek;
import cmp453.group26.classroom.DeviceAction;
import cmp453.group26.classroom.Equipment;
import cmp453.group26.classroom.HvacMode;
import cmp453.group26.classroom.Light;
import cmp453.group26.classroom.MetricType;
import cmp453.group26.classroom.NotifyAction;
import cmp453.group26.classroom.OperationalState;
import cmp453.group26.classroom.PowerAction;
import cmp453.group26.classroom.PowerCommand;
import cmp453.group26.classroom.Projector;
import cmp453.group26.classroom.ScheduleSlot;
import cmp453.group26.classroom.Sensor;
import cmp453.group26.classroom.SensorType;
import cmp453.group26.classroom.SetHvacModeAction;
import cmp453.group26.classroom.Simulation;

import cmp453.group26.classroom.util.ClassroomValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ClassroomPackageImpl extends EPackageImpl implements ClassroomPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass campusTwinEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass classroomEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass equipmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass lightEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass hvacEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass projectorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sensorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass courseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scheduleSlotEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass simulationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass automationRuleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass conditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass deviceActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass notifyActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass powerActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass setHvacModeActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum operationalStateEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum sensorTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum metricTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum dayOfWeekEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum hvacModeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum comparisonOpEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum powerCommandEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see cmp453.group26.classroom.ClassroomPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ClassroomPackageImpl() {
		super(eNS_URI, ClassroomFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ClassroomPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ClassroomPackage init() {
		if (isInited)
			return (ClassroomPackage) EPackage.Registry.INSTANCE.getEPackage(ClassroomPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredClassroomPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ClassroomPackageImpl theClassroomPackage = registeredClassroomPackage instanceof ClassroomPackageImpl
				? (ClassroomPackageImpl) registeredClassroomPackage
				: new ClassroomPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theClassroomPackage.createPackageContents();

		// Initialize created meta-data
		theClassroomPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theClassroomPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return ClassroomValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theClassroomPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ClassroomPackage.eNS_URI, theClassroomPackage);
		return theClassroomPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCampusTwin() {
		return campusTwinEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCampusTwin_Name() {
		return (EAttribute) campusTwinEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCampusTwin_Classrooms() {
		return (EReference) campusTwinEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCampusTwin_Simulations() {
		return (EReference) campusTwinEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCampusTwin_Courses() {
		return (EReference) campusTwinEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCampusTwin_Rules() {
		return (EReference) campusTwinEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCampusTwin__DC01_UniqueClassroomId__DiagnosticChain_Map() {
		return campusTwinEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCampusTwin__WF01_UniqueRuleName__DiagnosticChain_Map() {
		return campusTwinEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCampusTwin__WF02_UniqueCourseCode__DiagnosticChain_Map() {
		return campusTwinEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCampusTwin__DC09_NoScheduleConflict__DiagnosticChain_Map() {
		return campusTwinEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getClassroom() {
		return classroomEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Id() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Name() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Capacity() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Floor() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getClassroom_Equipment() {
		return (EReference) classroomEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getClassroom_Sensors() {
		return (EReference) classroomEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__WF08_RequiredClassroomName__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEquipment() {
		return equipmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_Id() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_State() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLight() {
		return lightEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHVAC() {
		return hvacEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVAC_Mode() {
		return (EAttribute) hvacEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getProjector() {
		return projectorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSensor() {
		return sensorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_Id() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_Type() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_IntervalMinutes() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSensor__DC05_SensorBelongsToClassroom__DiagnosticChain_Map() {
		return sensorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSensor__WF03_PositiveSensorInterval__DiagnosticChain_Map() {
		return sensorEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCourse() {
		return courseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_Code() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_Name() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_EnrolledCount() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCourse_Slots() {
		return (EReference) courseEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCourse__DC10_EnrollmentWithinCapacity__DiagnosticChain_Map() {
		return courseEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCourse__WF04_NonNegativeEnrollment__DiagnosticChain_Map() {
		return courseEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCourse__WF09_RequiredCourseName__DiagnosticChain_Map() {
		return courseEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getScheduleSlot() {
		return scheduleSlotEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScheduleSlot_Day() {
		return (EAttribute) scheduleSlotEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScheduleSlot_StartMinute() {
		return (EAttribute) scheduleSlotEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScheduleSlot_EndMinute() {
		return (EAttribute) scheduleSlotEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getScheduleSlot_Classroom() {
		return (EReference) scheduleSlotEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getScheduleSlot__DC08_StartBeforeEnd__DiagnosticChain_Map() {
		return scheduleSlotEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getScheduleSlot__WF10_ScheduleSlotBelongsToCourse__DiagnosticChain_Map() {
		return scheduleSlotEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSimulation() {
		return simulationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_Name() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_StartMinute() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_DurationMinutes() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_StepMinutes() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSimulation_Classroom() {
		return (EReference) simulationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSimulation__DC15_PositiveSimulationParams__DiagnosticChain_Map() {
		return simulationEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSimulation__WF06_ValidSimulationBounds__DiagnosticChain_Map() {
		return simulationEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAutomationRule() {
		return automationRuleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutomationRule_Name() {
		return (EAttribute) automationRuleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Classroom() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Conditions() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Actions() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAutomationRule__DC13_ActionTargetsClassroomEquipment__DiagnosticChain_Map() {
		return automationRuleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCondition() {
		return conditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCondition_Metric() {
		return (EAttribute) conditionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCondition_Operator() {
		return (EAttribute) conditionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCondition_Threshold() {
		return (EAttribute) conditionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCondition_DurationMinutes() {
		return (EAttribute) conditionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCondition__WF05_ValidConditionParams__DiagnosticChain_Map() {
		return conditionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAction() {
		return actionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDeviceAction() {
		return deviceActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getDeviceAction_Equipment() {
		return (EReference) deviceActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getNotifyAction() {
		return notifyActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNotifyAction_Message() {
		return (EAttribute) notifyActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getNotifyAction__WF07_NonEmptyNotification__DiagnosticChain_Map() {
		return notifyActionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPowerAction() {
		return powerActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPowerAction_Command() {
		return (EAttribute) powerActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSetHvacModeAction() {
		return setHvacModeActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSetHvacModeAction_TargetMode() {
		return (EAttribute) setHvacModeActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSetHvacModeAction__DC14_SetHvacModeTargetsHvac__DiagnosticChain_Map() {
		return setHvacModeActionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOperationalState() {
		return operationalStateEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSensorType() {
		return sensorTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getMetricType() {
		return metricTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getDayOfWeek() {
		return dayOfWeekEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getHvacMode() {
		return hvacModeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getComparisonOp() {
		return comparisonOpEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getPowerCommand() {
		return powerCommandEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ClassroomFactory getClassroomFactory() {
		return (ClassroomFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		campusTwinEClass = createEClass(CAMPUS_TWIN);
		createEAttribute(campusTwinEClass, CAMPUS_TWIN__NAME);
		createEReference(campusTwinEClass, CAMPUS_TWIN__CLASSROOMS);
		createEReference(campusTwinEClass, CAMPUS_TWIN__SIMULATIONS);
		createEReference(campusTwinEClass, CAMPUS_TWIN__COURSES);
		createEReference(campusTwinEClass, CAMPUS_TWIN__RULES);
		createEOperation(campusTwinEClass, CAMPUS_TWIN___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP);
		createEOperation(campusTwinEClass, CAMPUS_TWIN___WF01_UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP);
		createEOperation(campusTwinEClass, CAMPUS_TWIN___WF02_UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP);
		createEOperation(campusTwinEClass, CAMPUS_TWIN___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP);

		classroomEClass = createEClass(CLASSROOM);
		createEAttribute(classroomEClass, CLASSROOM__ID);
		createEAttribute(classroomEClass, CLASSROOM__NAME);
		createEAttribute(classroomEClass, CLASSROOM__CAPACITY);
		createEAttribute(classroomEClass, CLASSROOM__FLOOR);
		createEReference(classroomEClass, CLASSROOM__EQUIPMENT);
		createEReference(classroomEClass, CLASSROOM__SENSORS);
		createEOperation(classroomEClass, CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___WF08_REQUIRED_CLASSROOM_NAME__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP);

		equipmentEClass = createEClass(EQUIPMENT);
		createEAttribute(equipmentEClass, EQUIPMENT__ID);
		createEAttribute(equipmentEClass, EQUIPMENT__STATE);

		lightEClass = createEClass(LIGHT);

		hvacEClass = createEClass(HVAC);
		createEAttribute(hvacEClass, HVAC__MODE);

		projectorEClass = createEClass(PROJECTOR);

		sensorEClass = createEClass(SENSOR);
		createEAttribute(sensorEClass, SENSOR__ID);
		createEAttribute(sensorEClass, SENSOR__TYPE);
		createEAttribute(sensorEClass, SENSOR__INTERVAL_MINUTES);
		createEOperation(sensorEClass, SENSOR___DC05_SENSOR_BELONGS_TO_CLASSROOM__DIAGNOSTICCHAIN_MAP);
		createEOperation(sensorEClass, SENSOR___WF03_POSITIVE_SENSOR_INTERVAL__DIAGNOSTICCHAIN_MAP);

		courseEClass = createEClass(COURSE);
		createEAttribute(courseEClass, COURSE__CODE);
		createEAttribute(courseEClass, COURSE__NAME);
		createEAttribute(courseEClass, COURSE__ENROLLED_COUNT);
		createEReference(courseEClass, COURSE__SLOTS);
		createEOperation(courseEClass, COURSE___DC10_ENROLLMENT_WITHIN_CAPACITY__DIAGNOSTICCHAIN_MAP);
		createEOperation(courseEClass, COURSE___WF04_NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP);
		createEOperation(courseEClass, COURSE___WF09_REQUIRED_COURSE_NAME__DIAGNOSTICCHAIN_MAP);

		scheduleSlotEClass = createEClass(SCHEDULE_SLOT);
		createEAttribute(scheduleSlotEClass, SCHEDULE_SLOT__DAY);
		createEAttribute(scheduleSlotEClass, SCHEDULE_SLOT__START_MINUTE);
		createEAttribute(scheduleSlotEClass, SCHEDULE_SLOT__END_MINUTE);
		createEReference(scheduleSlotEClass, SCHEDULE_SLOT__CLASSROOM);
		createEOperation(scheduleSlotEClass, SCHEDULE_SLOT___DC08_START_BEFORE_END__DIAGNOSTICCHAIN_MAP);
		createEOperation(scheduleSlotEClass, SCHEDULE_SLOT___WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE__DIAGNOSTICCHAIN_MAP);

		simulationEClass = createEClass(SIMULATION);
		createEAttribute(simulationEClass, SIMULATION__NAME);
		createEAttribute(simulationEClass, SIMULATION__START_MINUTE);
		createEAttribute(simulationEClass, SIMULATION__DURATION_MINUTES);
		createEAttribute(simulationEClass, SIMULATION__STEP_MINUTES);
		createEReference(simulationEClass, SIMULATION__CLASSROOM);
		createEOperation(simulationEClass, SIMULATION___DC15_POSITIVE_SIMULATION_PARAMS__DIAGNOSTICCHAIN_MAP);
		createEOperation(simulationEClass, SIMULATION___WF06_VALID_SIMULATION_BOUNDS__DIAGNOSTICCHAIN_MAP);

		automationRuleEClass = createEClass(AUTOMATION_RULE);
		createEAttribute(automationRuleEClass, AUTOMATION_RULE__NAME);
		createEReference(automationRuleEClass, AUTOMATION_RULE__CLASSROOM);
		createEReference(automationRuleEClass, AUTOMATION_RULE__CONDITIONS);
		createEReference(automationRuleEClass, AUTOMATION_RULE__ACTIONS);
		createEOperation(automationRuleEClass,
				AUTOMATION_RULE___DC13_ACTION_TARGETS_CLASSROOM_EQUIPMENT__DIAGNOSTICCHAIN_MAP);

		conditionEClass = createEClass(CONDITION);
		createEAttribute(conditionEClass, CONDITION__METRIC);
		createEAttribute(conditionEClass, CONDITION__OPERATOR);
		createEAttribute(conditionEClass, CONDITION__THRESHOLD);
		createEAttribute(conditionEClass, CONDITION__DURATION_MINUTES);
		createEOperation(conditionEClass, CONDITION___WF05_VALID_CONDITION_PARAMS__DIAGNOSTICCHAIN_MAP);

		actionEClass = createEClass(ACTION);

		deviceActionEClass = createEClass(DEVICE_ACTION);
		createEReference(deviceActionEClass, DEVICE_ACTION__EQUIPMENT);

		notifyActionEClass = createEClass(NOTIFY_ACTION);
		createEAttribute(notifyActionEClass, NOTIFY_ACTION__MESSAGE);
		createEOperation(notifyActionEClass, NOTIFY_ACTION___WF07_NON_EMPTY_NOTIFICATION__DIAGNOSTICCHAIN_MAP);

		powerActionEClass = createEClass(POWER_ACTION);
		createEAttribute(powerActionEClass, POWER_ACTION__COMMAND);

		setHvacModeActionEClass = createEClass(SET_HVAC_MODE_ACTION);
		createEAttribute(setHvacModeActionEClass, SET_HVAC_MODE_ACTION__TARGET_MODE);
		createEOperation(setHvacModeActionEClass,
				SET_HVAC_MODE_ACTION___DC14_SET_HVAC_MODE_TARGETS_HVAC__DIAGNOSTICCHAIN_MAP);

		// Create enums
		operationalStateEEnum = createEEnum(OPERATIONAL_STATE);
		sensorTypeEEnum = createEEnum(SENSOR_TYPE);
		metricTypeEEnum = createEEnum(METRIC_TYPE);
		dayOfWeekEEnum = createEEnum(DAY_OF_WEEK);
		hvacModeEEnum = createEEnum(HVAC_MODE);
		comparisonOpEEnum = createEEnum(COMPARISON_OP);
		powerCommandEEnum = createEEnum(POWER_COMMAND);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		lightEClass.getESuperTypes().add(this.getEquipment());
		hvacEClass.getESuperTypes().add(this.getEquipment());
		projectorEClass.getESuperTypes().add(this.getEquipment());
		deviceActionEClass.getESuperTypes().add(this.getAction());
		notifyActionEClass.getESuperTypes().add(this.getAction());
		powerActionEClass.getESuperTypes().add(this.getDeviceAction());
		setHvacModeActionEClass.getESuperTypes().add(this.getDeviceAction());

		// Initialize classes, features, and operations; add parameters
		initEClass(campusTwinEClass, CampusTwin.class, "CampusTwin", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCampusTwin_Name(), ecorePackage.getEString(), "name", null, 0, 1, CampusTwin.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCampusTwin_Classrooms(), this.getClassroom(), null, "classrooms", null, 0, -1,
				CampusTwin.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCampusTwin_Simulations(), this.getSimulation(), null, "simulations", null, 0, -1,
				CampusTwin.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCampusTwin_Courses(), this.getCourse(), null, "courses", null, 0, -1, CampusTwin.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCampusTwin_Rules(), this.getAutomationRule(), null, "rules", null, 0, -1, CampusTwin.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getCampusTwin__DC01_UniqueClassroomId__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC01_UniqueClassroomId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCampusTwin__WF01_UniqueRuleName__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF01_UniqueRuleName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCampusTwin__WF02_UniqueCourseCode__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF02_UniqueCourseCode", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCampusTwin__DC09_NoScheduleConflict__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC09_NoScheduleConflict", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(classroomEClass, Classroom.class, "Classroom", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getClassroom_Id(), ecorePackage.getEString(), "id", "", 0, 1, Classroom.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Name(), ecorePackage.getEString(), "name", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Capacity(), ecorePackage.getEInt(), "capacity", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Floor(), ecorePackage.getEInt(), "floor", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getClassroom_Equipment(), this.getEquipment(), null, "equipment", null, 0, -1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getClassroom_Sensors(), this.getSensor(), null, "sensors", null, 0, -1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC02_PositiveCapacity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__WF08_RequiredClassroomName__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF08_RequiredClassroomName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC03_UniqueEquipmentId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC04_UniqueSensorId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(equipmentEClass, Equipment.class, "Equipment", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEquipment_Id(), ecorePackage.getEString(), "id", null, 0, 1, Equipment.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipment_State(), this.getOperationalState(), "state", null, 0, 1, Equipment.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(lightEClass, Light.class, "Light", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(hvacEClass, cmp453.group26.classroom.HVAC.class, "HVAC", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHVAC_Mode(), this.getHvacMode(), "mode", null, 0, 1, cmp453.group26.classroom.HVAC.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(projectorEClass, Projector.class, "Projector", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(sensorEClass, Sensor.class, "Sensor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSensor_Id(), ecorePackage.getEString(), "id", null, 0, 1, Sensor.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSensor_Type(), this.getSensorType(), "type", null, 0, 1, Sensor.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSensor_IntervalMinutes(), ecorePackage.getEInt(), "intervalMinutes", null, 1, 1, Sensor.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSensor__DC05_SensorBelongsToClassroom__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC05_SensorBelongsToClassroom", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSensor__WF03_PositiveSensorInterval__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF03_PositiveSensorInterval", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(courseEClass, Course.class, "Course", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCourse_Code(), ecorePackage.getEString(), "code", null, 0, 1, Course.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCourse_Name(), ecorePackage.getEString(), "name", null, 1, 1, Course.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCourse_EnrolledCount(), ecorePackage.getEInt(), "enrolledCount", null, 1, 1, Course.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCourse_Slots(), this.getScheduleSlot(), null, "slots", null, 0, -1, Course.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getCourse__DC10_EnrollmentWithinCapacity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC10_EnrollmentWithinCapacity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCourse__WF04_NonNegativeEnrollment__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF04_NonNegativeEnrollment", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCourse__WF09_RequiredCourseName__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF09_RequiredCourseName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(scheduleSlotEClass, ScheduleSlot.class, "ScheduleSlot", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getScheduleSlot_Day(), this.getDayOfWeek(), "day", null, 0, 1, ScheduleSlot.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getScheduleSlot_StartMinute(), ecorePackage.getEInt(), "startMinute", null, 1, 1,
				ScheduleSlot.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getScheduleSlot_EndMinute(), ecorePackage.getEInt(), "endMinute", null, 1, 1, ScheduleSlot.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScheduleSlot_Classroom(), this.getClassroom(), null, "classroom", null, 1, 1,
				ScheduleSlot.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getScheduleSlot__DC08_StartBeforeEnd__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC08_StartBeforeEnd", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getScheduleSlot__WF10_ScheduleSlotBelongsToCourse__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "WF10_ScheduleSlotBelongsToCourse", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(simulationEClass, Simulation.class, "Simulation", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSimulation_Name(), ecorePackage.getEString(), "name", null, 0, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSimulation_StartMinute(), ecorePackage.getEInt(), "startMinute", null, 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSimulation_DurationMinutes(), ecorePackage.getEInt(), "durationMinutes", null, 1, 1,
				Simulation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getSimulation_StepMinutes(), ecorePackage.getEInt(), "stepMinutes", "5", 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSimulation_Classroom(), this.getClassroom(), null, "classroom", null, 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSimulation__DC15_PositiveSimulationParams__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC15_PositiveSimulationParams", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSimulation__WF06_ValidSimulationBounds__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "WF06_ValidSimulationBounds", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(automationRuleEClass, AutomationRule.class, "AutomationRule", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAutomationRule_Name(), ecorePackage.getEString(), "name", null, 0, 1, AutomationRule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Classroom(), this.getClassroom(), null, "classroom", null, 1, 1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Conditions(), this.getCondition(), null, "conditions", null, 1, -1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Actions(), this.getAction(), null, "actions", null, 1, -1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getAutomationRule__DC13_ActionTargetsClassroomEquipment__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC13_ActionTargetsClassroomEquipment", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(conditionEClass, Condition.class, "Condition", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCondition_Metric(), this.getMetricType(), "metric", null, 0, 1, Condition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCondition_Operator(), this.getComparisonOp(), "operator", null, 0, 1, Condition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCondition_Threshold(), ecorePackage.getEDouble(), "threshold", null, 1, 1, Condition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCondition_DurationMinutes(), ecorePackage.getEInt(), "durationMinutes", null, 1, 1,
				Condition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		op = initEOperation(getCondition__WF05_ValidConditionParams__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"WF05_ValidConditionParams", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(actionEClass, Action.class, "Action", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(deviceActionEClass, DeviceAction.class, "DeviceAction", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDeviceAction_Equipment(), this.getEquipment(), null, "equipment", null, 1, 1,
				DeviceAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(notifyActionEClass, NotifyAction.class, "NotifyAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNotifyAction_Message(), ecorePackage.getEString(), "message", null, 0, 1, NotifyAction.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getNotifyAction__WF07_NonEmptyNotification__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "WF07_NonEmptyNotification", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(powerActionEClass, PowerAction.class, "PowerAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPowerAction_Command(), this.getPowerCommand(), "command", null, 0, 1, PowerAction.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(setHvacModeActionEClass, SetHvacModeAction.class, "SetHvacModeAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSetHvacModeAction_TargetMode(), this.getHvacMode(), "targetMode", null, 0, 1,
				SetHvacModeAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSetHvacModeAction__DC14_SetHvacModeTargetsHvac__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC14_SetHvacModeTargetsHvac", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(operationalStateEEnum, OperationalState.class, "OperationalState");
		addEEnumLiteral(operationalStateEEnum, OperationalState.ACTIVE);
		addEEnumLiteral(operationalStateEEnum, OperationalState.INACTIVE);

		initEEnum(sensorTypeEEnum, SensorType.class, "SensorType");
		addEEnumLiteral(sensorTypeEEnum, SensorType.OCCUPANCY);
		addEEnumLiteral(sensorTypeEEnum, SensorType.TEMPERATURE);
		addEEnumLiteral(sensorTypeEEnum, SensorType.ILLUMINANCE);

		initEEnum(metricTypeEEnum, MetricType.class, "MetricType");
		addEEnumLiteral(metricTypeEEnum, MetricType.OCCUPANCY);
		addEEnumLiteral(metricTypeEEnum, MetricType.OCCUPANCY_PERCENT);
		addEEnumLiteral(metricTypeEEnum, MetricType.TEMPERATURE);
		addEEnumLiteral(metricTypeEEnum, MetricType.ILLUMINANCE);

		initEEnum(dayOfWeekEEnum, DayOfWeek.class, "DayOfWeek");
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.MONDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.TUESDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.WEDNESDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.THURSDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.FRIDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.SATURDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.SUNDAY);

		initEEnum(hvacModeEEnum, HvacMode.class, "HvacMode");
		addEEnumLiteral(hvacModeEEnum, HvacMode.OFF);
		addEEnumLiteral(hvacModeEEnum, HvacMode.HEATING);
		addEEnumLiteral(hvacModeEEnum, HvacMode.COOLING);
		addEEnumLiteral(hvacModeEEnum, HvacMode.AUTOMATIC);

		initEEnum(comparisonOpEEnum, ComparisonOp.class, "ComparisonOp");
		addEEnumLiteral(comparisonOpEEnum, ComparisonOp.EQUALS);
		addEEnumLiteral(comparisonOpEEnum, ComparisonOp.GREATER_THAN);
		addEEnumLiteral(comparisonOpEEnum, ComparisonOp.LESS_THAN);

		initEEnum(powerCommandEEnum, PowerCommand.class, "PowerCommand");
		addEEnumLiteral(powerCommandEEnum, PowerCommand.TURN_ON);
		addEEnumLiteral(powerCommandEEnum, PowerCommand.TURN_OFF);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(campusTwinEClass, source, new String[] { "constraints", "DC09_NoScheduleConflict" });
		addAnnotation(classroomEClass, source, new String[] { "constraints", "DC04_UniqueSensorId" });
		addAnnotation(sensorEClass, source, new String[] { "constraints", "WF03_PositiveSensorInterval" });
		addAnnotation(courseEClass, source, new String[] { "constraints", "WF09_RequiredCourseName" });
		addAnnotation(scheduleSlotEClass, source, new String[] { "constraints", "WF10_ScheduleSlotBelongsToCourse" });
		addAnnotation(simulationEClass, source, new String[] { "constraints", "WF06_ValidSimulationBounds" });
		addAnnotation(automationRuleEClass, source,
				new String[] { "constraints", "DC13_ActionTargetsClassroomEquipment" });
		addAnnotation(conditionEClass, source, new String[] { "constraints", "WF05_ValidConditionParams" });
		addAnnotation(notifyActionEClass, source, new String[] { "constraints", "WF07_NonEmptyNotification" });
		addAnnotation(setHvacModeActionEClass, source, new String[] { "constraints", "DC14_SetHvacModeTargetsHvac" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getCampusTwin__DC01_UniqueClassroomId__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.classrooms->forAll(c | c.id <> null and c.id.trim().size() > 0) and self.classrooms->isUnique(c | c.id)" });
		addAnnotation(getCampusTwin__WF01_UniqueRuleName__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.rules->forAll(r | r.name <> null and r.name.trim().size() > 0) and self.rules->isUnique(r | r.name)" });
		addAnnotation(getCampusTwin__WF02_UniqueCourseCode__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.courses->forAll(c | c.code <> null and c.code.trim().size() > 0) and self.courses->isUnique(c | c.code)" });
		addAnnotation(getCampusTwin__DC09_NoScheduleConflict__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.courses->forAll(c1, c2 |\n\t\t\t\tc1 <> c2 implies\n\t\t\t\t\tc1.slots->forAll(s1 | c2.slots->forAll(s2 |\n\t\t\t\t\t\t(s1.classroom <> null and s1.classroom = s2.classroom and s1.day = s2.day)\n\t\t\t\t\t\timplies (s1.endMinute <= s2.startMinute or s2.endMinute <= s1.startMinute))))" });
		addAnnotation(getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.capacity > 0" });
		addAnnotation(getClassroom__WF08_RequiredClassroomName__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name <> null and self.name.trim().size() > 0" });
		addAnnotation(getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.equipment->forAll(e | e.id <> null and e.id.trim().size() > 0) and self.equipment->isUnique(e | e.id)" });
		addAnnotation(getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.sensors->forAll(s | s.id <> null and s.id.trim().size() > 0) and self.sensors->isUnique(s | s.id)" });
		addAnnotation(getSensor__DC05_SensorBelongsToClassroom__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.oclContainer() <> null and self.oclContainer().oclIsKindOf(Classroom)" });
		addAnnotation(getSensor__WF03_PositiveSensorInterval__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.intervalMinutes > 0" });
		addAnnotation(getCourse__DC10_EnrollmentWithinCapacity__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.slots->forAll(s | s.classroom <> null implies self.enrolledCount <= s.classroom.capacity)" });
		addAnnotation(getCourse__WF04_NonNegativeEnrollment__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.enrolledCount >= 0" });
		addAnnotation(getCourse__WF09_RequiredCourseName__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name <> null and self.name.trim().size() > 0" });
		addAnnotation(getScheduleSlot__DC08_StartBeforeEnd__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.startMinute >= 0 and self.endMinute <= 1440 and self.startMinute < self.endMinute" });
		addAnnotation(getScheduleSlot__WF10_ScheduleSlotBelongsToCourse__DiagnosticChain_Map(), source, new String[] {
				"body", "\n\t\t\tself.oclContainer() <> null and self.oclContainer().oclIsKindOf(Course)" });
		addAnnotation(getSimulation__DC15_PositiveSimulationParams__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.durationMinutes > 0 and self.stepMinutes > 0" });
		addAnnotation(getSimulation__WF06_ValidSimulationBounds__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.startMinute >= 0 and self.startMinute < 1440 and self.stepMinutes <= self.durationMinutes" });
		addAnnotation(getAutomationRule__DC13_ActionTargetsClassroomEquipment__DiagnosticChain_Map(), source,
				new String[] { "body",
						"\n\t\t\tself.classroom <> null implies self.actions->select(a | a.oclIsKindOf(DeviceAction))\n\t\t\t\t->forAll(a | self.classroom.equipment->includes(a.oclAsType(DeviceAction).equipment))" });
		addAnnotation(getCondition__WF05_ValidConditionParams__DiagnosticChain_Map(), source, new String[] { "body",
				"\n\t\t\tself.durationMinutes >= 0 and\n\t\t\t(self.metric = MetricType::OCCUPANCY_PERCENT implies (self.threshold >= 0.0 and self.threshold <= 100.0))" });
		addAnnotation(getNotifyAction__WF07_NonEmptyNotification__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.message <> null and self.message.trim().size() > 0" });
		addAnnotation(getSetHvacModeAction__DC14_SetHvacModeTargetsHvac__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.equipment <> null implies self.equipment.oclIsKindOf(HVAC)" });
	}

} //ClassroomPackageImpl
