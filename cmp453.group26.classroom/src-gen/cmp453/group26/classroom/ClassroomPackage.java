/**
 */
package cmp453.group26.classroom;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see cmp453.group26.classroom.ClassroomFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface ClassroomPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "classroom";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.hacettepe.edu.tr/cmp453/group26/classroom";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "classroom";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ClassroomPackage eINSTANCE = cmp453.group26.classroom.impl.ClassroomPackageImpl.init();

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.CampusTwinImpl <em>Campus Twin</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.CampusTwinImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCampusTwin()
	 * @generated
	 */
	int CAMPUS_TWIN = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN__NAME = 0;

	/**
	 * The feature id for the '<em><b>Classrooms</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN__CLASSROOMS = 1;

	/**
	 * The feature id for the '<em><b>Simulations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN__SIMULATIONS = 2;

	/**
	 * The feature id for the '<em><b>Courses</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN__COURSES = 3;

	/**
	 * The feature id for the '<em><b>Rules</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN__RULES = 4;

	/**
	 * The number of structural features of the '<em>Campus Twin</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN_FEATURE_COUNT = 5;

	/**
	 * The operation id for the '<em>DC01 Unique Classroom Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF01 Unique Rule Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN___WF01_UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>WF02 Unique Course Code</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN___WF02_UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>DC09 No Schedule Conflict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>Campus Twin</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAMPUS_TWIN_OPERATION_COUNT = 4;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.ClassroomImpl <em>Classroom</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.ClassroomImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getClassroom()
	 * @generated
	 */
	int CLASSROOM = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__ID = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__NAME = 1;

	/**
	 * The feature id for the '<em><b>Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__CAPACITY = 2;

	/**
	 * The feature id for the '<em><b>Floor</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__FLOOR = 3;

	/**
	 * The feature id for the '<em><b>Equipment</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__EQUIPMENT = 4;

	/**
	 * The feature id for the '<em><b>Sensors</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__SENSORS = 5;

	/**
	 * The number of structural features of the '<em>Classroom</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>DC02 Positive Capacity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF08 Required Classroom Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___WF08_REQUIRED_CLASSROOM_NAME__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>DC03 Unique Equipment Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>DC04 Unique Sensor Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>Classroom</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM_OPERATION_COUNT = 4;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.EquipmentImpl <em>Equipment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.EquipmentImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getEquipment()
	 * @generated
	 */
	int EQUIPMENT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__ID = 0;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__STATE = 1;

	/**
	 * The number of structural features of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.LightImpl <em>Light</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.LightImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getLight()
	 * @generated
	 */
	int LIGHT = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT__STATE = EQUIPMENT__STATE;

	/**
	 * The number of structural features of the '<em>Light</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Light</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.HVACImpl <em>HVAC</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.HVACImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getHVAC()
	 * @generated
	 */
	int HVAC = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__STATE = EQUIPMENT__STATE;

	/**
	 * The feature id for the '<em><b>Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__MODE = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.ProjectorImpl <em>Projector</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.ProjectorImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getProjector()
	 * @generated
	 */
	int PROJECTOR = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR__STATE = EQUIPMENT__STATE;

	/**
	 * The number of structural features of the '<em>Projector</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Projector</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.SensorImpl <em>Sensor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.SensorImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSensor()
	 * @generated
	 */
	int SENSOR = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__ID = 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__TYPE = 1;

	/**
	 * The feature id for the '<em><b>Interval Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__INTERVAL_MINUTES = 2;

	/**
	 * The number of structural features of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>DC05 Sensor Belongs To Classroom</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR___DC05_SENSOR_BELONGS_TO_CLASSROOM__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF03 Positive Sensor Interval</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR___WF03_POSITIVE_SENSOR_INTERVAL__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.CourseImpl <em>Course</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.CourseImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCourse()
	 * @generated
	 */
	int COURSE = 7;

	/**
	 * The feature id for the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__CODE = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__NAME = 1;

	/**
	 * The feature id for the '<em><b>Enrolled Count</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__ENROLLED_COUNT = 2;

	/**
	 * The feature id for the '<em><b>Slots</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__SLOTS = 3;

	/**
	 * The number of structural features of the '<em>Course</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>DC10 Enrollment Within Capacity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE___DC10_ENROLLMENT_WITHIN_CAPACITY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF04 Non Negative Enrollment</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE___WF04_NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>WF09 Required Course Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE___WF09_REQUIRED_COURSE_NAME__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Course</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.ScheduleSlotImpl <em>Schedule Slot</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.ScheduleSlotImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getScheduleSlot()
	 * @generated
	 */
	int SCHEDULE_SLOT = 8;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT__DAY = 0;

	/**
	 * The feature id for the '<em><b>Start Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT__START_MINUTE = 1;

	/**
	 * The feature id for the '<em><b>End Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT__END_MINUTE = 2;

	/**
	 * The feature id for the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT__CLASSROOM = 3;

	/**
	 * The number of structural features of the '<em>Schedule Slot</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>DC08 Start Before End</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT___DC08_START_BEFORE_END__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF10 Schedule Slot Belongs To Course</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT___WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Schedule Slot</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_SLOT_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.SimulationImpl <em>Simulation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.SimulationImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSimulation()
	 * @generated
	 */
	int SIMULATION = 9;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__NAME = 0;

	/**
	 * The feature id for the '<em><b>Start Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__START_MINUTE = 1;

	/**
	 * The feature id for the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__DURATION_MINUTES = 2;

	/**
	 * The feature id for the '<em><b>Step Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__STEP_MINUTES = 3;

	/**
	 * The feature id for the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__CLASSROOM = 4;

	/**
	 * The number of structural features of the '<em>Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION_FEATURE_COUNT = 5;

	/**
	 * The operation id for the '<em>DC15 Positive Simulation Params</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION___DC15_POSITIVE_SIMULATION_PARAMS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>WF06 Valid Simulation Bounds</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION___WF06_VALID_SIMULATION_BOUNDS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.AutomationRuleImpl <em>Automation Rule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.AutomationRuleImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getAutomationRule()
	 * @generated
	 */
	int AUTOMATION_RULE = 10;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__CLASSROOM = 1;

	/**
	 * The feature id for the '<em><b>Conditions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__CONDITIONS = 2;

	/**
	 * The feature id for the '<em><b>Actions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__ACTIONS = 3;

	/**
	 * The number of structural features of the '<em>Automation Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>DC13 Action Targets Classroom Equipment</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE___DC13_ACTION_TARGETS_CLASSROOM_EQUIPMENT__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Automation Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.ConditionImpl <em>Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.ConditionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCondition()
	 * @generated
	 */
	int CONDITION = 11;

	/**
	 * The feature id for the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION__METRIC = 0;

	/**
	 * The feature id for the '<em><b>Operator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION__OPERATOR = 1;

	/**
	 * The feature id for the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION__THRESHOLD = 2;

	/**
	 * The feature id for the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION__DURATION_MINUTES = 3;

	/**
	 * The number of structural features of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>WF05 Valid Condition Params</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION___WF05_VALID_CONDITION_PARAMS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.ActionImpl <em>Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.ActionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getAction()
	 * @generated
	 */
	int ACTION = 12;

	/**
	 * The number of structural features of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.DeviceActionImpl <em>Device Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.DeviceActionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getDeviceAction()
	 * @generated
	 */
	int DEVICE_ACTION = 13;

	/**
	 * The feature id for the '<em><b>Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEVICE_ACTION__EQUIPMENT = ACTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Device Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEVICE_ACTION_FEATURE_COUNT = ACTION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Device Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEVICE_ACTION_OPERATION_COUNT = ACTION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.NotifyActionImpl <em>Notify Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.NotifyActionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getNotifyAction()
	 * @generated
	 */
	int NOTIFY_ACTION = 14;

	/**
	 * The feature id for the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFY_ACTION__MESSAGE = ACTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Notify Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFY_ACTION_FEATURE_COUNT = ACTION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>WF07 Non Empty Notification</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFY_ACTION___WF07_NON_EMPTY_NOTIFICATION__DIAGNOSTICCHAIN_MAP = ACTION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Notify Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFY_ACTION_OPERATION_COUNT = ACTION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.PowerActionImpl <em>Power Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.PowerActionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getPowerAction()
	 * @generated
	 */
	int POWER_ACTION = 15;

	/**
	 * The feature id for the '<em><b>Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_ACTION__EQUIPMENT = DEVICE_ACTION__EQUIPMENT;

	/**
	 * The feature id for the '<em><b>Command</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_ACTION__COMMAND = DEVICE_ACTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Power Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_ACTION_FEATURE_COUNT = DEVICE_ACTION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Power Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_ACTION_OPERATION_COUNT = DEVICE_ACTION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.impl.SetHvacModeActionImpl <em>Set Hvac Mode Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.impl.SetHvacModeActionImpl
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSetHvacModeAction()
	 * @generated
	 */
	int SET_HVAC_MODE_ACTION = 16;

	/**
	 * The feature id for the '<em><b>Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_HVAC_MODE_ACTION__EQUIPMENT = DEVICE_ACTION__EQUIPMENT;

	/**
	 * The feature id for the '<em><b>Target Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_HVAC_MODE_ACTION__TARGET_MODE = DEVICE_ACTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Set Hvac Mode Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_HVAC_MODE_ACTION_FEATURE_COUNT = DEVICE_ACTION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>DC14 Set Hvac Mode Targets Hvac</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_HVAC_MODE_ACTION___DC14_SET_HVAC_MODE_TARGETS_HVAC__DIAGNOSTICCHAIN_MAP = DEVICE_ACTION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Set Hvac Mode Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_HVAC_MODE_ACTION_OPERATION_COUNT = DEVICE_ACTION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.OperationalState <em>Operational State</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.OperationalState
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getOperationalState()
	 * @generated
	 */
	int OPERATIONAL_STATE = 17;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.SensorType <em>Sensor Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.SensorType
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSensorType()
	 * @generated
	 */
	int SENSOR_TYPE = 18;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.MetricType <em>Metric Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.MetricType
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getMetricType()
	 * @generated
	 */
	int METRIC_TYPE = 19;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.DayOfWeek <em>Day Of Week</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.DayOfWeek
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getDayOfWeek()
	 * @generated
	 */
	int DAY_OF_WEEK = 20;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.HvacMode <em>Hvac Mode</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.HvacMode
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getHvacMode()
	 * @generated
	 */
	int HVAC_MODE = 21;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.ComparisonOp <em>Comparison Op</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.ComparisonOp
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getComparisonOp()
	 * @generated
	 */
	int COMPARISON_OP = 22;

	/**
	 * The meta object id for the '{@link cmp453.group26.classroom.PowerCommand <em>Power Command</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group26.classroom.PowerCommand
	 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getPowerCommand()
	 * @generated
	 */
	int POWER_COMMAND = 23;

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.CampusTwin <em>Campus Twin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Campus Twin</em>'.
	 * @see cmp453.group26.classroom.CampusTwin
	 * @generated
	 */
	EClass getCampusTwin();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.CampusTwin#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group26.classroom.CampusTwin#getName()
	 * @see #getCampusTwin()
	 * @generated
	 */
	EAttribute getCampusTwin_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.CampusTwin#getClassrooms <em>Classrooms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Classrooms</em>'.
	 * @see cmp453.group26.classroom.CampusTwin#getClassrooms()
	 * @see #getCampusTwin()
	 * @generated
	 */
	EReference getCampusTwin_Classrooms();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.CampusTwin#getSimulations <em>Simulations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Simulations</em>'.
	 * @see cmp453.group26.classroom.CampusTwin#getSimulations()
	 * @see #getCampusTwin()
	 * @generated
	 */
	EReference getCampusTwin_Simulations();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.CampusTwin#getCourses <em>Courses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Courses</em>'.
	 * @see cmp453.group26.classroom.CampusTwin#getCourses()
	 * @see #getCampusTwin()
	 * @generated
	 */
	EReference getCampusTwin_Courses();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.CampusTwin#getRules <em>Rules</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Rules</em>'.
	 * @see cmp453.group26.classroom.CampusTwin#getRules()
	 * @see #getCampusTwin()
	 * @generated
	 */
	EReference getCampusTwin_Rules();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.CampusTwin#DC01_UniqueClassroomId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC01 Unique Classroom Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC01 Unique Classroom Id</em>' operation.
	 * @see cmp453.group26.classroom.CampusTwin#DC01_UniqueClassroomId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCampusTwin__DC01_UniqueClassroomId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.CampusTwin#WF01_UniqueRuleName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF01 Unique Rule Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF01 Unique Rule Name</em>' operation.
	 * @see cmp453.group26.classroom.CampusTwin#WF01_UniqueRuleName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCampusTwin__WF01_UniqueRuleName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.CampusTwin#WF02_UniqueCourseCode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF02 Unique Course Code</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF02 Unique Course Code</em>' operation.
	 * @see cmp453.group26.classroom.CampusTwin#WF02_UniqueCourseCode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCampusTwin__WF02_UniqueCourseCode__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.CampusTwin#DC09_NoScheduleConflict(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC09 No Schedule Conflict</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC09 No Schedule Conflict</em>' operation.
	 * @see cmp453.group26.classroom.CampusTwin#DC09_NoScheduleConflict(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCampusTwin__DC09_NoScheduleConflict__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Classroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Classroom</em>'.
	 * @see cmp453.group26.classroom.Classroom
	 * @generated
	 */
	EClass getClassroom();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Classroom#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group26.classroom.Classroom#getId()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Classroom#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group26.classroom.Classroom#getName()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Name();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Classroom#getCapacity <em>Capacity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacity</em>'.
	 * @see cmp453.group26.classroom.Classroom#getCapacity()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Capacity();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Classroom#getFloor <em>Floor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Floor</em>'.
	 * @see cmp453.group26.classroom.Classroom#getFloor()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Floor();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.Classroom#getEquipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Equipment</em>'.
	 * @see cmp453.group26.classroom.Classroom#getEquipment()
	 * @see #getClassroom()
	 * @generated
	 */
	EReference getClassroom_Equipment();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.Classroom#getSensors <em>Sensors</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sensors</em>'.
	 * @see cmp453.group26.classroom.Classroom#getSensors()
	 * @see #getClassroom()
	 * @generated
	 */
	EReference getClassroom_Sensors();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Classroom#DC02_PositiveCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC02 Positive Capacity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC02 Positive Capacity</em>' operation.
	 * @see cmp453.group26.classroom.Classroom#DC02_PositiveCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Classroom#WF08_RequiredClassroomName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF08 Required Classroom Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF08 Required Classroom Name</em>' operation.
	 * @see cmp453.group26.classroom.Classroom#WF08_RequiredClassroomName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__WF08_RequiredClassroomName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Classroom#DC03_UniqueEquipmentId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC03 Unique Equipment Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC03 Unique Equipment Id</em>' operation.
	 * @see cmp453.group26.classroom.Classroom#DC03_UniqueEquipmentId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Classroom#DC04_UniqueSensorId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC04 Unique Sensor Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC04 Unique Sensor Id</em>' operation.
	 * @see cmp453.group26.classroom.Classroom#DC04_UniqueSensorId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Equipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equipment</em>'.
	 * @see cmp453.group26.classroom.Equipment
	 * @generated
	 */
	EClass getEquipment();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Equipment#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group26.classroom.Equipment#getId()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Equipment#getState <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>State</em>'.
	 * @see cmp453.group26.classroom.Equipment#getState()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_State();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Light <em>Light</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Light</em>'.
	 * @see cmp453.group26.classroom.Light
	 * @generated
	 */
	EClass getLight();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.HVAC <em>HVAC</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>HVAC</em>'.
	 * @see cmp453.group26.classroom.HVAC
	 * @generated
	 */
	EClass getHVAC();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.HVAC#getMode <em>Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Mode</em>'.
	 * @see cmp453.group26.classroom.HVAC#getMode()
	 * @see #getHVAC()
	 * @generated
	 */
	EAttribute getHVAC_Mode();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Projector <em>Projector</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Projector</em>'.
	 * @see cmp453.group26.classroom.Projector
	 * @generated
	 */
	EClass getProjector();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Sensor <em>Sensor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sensor</em>'.
	 * @see cmp453.group26.classroom.Sensor
	 * @generated
	 */
	EClass getSensor();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Sensor#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group26.classroom.Sensor#getId()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Sensor#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see cmp453.group26.classroom.Sensor#getType()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_Type();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Sensor#getIntervalMinutes <em>Interval Minutes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interval Minutes</em>'.
	 * @see cmp453.group26.classroom.Sensor#getIntervalMinutes()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_IntervalMinutes();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Sensor#DC05_SensorBelongsToClassroom(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC05 Sensor Belongs To Classroom</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC05 Sensor Belongs To Classroom</em>' operation.
	 * @see cmp453.group26.classroom.Sensor#DC05_SensorBelongsToClassroom(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSensor__DC05_SensorBelongsToClassroom__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Sensor#WF03_PositiveSensorInterval(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF03 Positive Sensor Interval</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF03 Positive Sensor Interval</em>' operation.
	 * @see cmp453.group26.classroom.Sensor#WF03_PositiveSensorInterval(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSensor__WF03_PositiveSensorInterval__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Course <em>Course</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Course</em>'.
	 * @see cmp453.group26.classroom.Course
	 * @generated
	 */
	EClass getCourse();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Course#getCode <em>Code</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Code</em>'.
	 * @see cmp453.group26.classroom.Course#getCode()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_Code();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Course#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group26.classroom.Course#getName()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_Name();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Course#getEnrolledCount <em>Enrolled Count</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Enrolled Count</em>'.
	 * @see cmp453.group26.classroom.Course#getEnrolledCount()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_EnrolledCount();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.Course#getSlots <em>Slots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Slots</em>'.
	 * @see cmp453.group26.classroom.Course#getSlots()
	 * @see #getCourse()
	 * @generated
	 */
	EReference getCourse_Slots();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Course#DC10_EnrollmentWithinCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC10 Enrollment Within Capacity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC10 Enrollment Within Capacity</em>' operation.
	 * @see cmp453.group26.classroom.Course#DC10_EnrollmentWithinCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCourse__DC10_EnrollmentWithinCapacity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Course#WF04_NonNegativeEnrollment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF04 Non Negative Enrollment</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF04 Non Negative Enrollment</em>' operation.
	 * @see cmp453.group26.classroom.Course#WF04_NonNegativeEnrollment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCourse__WF04_NonNegativeEnrollment__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Course#WF09_RequiredCourseName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF09 Required Course Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF09 Required Course Name</em>' operation.
	 * @see cmp453.group26.classroom.Course#WF09_RequiredCourseName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCourse__WF09_RequiredCourseName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.ScheduleSlot <em>Schedule Slot</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Schedule Slot</em>'.
	 * @see cmp453.group26.classroom.ScheduleSlot
	 * @generated
	 */
	EClass getScheduleSlot();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.ScheduleSlot#getDay <em>Day</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Day</em>'.
	 * @see cmp453.group26.classroom.ScheduleSlot#getDay()
	 * @see #getScheduleSlot()
	 * @generated
	 */
	EAttribute getScheduleSlot_Day();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.ScheduleSlot#getStartMinute <em>Start Minute</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Start Minute</em>'.
	 * @see cmp453.group26.classroom.ScheduleSlot#getStartMinute()
	 * @see #getScheduleSlot()
	 * @generated
	 */
	EAttribute getScheduleSlot_StartMinute();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.ScheduleSlot#getEndMinute <em>End Minute</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>End Minute</em>'.
	 * @see cmp453.group26.classroom.ScheduleSlot#getEndMinute()
	 * @see #getScheduleSlot()
	 * @generated
	 */
	EAttribute getScheduleSlot_EndMinute();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group26.classroom.ScheduleSlot#getClassroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Classroom</em>'.
	 * @see cmp453.group26.classroom.ScheduleSlot#getClassroom()
	 * @see #getScheduleSlot()
	 * @generated
	 */
	EReference getScheduleSlot_Classroom();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.ScheduleSlot#DC08_StartBeforeEnd(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC08 Start Before End</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC08 Start Before End</em>' operation.
	 * @see cmp453.group26.classroom.ScheduleSlot#DC08_StartBeforeEnd(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getScheduleSlot__DC08_StartBeforeEnd__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.ScheduleSlot#WF10_ScheduleSlotBelongsToCourse(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF10 Schedule Slot Belongs To Course</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF10 Schedule Slot Belongs To Course</em>' operation.
	 * @see cmp453.group26.classroom.ScheduleSlot#WF10_ScheduleSlotBelongsToCourse(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getScheduleSlot__WF10_ScheduleSlotBelongsToCourse__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Simulation <em>Simulation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Simulation</em>'.
	 * @see cmp453.group26.classroom.Simulation
	 * @generated
	 */
	EClass getSimulation();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Simulation#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group26.classroom.Simulation#getName()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_Name();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Simulation#getStartMinute <em>Start Minute</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Start Minute</em>'.
	 * @see cmp453.group26.classroom.Simulation#getStartMinute()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_StartMinute();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Simulation#getDurationMinutes <em>Duration Minutes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Duration Minutes</em>'.
	 * @see cmp453.group26.classroom.Simulation#getDurationMinutes()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_DurationMinutes();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Simulation#getStepMinutes <em>Step Minutes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Step Minutes</em>'.
	 * @see cmp453.group26.classroom.Simulation#getStepMinutes()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_StepMinutes();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group26.classroom.Simulation#getClassroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Classroom</em>'.
	 * @see cmp453.group26.classroom.Simulation#getClassroom()
	 * @see #getSimulation()
	 * @generated
	 */
	EReference getSimulation_Classroom();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Simulation#DC15_PositiveSimulationParams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC15 Positive Simulation Params</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC15 Positive Simulation Params</em>' operation.
	 * @see cmp453.group26.classroom.Simulation#DC15_PositiveSimulationParams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSimulation__DC15_PositiveSimulationParams__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Simulation#WF06_ValidSimulationBounds(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF06 Valid Simulation Bounds</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF06 Valid Simulation Bounds</em>' operation.
	 * @see cmp453.group26.classroom.Simulation#WF06_ValidSimulationBounds(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSimulation__WF06_ValidSimulationBounds__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.AutomationRule <em>Automation Rule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Automation Rule</em>'.
	 * @see cmp453.group26.classroom.AutomationRule
	 * @generated
	 */
	EClass getAutomationRule();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.AutomationRule#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group26.classroom.AutomationRule#getName()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EAttribute getAutomationRule_Name();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group26.classroom.AutomationRule#getClassroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Classroom</em>'.
	 * @see cmp453.group26.classroom.AutomationRule#getClassroom()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Classroom();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.AutomationRule#getConditions <em>Conditions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Conditions</em>'.
	 * @see cmp453.group26.classroom.AutomationRule#getConditions()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Conditions();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group26.classroom.AutomationRule#getActions <em>Actions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actions</em>'.
	 * @see cmp453.group26.classroom.AutomationRule#getActions()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Actions();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.AutomationRule#DC13_ActionTargetsClassroomEquipment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC13 Action Targets Classroom Equipment</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC13 Action Targets Classroom Equipment</em>' operation.
	 * @see cmp453.group26.classroom.AutomationRule#DC13_ActionTargetsClassroomEquipment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAutomationRule__DC13_ActionTargetsClassroomEquipment__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Condition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Condition</em>'.
	 * @see cmp453.group26.classroom.Condition
	 * @generated
	 */
	EClass getCondition();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Condition#getMetric <em>Metric</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric</em>'.
	 * @see cmp453.group26.classroom.Condition#getMetric()
	 * @see #getCondition()
	 * @generated
	 */
	EAttribute getCondition_Metric();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Condition#getOperator <em>Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operator</em>'.
	 * @see cmp453.group26.classroom.Condition#getOperator()
	 * @see #getCondition()
	 * @generated
	 */
	EAttribute getCondition_Operator();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Condition#getThreshold <em>Threshold</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Threshold</em>'.
	 * @see cmp453.group26.classroom.Condition#getThreshold()
	 * @see #getCondition()
	 * @generated
	 */
	EAttribute getCondition_Threshold();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.Condition#getDurationMinutes <em>Duration Minutes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Duration Minutes</em>'.
	 * @see cmp453.group26.classroom.Condition#getDurationMinutes()
	 * @see #getCondition()
	 * @generated
	 */
	EAttribute getCondition_DurationMinutes();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.Condition#WF05_ValidConditionParams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF05 Valid Condition Params</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF05 Valid Condition Params</em>' operation.
	 * @see cmp453.group26.classroom.Condition#WF05_ValidConditionParams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCondition__WF05_ValidConditionParams__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.Action <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action</em>'.
	 * @see cmp453.group26.classroom.Action
	 * @generated
	 */
	EClass getAction();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.DeviceAction <em>Device Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Device Action</em>'.
	 * @see cmp453.group26.classroom.DeviceAction
	 * @generated
	 */
	EClass getDeviceAction();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group26.classroom.DeviceAction#getEquipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Equipment</em>'.
	 * @see cmp453.group26.classroom.DeviceAction#getEquipment()
	 * @see #getDeviceAction()
	 * @generated
	 */
	EReference getDeviceAction_Equipment();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.NotifyAction <em>Notify Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Notify Action</em>'.
	 * @see cmp453.group26.classroom.NotifyAction
	 * @generated
	 */
	EClass getNotifyAction();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.NotifyAction#getMessage <em>Message</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Message</em>'.
	 * @see cmp453.group26.classroom.NotifyAction#getMessage()
	 * @see #getNotifyAction()
	 * @generated
	 */
	EAttribute getNotifyAction_Message();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.NotifyAction#WF07_NonEmptyNotification(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>WF07 Non Empty Notification</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>WF07 Non Empty Notification</em>' operation.
	 * @see cmp453.group26.classroom.NotifyAction#WF07_NonEmptyNotification(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getNotifyAction__WF07_NonEmptyNotification__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.PowerAction <em>Power Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Power Action</em>'.
	 * @see cmp453.group26.classroom.PowerAction
	 * @generated
	 */
	EClass getPowerAction();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.PowerAction#getCommand <em>Command</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Command</em>'.
	 * @see cmp453.group26.classroom.PowerAction#getCommand()
	 * @see #getPowerAction()
	 * @generated
	 */
	EAttribute getPowerAction_Command();

	/**
	 * Returns the meta object for class '{@link cmp453.group26.classroom.SetHvacModeAction <em>Set Hvac Mode Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Set Hvac Mode Action</em>'.
	 * @see cmp453.group26.classroom.SetHvacModeAction
	 * @generated
	 */
	EClass getSetHvacModeAction();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group26.classroom.SetHvacModeAction#getTargetMode <em>Target Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Mode</em>'.
	 * @see cmp453.group26.classroom.SetHvacModeAction#getTargetMode()
	 * @see #getSetHvacModeAction()
	 * @generated
	 */
	EAttribute getSetHvacModeAction_TargetMode();

	/**
	 * Returns the meta object for the '{@link cmp453.group26.classroom.SetHvacModeAction#DC14_SetHvacModeTargetsHvac(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC14 Set Hvac Mode Targets Hvac</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC14 Set Hvac Mode Targets Hvac</em>' operation.
	 * @see cmp453.group26.classroom.SetHvacModeAction#DC14_SetHvacModeTargetsHvac(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSetHvacModeAction__DC14_SetHvacModeTargetsHvac__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.OperationalState <em>Operational State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Operational State</em>'.
	 * @see cmp453.group26.classroom.OperationalState
	 * @generated
	 */
	EEnum getOperationalState();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.SensorType <em>Sensor Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Sensor Type</em>'.
	 * @see cmp453.group26.classroom.SensorType
	 * @generated
	 */
	EEnum getSensorType();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.MetricType <em>Metric Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Metric Type</em>'.
	 * @see cmp453.group26.classroom.MetricType
	 * @generated
	 */
	EEnum getMetricType();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.DayOfWeek <em>Day Of Week</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Day Of Week</em>'.
	 * @see cmp453.group26.classroom.DayOfWeek
	 * @generated
	 */
	EEnum getDayOfWeek();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.HvacMode <em>Hvac Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Hvac Mode</em>'.
	 * @see cmp453.group26.classroom.HvacMode
	 * @generated
	 */
	EEnum getHvacMode();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.ComparisonOp <em>Comparison Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Comparison Op</em>'.
	 * @see cmp453.group26.classroom.ComparisonOp
	 * @generated
	 */
	EEnum getComparisonOp();

	/**
	 * Returns the meta object for enum '{@link cmp453.group26.classroom.PowerCommand <em>Power Command</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Power Command</em>'.
	 * @see cmp453.group26.classroom.PowerCommand
	 * @generated
	 */
	EEnum getPowerCommand();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ClassroomFactory getClassroomFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.CampusTwinImpl <em>Campus Twin</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.CampusTwinImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCampusTwin()
		 * @generated
		 */
		EClass CAMPUS_TWIN = eINSTANCE.getCampusTwin();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CAMPUS_TWIN__NAME = eINSTANCE.getCampusTwin_Name();

		/**
		 * The meta object literal for the '<em><b>Classrooms</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAMPUS_TWIN__CLASSROOMS = eINSTANCE.getCampusTwin_Classrooms();

		/**
		 * The meta object literal for the '<em><b>Simulations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAMPUS_TWIN__SIMULATIONS = eINSTANCE.getCampusTwin_Simulations();

		/**
		 * The meta object literal for the '<em><b>Courses</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAMPUS_TWIN__COURSES = eINSTANCE.getCampusTwin_Courses();

		/**
		 * The meta object literal for the '<em><b>Rules</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAMPUS_TWIN__RULES = eINSTANCE.getCampusTwin_Rules();

		/**
		 * The meta object literal for the '<em><b>DC01 Unique Classroom Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CAMPUS_TWIN___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCampusTwin__DC01_UniqueClassroomId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF01 Unique Rule Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CAMPUS_TWIN___WF01_UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCampusTwin__WF01_UniqueRuleName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF02 Unique Course Code</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CAMPUS_TWIN___WF02_UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCampusTwin__WF02_UniqueCourseCode__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC09 No Schedule Conflict</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CAMPUS_TWIN___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCampusTwin__DC09_NoScheduleConflict__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.ClassroomImpl <em>Classroom</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.ClassroomImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getClassroom()
		 * @generated
		 */
		EClass CLASSROOM = eINSTANCE.getClassroom();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__ID = eINSTANCE.getClassroom_Id();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__NAME = eINSTANCE.getClassroom_Name();

		/**
		 * The meta object literal for the '<em><b>Capacity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__CAPACITY = eINSTANCE.getClassroom_Capacity();

		/**
		 * The meta object literal for the '<em><b>Floor</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__FLOOR = eINSTANCE.getClassroom_Floor();

		/**
		 * The meta object literal for the '<em><b>Equipment</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CLASSROOM__EQUIPMENT = eINSTANCE.getClassroom_Equipment();

		/**
		 * The meta object literal for the '<em><b>Sensors</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CLASSROOM__SENSORS = eINSTANCE.getClassroom_Sensors();

		/**
		 * The meta object literal for the '<em><b>DC02 Positive Capacity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF08 Required Classroom Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___WF08_REQUIRED_CLASSROOM_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__WF08_RequiredClassroomName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC03 Unique Equipment Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC04 Unique Sensor Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.EquipmentImpl <em>Equipment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.EquipmentImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getEquipment()
		 * @generated
		 */
		EClass EQUIPMENT = eINSTANCE.getEquipment();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__ID = eINSTANCE.getEquipment_Id();

		/**
		 * The meta object literal for the '<em><b>State</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__STATE = eINSTANCE.getEquipment_State();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.LightImpl <em>Light</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.LightImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getLight()
		 * @generated
		 */
		EClass LIGHT = eINSTANCE.getLight();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.HVACImpl <em>HVAC</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.HVACImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getHVAC()
		 * @generated
		 */
		EClass HVAC = eINSTANCE.getHVAC();

		/**
		 * The meta object literal for the '<em><b>Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC__MODE = eINSTANCE.getHVAC_Mode();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.ProjectorImpl <em>Projector</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.ProjectorImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getProjector()
		 * @generated
		 */
		EClass PROJECTOR = eINSTANCE.getProjector();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.SensorImpl <em>Sensor</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.SensorImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSensor()
		 * @generated
		 */
		EClass SENSOR = eINSTANCE.getSensor();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__ID = eINSTANCE.getSensor_Id();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__TYPE = eINSTANCE.getSensor_Type();

		/**
		 * The meta object literal for the '<em><b>Interval Minutes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__INTERVAL_MINUTES = eINSTANCE.getSensor_IntervalMinutes();

		/**
		 * The meta object literal for the '<em><b>DC05 Sensor Belongs To Classroom</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SENSOR___DC05_SENSOR_BELONGS_TO_CLASSROOM__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSensor__DC05_SensorBelongsToClassroom__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF03 Positive Sensor Interval</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SENSOR___WF03_POSITIVE_SENSOR_INTERVAL__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSensor__WF03_PositiveSensorInterval__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.CourseImpl <em>Course</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.CourseImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCourse()
		 * @generated
		 */
		EClass COURSE = eINSTANCE.getCourse();

		/**
		 * The meta object literal for the '<em><b>Code</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__CODE = eINSTANCE.getCourse_Code();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__NAME = eINSTANCE.getCourse_Name();

		/**
		 * The meta object literal for the '<em><b>Enrolled Count</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__ENROLLED_COUNT = eINSTANCE.getCourse_EnrolledCount();

		/**
		 * The meta object literal for the '<em><b>Slots</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COURSE__SLOTS = eINSTANCE.getCourse_Slots();

		/**
		 * The meta object literal for the '<em><b>DC10 Enrollment Within Capacity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COURSE___DC10_ENROLLMENT_WITHIN_CAPACITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCourse__DC10_EnrollmentWithinCapacity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF04 Non Negative Enrollment</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COURSE___WF04_NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCourse__WF04_NonNegativeEnrollment__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF09 Required Course Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COURSE___WF09_REQUIRED_COURSE_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCourse__WF09_RequiredCourseName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.ScheduleSlotImpl <em>Schedule Slot</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.ScheduleSlotImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getScheduleSlot()
		 * @generated
		 */
		EClass SCHEDULE_SLOT = eINSTANCE.getScheduleSlot();

		/**
		 * The meta object literal for the '<em><b>Day</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE_SLOT__DAY = eINSTANCE.getScheduleSlot_Day();

		/**
		 * The meta object literal for the '<em><b>Start Minute</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE_SLOT__START_MINUTE = eINSTANCE.getScheduleSlot_StartMinute();

		/**
		 * The meta object literal for the '<em><b>End Minute</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE_SLOT__END_MINUTE = eINSTANCE.getScheduleSlot_EndMinute();

		/**
		 * The meta object literal for the '<em><b>Classroom</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCHEDULE_SLOT__CLASSROOM = eINSTANCE.getScheduleSlot_Classroom();

		/**
		 * The meta object literal for the '<em><b>DC08 Start Before End</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SCHEDULE_SLOT___DC08_START_BEFORE_END__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getScheduleSlot__DC08_StartBeforeEnd__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF10 Schedule Slot Belongs To Course</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SCHEDULE_SLOT___WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getScheduleSlot__WF10_ScheduleSlotBelongsToCourse__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.SimulationImpl <em>Simulation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.SimulationImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSimulation()
		 * @generated
		 */
		EClass SIMULATION = eINSTANCE.getSimulation();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__NAME = eINSTANCE.getSimulation_Name();

		/**
		 * The meta object literal for the '<em><b>Start Minute</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__START_MINUTE = eINSTANCE.getSimulation_StartMinute();

		/**
		 * The meta object literal for the '<em><b>Duration Minutes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__DURATION_MINUTES = eINSTANCE.getSimulation_DurationMinutes();

		/**
		 * The meta object literal for the '<em><b>Step Minutes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__STEP_MINUTES = eINSTANCE.getSimulation_StepMinutes();

		/**
		 * The meta object literal for the '<em><b>Classroom</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIMULATION__CLASSROOM = eINSTANCE.getSimulation_Classroom();

		/**
		 * The meta object literal for the '<em><b>DC15 Positive Simulation Params</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIMULATION___DC15_POSITIVE_SIMULATION_PARAMS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSimulation__DC15_PositiveSimulationParams__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>WF06 Valid Simulation Bounds</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIMULATION___WF06_VALID_SIMULATION_BOUNDS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSimulation__WF06_ValidSimulationBounds__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.AutomationRuleImpl <em>Automation Rule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.AutomationRuleImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getAutomationRule()
		 * @generated
		 */
		EClass AUTOMATION_RULE = eINSTANCE.getAutomationRule();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOMATION_RULE__NAME = eINSTANCE.getAutomationRule_Name();

		/**
		 * The meta object literal for the '<em><b>Classroom</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__CLASSROOM = eINSTANCE.getAutomationRule_Classroom();

		/**
		 * The meta object literal for the '<em><b>Conditions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__CONDITIONS = eINSTANCE.getAutomationRule_Conditions();

		/**
		 * The meta object literal for the '<em><b>Actions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__ACTIONS = eINSTANCE.getAutomationRule_Actions();

		/**
		 * The meta object literal for the '<em><b>DC13 Action Targets Classroom Equipment</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation AUTOMATION_RULE___DC13_ACTION_TARGETS_CLASSROOM_EQUIPMENT__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAutomationRule__DC13_ActionTargetsClassroomEquipment__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.ConditionImpl <em>Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.ConditionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getCondition()
		 * @generated
		 */
		EClass CONDITION = eINSTANCE.getCondition();

		/**
		 * The meta object literal for the '<em><b>Metric</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONDITION__METRIC = eINSTANCE.getCondition_Metric();

		/**
		 * The meta object literal for the '<em><b>Operator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONDITION__OPERATOR = eINSTANCE.getCondition_Operator();

		/**
		 * The meta object literal for the '<em><b>Threshold</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONDITION__THRESHOLD = eINSTANCE.getCondition_Threshold();

		/**
		 * The meta object literal for the '<em><b>Duration Minutes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONDITION__DURATION_MINUTES = eINSTANCE.getCondition_DurationMinutes();

		/**
		 * The meta object literal for the '<em><b>WF05 Valid Condition Params</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CONDITION___WF05_VALID_CONDITION_PARAMS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCondition__WF05_ValidConditionParams__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.ActionImpl <em>Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.ActionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getAction()
		 * @generated
		 */
		EClass ACTION = eINSTANCE.getAction();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.DeviceActionImpl <em>Device Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.DeviceActionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getDeviceAction()
		 * @generated
		 */
		EClass DEVICE_ACTION = eINSTANCE.getDeviceAction();

		/**
		 * The meta object literal for the '<em><b>Equipment</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DEVICE_ACTION__EQUIPMENT = eINSTANCE.getDeviceAction_Equipment();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.NotifyActionImpl <em>Notify Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.NotifyActionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getNotifyAction()
		 * @generated
		 */
		EClass NOTIFY_ACTION = eINSTANCE.getNotifyAction();

		/**
		 * The meta object literal for the '<em><b>Message</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NOTIFY_ACTION__MESSAGE = eINSTANCE.getNotifyAction_Message();

		/**
		 * The meta object literal for the '<em><b>WF07 Non Empty Notification</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation NOTIFY_ACTION___WF07_NON_EMPTY_NOTIFICATION__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getNotifyAction__WF07_NonEmptyNotification__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.PowerActionImpl <em>Power Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.PowerActionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getPowerAction()
		 * @generated
		 */
		EClass POWER_ACTION = eINSTANCE.getPowerAction();

		/**
		 * The meta object literal for the '<em><b>Command</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POWER_ACTION__COMMAND = eINSTANCE.getPowerAction_Command();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.impl.SetHvacModeActionImpl <em>Set Hvac Mode Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.impl.SetHvacModeActionImpl
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSetHvacModeAction()
		 * @generated
		 */
		EClass SET_HVAC_MODE_ACTION = eINSTANCE.getSetHvacModeAction();

		/**
		 * The meta object literal for the '<em><b>Target Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SET_HVAC_MODE_ACTION__TARGET_MODE = eINSTANCE.getSetHvacModeAction_TargetMode();

		/**
		 * The meta object literal for the '<em><b>DC14 Set Hvac Mode Targets Hvac</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SET_HVAC_MODE_ACTION___DC14_SET_HVAC_MODE_TARGETS_HVAC__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSetHvacModeAction__DC14_SetHvacModeTargetsHvac__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.OperationalState <em>Operational State</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.OperationalState
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getOperationalState()
		 * @generated
		 */
		EEnum OPERATIONAL_STATE = eINSTANCE.getOperationalState();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.SensorType <em>Sensor Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.SensorType
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getSensorType()
		 * @generated
		 */
		EEnum SENSOR_TYPE = eINSTANCE.getSensorType();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.MetricType <em>Metric Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.MetricType
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getMetricType()
		 * @generated
		 */
		EEnum METRIC_TYPE = eINSTANCE.getMetricType();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.DayOfWeek <em>Day Of Week</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.DayOfWeek
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getDayOfWeek()
		 * @generated
		 */
		EEnum DAY_OF_WEEK = eINSTANCE.getDayOfWeek();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.HvacMode <em>Hvac Mode</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.HvacMode
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getHvacMode()
		 * @generated
		 */
		EEnum HVAC_MODE = eINSTANCE.getHvacMode();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.ComparisonOp <em>Comparison Op</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.ComparisonOp
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getComparisonOp()
		 * @generated
		 */
		EEnum COMPARISON_OP = eINSTANCE.getComparisonOp();

		/**
		 * The meta object literal for the '{@link cmp453.group26.classroom.PowerCommand <em>Power Command</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group26.classroom.PowerCommand
		 * @see cmp453.group26.classroom.impl.ClassroomPackageImpl#getPowerCommand()
		 * @generated
		 */
		EEnum POWER_COMMAND = eINSTANCE.getPowerCommand();

	}

} //ClassroomPackage
