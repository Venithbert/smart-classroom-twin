/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /cmp453.group26.classroom/model/classroom.ecore
 * using:
 *   /cmp453.group26.classroom/model/classroom.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package cmp453.group26.classroom;

// import cmp453.group26.classroom.ClassroomPackage;
// import cmp453.group26.classroom.ClassroomTables;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorType;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.RealValue;

/**
 * ClassroomTables provides the dispatch tables for the classroom for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class ClassroomTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(ClassroomPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom = IdManager.getNsURIPackageId("http://www.hacettepe.edu.tr/cmp453/group26/classroom", null, ClassroomPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Action = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Action", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_AutomationRule = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("AutomationRule", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_CampusTwin = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("CampusTwin", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = ClassroomTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Classroom = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Classroom", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Condition = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Condition", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Course = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Course", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_DeviceAction = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("DeviceAction", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Equipment = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Equipment", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_HVAC = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("HVAC", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_NotifyAction = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("NotifyAction", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_OclElement = ClassroomTables.PACKid_$metamodel$.getClassId("OclElement", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ScheduleSlot = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("ScheduleSlot", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Sensor = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Sensor", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_SetHvacModeAction = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("SetHvacModeAction", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Simulation = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getClassId("Simulation", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = ClassroomTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = ClassroomTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_ComparisonOp = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("ComparisonOp");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_DayOfWeek = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("DayOfWeek");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_HvacMode = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("HvacMode");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_MetricType = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("MetricType");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_OperationalState = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("OperationalState");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_PowerCommand = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("PowerCommand");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_SensorType = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group26_s_classroom.getEnumerationId("SensorType");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1440 = ValueUtil.integerValueOf("1440");
	public static final /*@NonInvalid*/ RealValue REA_0_0 = ValueUtil.realValueOf("0.0");
	public static final /*@NonInvalid*/ RealValue REA_100_0 = ValueUtil.realValueOf("100.0");
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_AutomationRule = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_AutomationRule, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_DeviceAction = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_DeviceAction, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_ScheduleSlot = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_ScheduleSlot, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Simulation = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_Simulation, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_OCCUPANCY_PERCENT = ClassroomTables.ENUMid_MetricType.getEnumerationLiteralId("OCCUPANCY_PERCENT");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Action = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Action, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Action_0 = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Action, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_AutomationRule = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_AutomationRule, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Classroom = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Classroom, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Condition = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Condition, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Course = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Course, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Equipment = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Equipment, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_ScheduleSlot = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_ScheduleSlot, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Sensor = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Sensor, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Simulation = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Simulation, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			ClassroomTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Action = new EcoreExecutorType(ClassroomPackage.Literals.ACTION, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _AutomationRule = new EcoreExecutorType(ClassroomPackage.Literals.AUTOMATION_RULE, PACKAGE, 0);
		public static final EcoreExecutorType _CampusTwin = new EcoreExecutorType(ClassroomPackage.Literals.CAMPUS_TWIN, PACKAGE, 0);
		public static final EcoreExecutorType _Classroom = new EcoreExecutorType(ClassroomPackage.Literals.CLASSROOM, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _ComparisonOp = new EcoreExecutorEnumeration(ClassroomPackage.Literals.COMPARISON_OP, PACKAGE, 0);
		public static final EcoreExecutorType _Condition = new EcoreExecutorType(ClassroomPackage.Literals.CONDITION, PACKAGE, 0);
		public static final EcoreExecutorType _Course = new EcoreExecutorType(ClassroomPackage.Literals.COURSE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _DayOfWeek = new EcoreExecutorEnumeration(ClassroomPackage.Literals.DAY_OF_WEEK, PACKAGE, 0);
		public static final EcoreExecutorType _DeviceAction = new EcoreExecutorType(ClassroomPackage.Literals.DEVICE_ACTION, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _Equipment = new EcoreExecutorType(ClassroomPackage.Literals.EQUIPMENT, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _HVAC = new EcoreExecutorType(ClassroomPackage.Literals.HVAC, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _HvacMode = new EcoreExecutorEnumeration(ClassroomPackage.Literals.HVAC_MODE, PACKAGE, 0);
		public static final EcoreExecutorType _Light = new EcoreExecutorType(ClassroomPackage.Literals.LIGHT, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _MetricType = new EcoreExecutorEnumeration(ClassroomPackage.Literals.METRIC_TYPE, PACKAGE, 0);
		public static final EcoreExecutorType _NotifyAction = new EcoreExecutorType(ClassroomPackage.Literals.NOTIFY_ACTION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _OperationalState = new EcoreExecutorEnumeration(ClassroomPackage.Literals.OPERATIONAL_STATE, PACKAGE, 0);
		public static final EcoreExecutorType _PowerAction = new EcoreExecutorType(ClassroomPackage.Literals.POWER_ACTION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _PowerCommand = new EcoreExecutorEnumeration(ClassroomPackage.Literals.POWER_COMMAND, PACKAGE, 0);
		public static final EcoreExecutorType _Projector = new EcoreExecutorType(ClassroomPackage.Literals.PROJECTOR, PACKAGE, 0);
		public static final EcoreExecutorType _ScheduleSlot = new EcoreExecutorType(ClassroomPackage.Literals.SCHEDULE_SLOT, PACKAGE, 0);
		public static final EcoreExecutorType _Sensor = new EcoreExecutorType(ClassroomPackage.Literals.SENSOR, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _SensorType = new EcoreExecutorEnumeration(ClassroomPackage.Literals.SENSOR_TYPE, PACKAGE, 0);
		public static final EcoreExecutorType _SetHvacModeAction = new EcoreExecutorType(ClassroomPackage.Literals.SET_HVAC_MODE_ACTION, PACKAGE, 0);
		public static final EcoreExecutorType _Simulation = new EcoreExecutorType(ClassroomPackage.Literals.SIMULATION, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Action,
			_AutomationRule,
			_CampusTwin,
			_Classroom,
			_ComparisonOp,
			_Condition,
			_Course,
			_DayOfWeek,
			_DeviceAction,
			_Equipment,
			_HVAC,
			_HvacMode,
			_Light,
			_MetricType,
			_NotifyAction,
			_OperationalState,
			_PowerAction,
			_PowerCommand,
			_Projector,
			_ScheduleSlot,
			_Sensor,
			_SensorType,
			_SetHvacModeAction,
			_Simulation
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Action__Action = new ExecutorFragment(Types._Action, ClassroomTables.Types._Action);
		private static final ExecutorFragment _Action__OclAny = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Action__OclElement = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _AutomationRule__AutomationRule = new ExecutorFragment(Types._AutomationRule, ClassroomTables.Types._AutomationRule);
		private static final ExecutorFragment _AutomationRule__OclAny = new ExecutorFragment(Types._AutomationRule, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _AutomationRule__OclElement = new ExecutorFragment(Types._AutomationRule, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _CampusTwin__CampusTwin = new ExecutorFragment(Types._CampusTwin, ClassroomTables.Types._CampusTwin);
		private static final ExecutorFragment _CampusTwin__OclAny = new ExecutorFragment(Types._CampusTwin, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _CampusTwin__OclElement = new ExecutorFragment(Types._CampusTwin, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Classroom__Classroom = new ExecutorFragment(Types._Classroom, ClassroomTables.Types._Classroom);
		private static final ExecutorFragment _Classroom__OclAny = new ExecutorFragment(Types._Classroom, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Classroom__OclElement = new ExecutorFragment(Types._Classroom, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ComparisonOp__ComparisonOp = new ExecutorFragment(Types._ComparisonOp, ClassroomTables.Types._ComparisonOp);
		private static final ExecutorFragment _ComparisonOp__OclAny = new ExecutorFragment(Types._ComparisonOp, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ComparisonOp__OclElement = new ExecutorFragment(Types._ComparisonOp, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ComparisonOp__OclEnumeration = new ExecutorFragment(Types._ComparisonOp, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _ComparisonOp__OclType = new ExecutorFragment(Types._ComparisonOp, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Condition__Condition = new ExecutorFragment(Types._Condition, ClassroomTables.Types._Condition);
		private static final ExecutorFragment _Condition__OclAny = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Condition__OclElement = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Course__Course = new ExecutorFragment(Types._Course, ClassroomTables.Types._Course);
		private static final ExecutorFragment _Course__OclAny = new ExecutorFragment(Types._Course, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Course__OclElement = new ExecutorFragment(Types._Course, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _DayOfWeek__DayOfWeek = new ExecutorFragment(Types._DayOfWeek, ClassroomTables.Types._DayOfWeek);
		private static final ExecutorFragment _DayOfWeek__OclAny = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _DayOfWeek__OclElement = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _DayOfWeek__OclEnumeration = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _DayOfWeek__OclType = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _DeviceAction__Action = new ExecutorFragment(Types._DeviceAction, ClassroomTables.Types._Action);
		private static final ExecutorFragment _DeviceAction__DeviceAction = new ExecutorFragment(Types._DeviceAction, ClassroomTables.Types._DeviceAction);
		private static final ExecutorFragment _DeviceAction__OclAny = new ExecutorFragment(Types._DeviceAction, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _DeviceAction__OclElement = new ExecutorFragment(Types._DeviceAction, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Equipment__Equipment = new ExecutorFragment(Types._Equipment, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Equipment__OclAny = new ExecutorFragment(Types._Equipment, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Equipment__OclElement = new ExecutorFragment(Types._Equipment, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _HVAC__Equipment = new ExecutorFragment(Types._HVAC, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _HVAC__HVAC = new ExecutorFragment(Types._HVAC, ClassroomTables.Types._HVAC);
		private static final ExecutorFragment _HVAC__OclAny = new ExecutorFragment(Types._HVAC, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _HVAC__OclElement = new ExecutorFragment(Types._HVAC, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _HvacMode__HvacMode = new ExecutorFragment(Types._HvacMode, ClassroomTables.Types._HvacMode);
		private static final ExecutorFragment _HvacMode__OclAny = new ExecutorFragment(Types._HvacMode, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _HvacMode__OclElement = new ExecutorFragment(Types._HvacMode, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _HvacMode__OclEnumeration = new ExecutorFragment(Types._HvacMode, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _HvacMode__OclType = new ExecutorFragment(Types._HvacMode, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Light__Equipment = new ExecutorFragment(Types._Light, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Light__Light = new ExecutorFragment(Types._Light, ClassroomTables.Types._Light);
		private static final ExecutorFragment _Light__OclAny = new ExecutorFragment(Types._Light, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Light__OclElement = new ExecutorFragment(Types._Light, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _MetricType__MetricType = new ExecutorFragment(Types._MetricType, ClassroomTables.Types._MetricType);
		private static final ExecutorFragment _MetricType__OclAny = new ExecutorFragment(Types._MetricType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _MetricType__OclElement = new ExecutorFragment(Types._MetricType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _MetricType__OclEnumeration = new ExecutorFragment(Types._MetricType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _MetricType__OclType = new ExecutorFragment(Types._MetricType, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _NotifyAction__Action = new ExecutorFragment(Types._NotifyAction, ClassroomTables.Types._Action);
		private static final ExecutorFragment _NotifyAction__NotifyAction = new ExecutorFragment(Types._NotifyAction, ClassroomTables.Types._NotifyAction);
		private static final ExecutorFragment _NotifyAction__OclAny = new ExecutorFragment(Types._NotifyAction, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _NotifyAction__OclElement = new ExecutorFragment(Types._NotifyAction, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _OperationalState__OclAny = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _OperationalState__OclElement = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _OperationalState__OclEnumeration = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _OperationalState__OclType = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _OperationalState__OperationalState = new ExecutorFragment(Types._OperationalState, ClassroomTables.Types._OperationalState);

		private static final ExecutorFragment _PowerAction__Action = new ExecutorFragment(Types._PowerAction, ClassroomTables.Types._Action);
		private static final ExecutorFragment _PowerAction__DeviceAction = new ExecutorFragment(Types._PowerAction, ClassroomTables.Types._DeviceAction);
		private static final ExecutorFragment _PowerAction__OclAny = new ExecutorFragment(Types._PowerAction, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _PowerAction__OclElement = new ExecutorFragment(Types._PowerAction, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _PowerAction__PowerAction = new ExecutorFragment(Types._PowerAction, ClassroomTables.Types._PowerAction);

		private static final ExecutorFragment _PowerCommand__OclAny = new ExecutorFragment(Types._PowerCommand, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _PowerCommand__OclElement = new ExecutorFragment(Types._PowerCommand, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _PowerCommand__OclEnumeration = new ExecutorFragment(Types._PowerCommand, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _PowerCommand__OclType = new ExecutorFragment(Types._PowerCommand, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _PowerCommand__PowerCommand = new ExecutorFragment(Types._PowerCommand, ClassroomTables.Types._PowerCommand);

		private static final ExecutorFragment _Projector__Equipment = new ExecutorFragment(Types._Projector, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Projector__OclAny = new ExecutorFragment(Types._Projector, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Projector__OclElement = new ExecutorFragment(Types._Projector, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Projector__Projector = new ExecutorFragment(Types._Projector, ClassroomTables.Types._Projector);

		private static final ExecutorFragment _ScheduleSlot__OclAny = new ExecutorFragment(Types._ScheduleSlot, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ScheduleSlot__OclElement = new ExecutorFragment(Types._ScheduleSlot, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ScheduleSlot__ScheduleSlot = new ExecutorFragment(Types._ScheduleSlot, ClassroomTables.Types._ScheduleSlot);

		private static final ExecutorFragment _Sensor__OclAny = new ExecutorFragment(Types._Sensor, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Sensor__OclElement = new ExecutorFragment(Types._Sensor, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Sensor__Sensor = new ExecutorFragment(Types._Sensor, ClassroomTables.Types._Sensor);

		private static final ExecutorFragment _SensorType__OclAny = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SensorType__OclElement = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SensorType__OclEnumeration = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _SensorType__OclType = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _SensorType__SensorType = new ExecutorFragment(Types._SensorType, ClassroomTables.Types._SensorType);

		private static final ExecutorFragment _SetHvacModeAction__Action = new ExecutorFragment(Types._SetHvacModeAction, ClassroomTables.Types._Action);
		private static final ExecutorFragment _SetHvacModeAction__DeviceAction = new ExecutorFragment(Types._SetHvacModeAction, ClassroomTables.Types._DeviceAction);
		private static final ExecutorFragment _SetHvacModeAction__OclAny = new ExecutorFragment(Types._SetHvacModeAction, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SetHvacModeAction__OclElement = new ExecutorFragment(Types._SetHvacModeAction, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SetHvacModeAction__SetHvacModeAction = new ExecutorFragment(Types._SetHvacModeAction, ClassroomTables.Types._SetHvacModeAction);

		private static final ExecutorFragment _Simulation__OclAny = new ExecutorFragment(Types._Simulation, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Simulation__OclElement = new ExecutorFragment(Types._Simulation, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Simulation__Simulation = new ExecutorFragment(Types._Simulation, ClassroomTables.Types._Simulation);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Action__AutomationRule__actions = new ExecutorPropertyWithImplementation("AutomationRule", Types._Action, 0, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__ACTIONS));

		public static final ExecutorProperty _AutomationRule__actions = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__ACTIONS, Types._AutomationRule, 0);
		public static final ExecutorProperty _AutomationRule__classroom = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CLASSROOM, Types._AutomationRule, 1);
		public static final ExecutorProperty _AutomationRule__conditions = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CONDITIONS, Types._AutomationRule, 2);
		public static final ExecutorProperty _AutomationRule__name = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__NAME, Types._AutomationRule, 3);
		public static final ExecutorProperty _AutomationRule__CampusTwin__rules = new ExecutorPropertyWithImplementation("CampusTwin", Types._AutomationRule, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CAMPUS_TWIN__RULES));

		public static final ExecutorProperty _CampusTwin__classrooms = new EcoreExecutorProperty(ClassroomPackage.Literals.CAMPUS_TWIN__CLASSROOMS, Types._CampusTwin, 0);
		public static final ExecutorProperty _CampusTwin__courses = new EcoreExecutorProperty(ClassroomPackage.Literals.CAMPUS_TWIN__COURSES, Types._CampusTwin, 1);
		public static final ExecutorProperty _CampusTwin__name = new EcoreExecutorProperty(ClassroomPackage.Literals.CAMPUS_TWIN__NAME, Types._CampusTwin, 2);
		public static final ExecutorProperty _CampusTwin__rules = new EcoreExecutorProperty(ClassroomPackage.Literals.CAMPUS_TWIN__RULES, Types._CampusTwin, 3);
		public static final ExecutorProperty _CampusTwin__simulations = new EcoreExecutorProperty(ClassroomPackage.Literals.CAMPUS_TWIN__SIMULATIONS, Types._CampusTwin, 4);

		public static final ExecutorProperty _Classroom__capacity = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__CAPACITY, Types._Classroom, 0);
		public static final ExecutorProperty _Classroom__equipment = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__EQUIPMENT, Types._Classroom, 1);
		public static final ExecutorProperty _Classroom__floor = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__FLOOR, Types._Classroom, 2);
		public static final ExecutorProperty _Classroom__id = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__ID, Types._Classroom, 3);
		public static final ExecutorProperty _Classroom__name = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__NAME, Types._Classroom, 4);
		public static final ExecutorProperty _Classroom__sensors = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__SENSORS, Types._Classroom, 5);
		public static final ExecutorProperty _Classroom__AutomationRule__classroom = new ExecutorPropertyWithImplementation("AutomationRule", Types._Classroom, 6, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CLASSROOM));
		public static final ExecutorProperty _Classroom__CampusTwin__classrooms = new ExecutorPropertyWithImplementation("CampusTwin", Types._Classroom, 7, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CAMPUS_TWIN__CLASSROOMS));
		public static final ExecutorProperty _Classroom__ScheduleSlot__classroom = new ExecutorPropertyWithImplementation("ScheduleSlot", Types._Classroom, 8, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SCHEDULE_SLOT__CLASSROOM));
		public static final ExecutorProperty _Classroom__Simulation__classroom = new ExecutorPropertyWithImplementation("Simulation", Types._Classroom, 9, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SIMULATION__CLASSROOM));

		public static final ExecutorProperty _Condition__durationMinutes = new EcoreExecutorProperty(ClassroomPackage.Literals.CONDITION__DURATION_MINUTES, Types._Condition, 0);
		public static final ExecutorProperty _Condition__metric = new EcoreExecutorProperty(ClassroomPackage.Literals.CONDITION__METRIC, Types._Condition, 1);
		public static final ExecutorProperty _Condition__operator = new EcoreExecutorProperty(ClassroomPackage.Literals.CONDITION__OPERATOR, Types._Condition, 2);
		public static final ExecutorProperty _Condition__threshold = new EcoreExecutorProperty(ClassroomPackage.Literals.CONDITION__THRESHOLD, Types._Condition, 3);
		public static final ExecutorProperty _Condition__AutomationRule__conditions = new ExecutorPropertyWithImplementation("AutomationRule", Types._Condition, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CONDITIONS));

		public static final ExecutorProperty _Course__code = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__CODE, Types._Course, 0);
		public static final ExecutorProperty _Course__enrolledCount = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__ENROLLED_COUNT, Types._Course, 1);
		public static final ExecutorProperty _Course__name = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__NAME, Types._Course, 2);
		public static final ExecutorProperty _Course__slots = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__SLOTS, Types._Course, 3);
		public static final ExecutorProperty _Course__CampusTwin__courses = new ExecutorPropertyWithImplementation("CampusTwin", Types._Course, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CAMPUS_TWIN__COURSES));

		public static final ExecutorProperty _DeviceAction__equipment = new EcoreExecutorProperty(ClassroomPackage.Literals.DEVICE_ACTION__EQUIPMENT, Types._DeviceAction, 0);

		public static final ExecutorProperty _Equipment__id = new EcoreExecutorProperty(ClassroomPackage.Literals.EQUIPMENT__ID, Types._Equipment, 0);
		public static final ExecutorProperty _Equipment__state = new EcoreExecutorProperty(ClassroomPackage.Literals.EQUIPMENT__STATE, Types._Equipment, 1);
		public static final ExecutorProperty _Equipment__Classroom__equipment = new ExecutorPropertyWithImplementation("Classroom", Types._Equipment, 2, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CLASSROOM__EQUIPMENT));
		public static final ExecutorProperty _Equipment__DeviceAction__equipment = new ExecutorPropertyWithImplementation("DeviceAction", Types._Equipment, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.DEVICE_ACTION__EQUIPMENT));

		public static final ExecutorProperty _HVAC__mode = new EcoreExecutorProperty(ClassroomPackage.Literals.HVAC__MODE, Types._HVAC, 0);

		public static final ExecutorProperty _NotifyAction__message = new EcoreExecutorProperty(ClassroomPackage.Literals.NOTIFY_ACTION__MESSAGE, Types._NotifyAction, 0);

		public static final ExecutorProperty _PowerAction__command = new EcoreExecutorProperty(ClassroomPackage.Literals.POWER_ACTION__COMMAND, Types._PowerAction, 0);

		public static final ExecutorProperty _ScheduleSlot__classroom = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE_SLOT__CLASSROOM, Types._ScheduleSlot, 0);
		public static final ExecutorProperty _ScheduleSlot__day = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE_SLOT__DAY, Types._ScheduleSlot, 1);
		public static final ExecutorProperty _ScheduleSlot__endMinute = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE_SLOT__END_MINUTE, Types._ScheduleSlot, 2);
		public static final ExecutorProperty _ScheduleSlot__startMinute = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE_SLOT__START_MINUTE, Types._ScheduleSlot, 3);
		public static final ExecutorProperty _ScheduleSlot__Course__slots = new ExecutorPropertyWithImplementation("Course", Types._ScheduleSlot, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.COURSE__SLOTS));

		public static final ExecutorProperty _Sensor__id = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__ID, Types._Sensor, 0);
		public static final ExecutorProperty _Sensor__intervalMinutes = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__INTERVAL_MINUTES, Types._Sensor, 1);
		public static final ExecutorProperty _Sensor__type = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__TYPE, Types._Sensor, 2);
		public static final ExecutorProperty _Sensor__Classroom__sensors = new ExecutorPropertyWithImplementation("Classroom", Types._Sensor, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CLASSROOM__SENSORS));

		public static final ExecutorProperty _SetHvacModeAction__targetMode = new EcoreExecutorProperty(ClassroomPackage.Literals.SET_HVAC_MODE_ACTION__TARGET_MODE, Types._SetHvacModeAction, 0);

		public static final ExecutorProperty _Simulation__classroom = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__CLASSROOM, Types._Simulation, 0);
		public static final ExecutorProperty _Simulation__durationMinutes = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__DURATION_MINUTES, Types._Simulation, 1);
		public static final ExecutorProperty _Simulation__name = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__NAME, Types._Simulation, 2);
		public static final ExecutorProperty _Simulation__startMinute = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__START_MINUTE, Types._Simulation, 3);
		public static final ExecutorProperty _Simulation__stepMinutes = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__STEP_MINUTES, Types._Simulation, 4);
		public static final ExecutorProperty _Simulation__CampusTwin__simulations = new ExecutorPropertyWithImplementation("CampusTwin", Types._Simulation, 5, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CAMPUS_TWIN__SIMULATIONS));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Action =
			{
				Fragments._Action__OclAny /* 0 */,
				Fragments._Action__OclElement /* 1 */,
				Fragments._Action__Action /* 2 */
			};
		private static final int /*@NonNull*/ [] __Action = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _AutomationRule =
			{
				Fragments._AutomationRule__OclAny /* 0 */,
				Fragments._AutomationRule__OclElement /* 1 */,
				Fragments._AutomationRule__AutomationRule /* 2 */
			};
		private static final int /*@NonNull*/ [] __AutomationRule = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _CampusTwin =
			{
				Fragments._CampusTwin__OclAny /* 0 */,
				Fragments._CampusTwin__OclElement /* 1 */,
				Fragments._CampusTwin__CampusTwin /* 2 */
			};
		private static final int /*@NonNull*/ [] __CampusTwin = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Classroom =
			{
				Fragments._Classroom__OclAny /* 0 */,
				Fragments._Classroom__OclElement /* 1 */,
				Fragments._Classroom__Classroom /* 2 */
			};
		private static final int /*@NonNull*/ [] __Classroom = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ComparisonOp =
			{
				Fragments._ComparisonOp__OclAny /* 0 */,
				Fragments._ComparisonOp__OclElement /* 1 */,
				Fragments._ComparisonOp__OclType /* 2 */,
				Fragments._ComparisonOp__OclEnumeration /* 3 */,
				Fragments._ComparisonOp__ComparisonOp /* 4 */
			};
		private static final int /*@NonNull*/ [] __ComparisonOp = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Condition =
			{
				Fragments._Condition__OclAny /* 0 */,
				Fragments._Condition__OclElement /* 1 */,
				Fragments._Condition__Condition /* 2 */
			};
		private static final int /*@NonNull*/ [] __Condition = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Course =
			{
				Fragments._Course__OclAny /* 0 */,
				Fragments._Course__OclElement /* 1 */,
				Fragments._Course__Course /* 2 */
			};
		private static final int /*@NonNull*/ [] __Course = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _DayOfWeek =
			{
				Fragments._DayOfWeek__OclAny /* 0 */,
				Fragments._DayOfWeek__OclElement /* 1 */,
				Fragments._DayOfWeek__OclType /* 2 */,
				Fragments._DayOfWeek__OclEnumeration /* 3 */,
				Fragments._DayOfWeek__DayOfWeek /* 4 */
			};
		private static final int /*@NonNull*/ [] __DayOfWeek = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _DeviceAction =
			{
				Fragments._DeviceAction__OclAny /* 0 */,
				Fragments._DeviceAction__OclElement /* 1 */,
				Fragments._DeviceAction__Action /* 2 */,
				Fragments._DeviceAction__DeviceAction /* 3 */
			};
		private static final int /*@NonNull*/ [] __DeviceAction = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Equipment =
			{
				Fragments._Equipment__OclAny /* 0 */,
				Fragments._Equipment__OclElement /* 1 */,
				Fragments._Equipment__Equipment /* 2 */
			};
		private static final int /*@NonNull*/ [] __Equipment = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _HVAC =
			{
				Fragments._HVAC__OclAny /* 0 */,
				Fragments._HVAC__OclElement /* 1 */,
				Fragments._HVAC__Equipment /* 2 */,
				Fragments._HVAC__HVAC /* 3 */
			};
		private static final int /*@NonNull*/ [] __HVAC = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _HvacMode =
			{
				Fragments._HvacMode__OclAny /* 0 */,
				Fragments._HvacMode__OclElement /* 1 */,
				Fragments._HvacMode__OclType /* 2 */,
				Fragments._HvacMode__OclEnumeration /* 3 */,
				Fragments._HvacMode__HvacMode /* 4 */
			};
		private static final int /*@NonNull*/ [] __HvacMode = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Light =
			{
				Fragments._Light__OclAny /* 0 */,
				Fragments._Light__OclElement /* 1 */,
				Fragments._Light__Equipment /* 2 */,
				Fragments._Light__Light /* 3 */
			};
		private static final int /*@NonNull*/ [] __Light = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _MetricType =
			{
				Fragments._MetricType__OclAny /* 0 */,
				Fragments._MetricType__OclElement /* 1 */,
				Fragments._MetricType__OclType /* 2 */,
				Fragments._MetricType__OclEnumeration /* 3 */,
				Fragments._MetricType__MetricType /* 4 */
			};
		private static final int /*@NonNull*/ [] __MetricType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _NotifyAction =
			{
				Fragments._NotifyAction__OclAny /* 0 */,
				Fragments._NotifyAction__OclElement /* 1 */,
				Fragments._NotifyAction__Action /* 2 */,
				Fragments._NotifyAction__NotifyAction /* 3 */
			};
		private static final int /*@NonNull*/ [] __NotifyAction = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _OperationalState =
			{
				Fragments._OperationalState__OclAny /* 0 */,
				Fragments._OperationalState__OclElement /* 1 */,
				Fragments._OperationalState__OclType /* 2 */,
				Fragments._OperationalState__OclEnumeration /* 3 */,
				Fragments._OperationalState__OperationalState /* 4 */
			};
		private static final int /*@NonNull*/ [] __OperationalState = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _PowerAction =
			{
				Fragments._PowerAction__OclAny /* 0 */,
				Fragments._PowerAction__OclElement /* 1 */,
				Fragments._PowerAction__Action /* 2 */,
				Fragments._PowerAction__DeviceAction /* 3 */,
				Fragments._PowerAction__PowerAction /* 4 */
			};
		private static final int /*@NonNull*/ [] __PowerAction = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _PowerCommand =
			{
				Fragments._PowerCommand__OclAny /* 0 */,
				Fragments._PowerCommand__OclElement /* 1 */,
				Fragments._PowerCommand__OclType /* 2 */,
				Fragments._PowerCommand__OclEnumeration /* 3 */,
				Fragments._PowerCommand__PowerCommand /* 4 */
			};
		private static final int /*@NonNull*/ [] __PowerCommand = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Projector =
			{
				Fragments._Projector__OclAny /* 0 */,
				Fragments._Projector__OclElement /* 1 */,
				Fragments._Projector__Equipment /* 2 */,
				Fragments._Projector__Projector /* 3 */
			};
		private static final int /*@NonNull*/ [] __Projector = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ScheduleSlot =
			{
				Fragments._ScheduleSlot__OclAny /* 0 */,
				Fragments._ScheduleSlot__OclElement /* 1 */,
				Fragments._ScheduleSlot__ScheduleSlot /* 2 */
			};
		private static final int /*@NonNull*/ [] __ScheduleSlot = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Sensor =
			{
				Fragments._Sensor__OclAny /* 0 */,
				Fragments._Sensor__OclElement /* 1 */,
				Fragments._Sensor__Sensor /* 2 */
			};
		private static final int /*@NonNull*/ [] __Sensor = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SensorType =
			{
				Fragments._SensorType__OclAny /* 0 */,
				Fragments._SensorType__OclElement /* 1 */,
				Fragments._SensorType__OclType /* 2 */,
				Fragments._SensorType__OclEnumeration /* 3 */,
				Fragments._SensorType__SensorType /* 4 */
			};
		private static final int /*@NonNull*/ [] __SensorType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SetHvacModeAction =
			{
				Fragments._SetHvacModeAction__OclAny /* 0 */,
				Fragments._SetHvacModeAction__OclElement /* 1 */,
				Fragments._SetHvacModeAction__Action /* 2 */,
				Fragments._SetHvacModeAction__DeviceAction /* 3 */,
				Fragments._SetHvacModeAction__SetHvacModeAction /* 4 */
			};
		private static final int /*@NonNull*/ [] __SetHvacModeAction = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Simulation =
			{
				Fragments._Simulation__OclAny /* 0 */,
				Fragments._Simulation__OclElement /* 1 */,
				Fragments._Simulation__Simulation /* 2 */
			};
		private static final int /*@NonNull*/ [] __Simulation = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Action.initFragments(_Action, __Action);
			Types._AutomationRule.initFragments(_AutomationRule, __AutomationRule);
			Types._CampusTwin.initFragments(_CampusTwin, __CampusTwin);
			Types._Classroom.initFragments(_Classroom, __Classroom);
			Types._ComparisonOp.initFragments(_ComparisonOp, __ComparisonOp);
			Types._Condition.initFragments(_Condition, __Condition);
			Types._Course.initFragments(_Course, __Course);
			Types._DayOfWeek.initFragments(_DayOfWeek, __DayOfWeek);
			Types._DeviceAction.initFragments(_DeviceAction, __DeviceAction);
			Types._Equipment.initFragments(_Equipment, __Equipment);
			Types._HVAC.initFragments(_HVAC, __HVAC);
			Types._HvacMode.initFragments(_HvacMode, __HvacMode);
			Types._Light.initFragments(_Light, __Light);
			Types._MetricType.initFragments(_MetricType, __MetricType);
			Types._NotifyAction.initFragments(_NotifyAction, __NotifyAction);
			Types._OperationalState.initFragments(_OperationalState, __OperationalState);
			Types._PowerAction.initFragments(_PowerAction, __PowerAction);
			Types._PowerCommand.initFragments(_PowerCommand, __PowerCommand);
			Types._Projector.initFragments(_Projector, __Projector);
			Types._ScheduleSlot.initFragments(_ScheduleSlot, __ScheduleSlot);
			Types._Sensor.initFragments(_Sensor, __Sensor);
			Types._SensorType.initFragments(_SensorType, __SensorType);
			Types._SetHvacModeAction.initFragments(_SetHvacModeAction, __SetHvacModeAction);
			Types._Simulation.initFragments(_Simulation, __Simulation);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Action__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__AutomationRule = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _CampusTwin__CampusTwin = {};
		private static final ExecutorOperation /*@NonNull*/ [] _CampusTwin__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _CampusTwin__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__Classroom = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOp__ComparisonOp = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOp__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOp__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOp__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOp__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Condition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Course__Course = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Course__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Course__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__DayOfWeek = {};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _DeviceAction__DeviceAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _DeviceAction__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _DeviceAction__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DeviceAction__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__HVAC = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _HvacMode__HvacMode = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HvacMode__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HvacMode__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HvacMode__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HvacMode__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Light__Light = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _MetricType__MetricType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _MetricType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _MetricType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _MetricType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _MetricType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _NotifyAction__NotifyAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _NotifyAction__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _NotifyAction__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _NotifyAction__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OperationalState = {};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _PowerAction__PowerAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerAction__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerAction__DeviceAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerAction__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerAction__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _PowerCommand__PowerCommand = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerCommand__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerCommand__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerCommand__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PowerCommand__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Projector__Projector = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ScheduleSlot__ScheduleSlot = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ScheduleSlot__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ScheduleSlot__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__Sensor = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__SensorType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SetHvacModeAction__SetHvacModeAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SetHvacModeAction__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SetHvacModeAction__DeviceAction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SetHvacModeAction__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SetHvacModeAction__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__Simulation = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initOperations(_Action__Action);
			Fragments._Action__OclAny.initOperations(_Action__OclAny);
			Fragments._Action__OclElement.initOperations(_Action__OclElement);

			Fragments._AutomationRule__AutomationRule.initOperations(_AutomationRule__AutomationRule);
			Fragments._AutomationRule__OclAny.initOperations(_AutomationRule__OclAny);
			Fragments._AutomationRule__OclElement.initOperations(_AutomationRule__OclElement);

			Fragments._CampusTwin__CampusTwin.initOperations(_CampusTwin__CampusTwin);
			Fragments._CampusTwin__OclAny.initOperations(_CampusTwin__OclAny);
			Fragments._CampusTwin__OclElement.initOperations(_CampusTwin__OclElement);

			Fragments._Classroom__Classroom.initOperations(_Classroom__Classroom);
			Fragments._Classroom__OclAny.initOperations(_Classroom__OclAny);
			Fragments._Classroom__OclElement.initOperations(_Classroom__OclElement);

			Fragments._ComparisonOp__ComparisonOp.initOperations(_ComparisonOp__ComparisonOp);
			Fragments._ComparisonOp__OclAny.initOperations(_ComparisonOp__OclAny);
			Fragments._ComparisonOp__OclElement.initOperations(_ComparisonOp__OclElement);
			Fragments._ComparisonOp__OclEnumeration.initOperations(_ComparisonOp__OclEnumeration);
			Fragments._ComparisonOp__OclType.initOperations(_ComparisonOp__OclType);

			Fragments._Condition__Condition.initOperations(_Condition__Condition);
			Fragments._Condition__OclAny.initOperations(_Condition__OclAny);
			Fragments._Condition__OclElement.initOperations(_Condition__OclElement);

			Fragments._Course__Course.initOperations(_Course__Course);
			Fragments._Course__OclAny.initOperations(_Course__OclAny);
			Fragments._Course__OclElement.initOperations(_Course__OclElement);

			Fragments._DayOfWeek__DayOfWeek.initOperations(_DayOfWeek__DayOfWeek);
			Fragments._DayOfWeek__OclAny.initOperations(_DayOfWeek__OclAny);
			Fragments._DayOfWeek__OclElement.initOperations(_DayOfWeek__OclElement);
			Fragments._DayOfWeek__OclEnumeration.initOperations(_DayOfWeek__OclEnumeration);
			Fragments._DayOfWeek__OclType.initOperations(_DayOfWeek__OclType);

			Fragments._DeviceAction__Action.initOperations(_DeviceAction__Action);
			Fragments._DeviceAction__DeviceAction.initOperations(_DeviceAction__DeviceAction);
			Fragments._DeviceAction__OclAny.initOperations(_DeviceAction__OclAny);
			Fragments._DeviceAction__OclElement.initOperations(_DeviceAction__OclElement);

			Fragments._Equipment__Equipment.initOperations(_Equipment__Equipment);
			Fragments._Equipment__OclAny.initOperations(_Equipment__OclAny);
			Fragments._Equipment__OclElement.initOperations(_Equipment__OclElement);

			Fragments._HVAC__Equipment.initOperations(_HVAC__Equipment);
			Fragments._HVAC__HVAC.initOperations(_HVAC__HVAC);
			Fragments._HVAC__OclAny.initOperations(_HVAC__OclAny);
			Fragments._HVAC__OclElement.initOperations(_HVAC__OclElement);

			Fragments._HvacMode__HvacMode.initOperations(_HvacMode__HvacMode);
			Fragments._HvacMode__OclAny.initOperations(_HvacMode__OclAny);
			Fragments._HvacMode__OclElement.initOperations(_HvacMode__OclElement);
			Fragments._HvacMode__OclEnumeration.initOperations(_HvacMode__OclEnumeration);
			Fragments._HvacMode__OclType.initOperations(_HvacMode__OclType);

			Fragments._Light__Equipment.initOperations(_Light__Equipment);
			Fragments._Light__Light.initOperations(_Light__Light);
			Fragments._Light__OclAny.initOperations(_Light__OclAny);
			Fragments._Light__OclElement.initOperations(_Light__OclElement);

			Fragments._MetricType__MetricType.initOperations(_MetricType__MetricType);
			Fragments._MetricType__OclAny.initOperations(_MetricType__OclAny);
			Fragments._MetricType__OclElement.initOperations(_MetricType__OclElement);
			Fragments._MetricType__OclEnumeration.initOperations(_MetricType__OclEnumeration);
			Fragments._MetricType__OclType.initOperations(_MetricType__OclType);

			Fragments._NotifyAction__Action.initOperations(_NotifyAction__Action);
			Fragments._NotifyAction__NotifyAction.initOperations(_NotifyAction__NotifyAction);
			Fragments._NotifyAction__OclAny.initOperations(_NotifyAction__OclAny);
			Fragments._NotifyAction__OclElement.initOperations(_NotifyAction__OclElement);

			Fragments._OperationalState__OclAny.initOperations(_OperationalState__OclAny);
			Fragments._OperationalState__OclElement.initOperations(_OperationalState__OclElement);
			Fragments._OperationalState__OclEnumeration.initOperations(_OperationalState__OclEnumeration);
			Fragments._OperationalState__OclType.initOperations(_OperationalState__OclType);
			Fragments._OperationalState__OperationalState.initOperations(_OperationalState__OperationalState);

			Fragments._PowerAction__Action.initOperations(_PowerAction__Action);
			Fragments._PowerAction__DeviceAction.initOperations(_PowerAction__DeviceAction);
			Fragments._PowerAction__OclAny.initOperations(_PowerAction__OclAny);
			Fragments._PowerAction__OclElement.initOperations(_PowerAction__OclElement);
			Fragments._PowerAction__PowerAction.initOperations(_PowerAction__PowerAction);

			Fragments._PowerCommand__OclAny.initOperations(_PowerCommand__OclAny);
			Fragments._PowerCommand__OclElement.initOperations(_PowerCommand__OclElement);
			Fragments._PowerCommand__OclEnumeration.initOperations(_PowerCommand__OclEnumeration);
			Fragments._PowerCommand__OclType.initOperations(_PowerCommand__OclType);
			Fragments._PowerCommand__PowerCommand.initOperations(_PowerCommand__PowerCommand);

			Fragments._Projector__Equipment.initOperations(_Projector__Equipment);
			Fragments._Projector__OclAny.initOperations(_Projector__OclAny);
			Fragments._Projector__OclElement.initOperations(_Projector__OclElement);
			Fragments._Projector__Projector.initOperations(_Projector__Projector);

			Fragments._ScheduleSlot__OclAny.initOperations(_ScheduleSlot__OclAny);
			Fragments._ScheduleSlot__OclElement.initOperations(_ScheduleSlot__OclElement);
			Fragments._ScheduleSlot__ScheduleSlot.initOperations(_ScheduleSlot__ScheduleSlot);

			Fragments._Sensor__OclAny.initOperations(_Sensor__OclAny);
			Fragments._Sensor__OclElement.initOperations(_Sensor__OclElement);
			Fragments._Sensor__Sensor.initOperations(_Sensor__Sensor);

			Fragments._SensorType__OclAny.initOperations(_SensorType__OclAny);
			Fragments._SensorType__OclElement.initOperations(_SensorType__OclElement);
			Fragments._SensorType__OclEnumeration.initOperations(_SensorType__OclEnumeration);
			Fragments._SensorType__OclType.initOperations(_SensorType__OclType);
			Fragments._SensorType__SensorType.initOperations(_SensorType__SensorType);

			Fragments._SetHvacModeAction__Action.initOperations(_SetHvacModeAction__Action);
			Fragments._SetHvacModeAction__DeviceAction.initOperations(_SetHvacModeAction__DeviceAction);
			Fragments._SetHvacModeAction__OclAny.initOperations(_SetHvacModeAction__OclAny);
			Fragments._SetHvacModeAction__OclElement.initOperations(_SetHvacModeAction__OclElement);
			Fragments._SetHvacModeAction__SetHvacModeAction.initOperations(_SetHvacModeAction__SetHvacModeAction);

			Fragments._Simulation__OclAny.initOperations(_Simulation__OclAny);
			Fragments._Simulation__OclElement.initOperations(_Simulation__OclElement);
			Fragments._Simulation__Simulation.initOperations(_Simulation__Simulation);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Action = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _AutomationRule = {
			ClassroomTables.Properties._AutomationRule__actions,
			ClassroomTables.Properties._AutomationRule__classroom,
			ClassroomTables.Properties._AutomationRule__conditions,
			ClassroomTables.Properties._AutomationRule__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _CampusTwin = {
			ClassroomTables.Properties._CampusTwin__classrooms,
			ClassroomTables.Properties._CampusTwin__courses,
			ClassroomTables.Properties._CampusTwin__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._CampusTwin__rules,
			ClassroomTables.Properties._CampusTwin__simulations
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Classroom = {
			ClassroomTables.Properties._Classroom__capacity,
			ClassroomTables.Properties._Classroom__equipment,
			ClassroomTables.Properties._Classroom__floor,
			ClassroomTables.Properties._Classroom__id,
			ClassroomTables.Properties._Classroom__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Classroom__sensors
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ComparisonOp = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Condition = {
			ClassroomTables.Properties._Condition__durationMinutes,
			ClassroomTables.Properties._Condition__metric,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Condition__operator,
			ClassroomTables.Properties._Condition__threshold
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Course = {
			ClassroomTables.Properties._Course__code,
			ClassroomTables.Properties._Course__enrolledCount,
			ClassroomTables.Properties._Course__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Course__slots
		};

		private static final ExecutorProperty /*@NonNull*/ [] _DayOfWeek = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _DeviceAction = {
			ClassroomTables.Properties._DeviceAction__equipment,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Equipment = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _HVAC = {
			ClassroomTables.Properties._Equipment__id,
			ClassroomTables.Properties._HVAC__mode,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _HvacMode = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Light = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _MetricType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _NotifyAction = {
			ClassroomTables.Properties._NotifyAction__message,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _OperationalState = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _PowerAction = {
			ClassroomTables.Properties._PowerAction__command,
			ClassroomTables.Properties._DeviceAction__equipment,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _PowerCommand = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Projector = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ScheduleSlot = {
			ClassroomTables.Properties._ScheduleSlot__classroom,
			ClassroomTables.Properties._ScheduleSlot__day,
			ClassroomTables.Properties._ScheduleSlot__endMinute,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._ScheduleSlot__startMinute
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Sensor = {
			ClassroomTables.Properties._Sensor__id,
			ClassroomTables.Properties._Sensor__intervalMinutes,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Sensor__type
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SensorType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SetHvacModeAction = {
			ClassroomTables.Properties._DeviceAction__equipment,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._SetHvacModeAction__targetMode
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Simulation = {
			ClassroomTables.Properties._Simulation__classroom,
			ClassroomTables.Properties._Simulation__durationMinutes,
			ClassroomTables.Properties._Simulation__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Simulation__startMinute,
			ClassroomTables.Properties._Simulation__stepMinutes
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initProperties(_Action);
			Fragments._AutomationRule__AutomationRule.initProperties(_AutomationRule);
			Fragments._CampusTwin__CampusTwin.initProperties(_CampusTwin);
			Fragments._Classroom__Classroom.initProperties(_Classroom);
			Fragments._ComparisonOp__ComparisonOp.initProperties(_ComparisonOp);
			Fragments._Condition__Condition.initProperties(_Condition);
			Fragments._Course__Course.initProperties(_Course);
			Fragments._DayOfWeek__DayOfWeek.initProperties(_DayOfWeek);
			Fragments._DeviceAction__DeviceAction.initProperties(_DeviceAction);
			Fragments._Equipment__Equipment.initProperties(_Equipment);
			Fragments._HVAC__HVAC.initProperties(_HVAC);
			Fragments._HvacMode__HvacMode.initProperties(_HvacMode);
			Fragments._Light__Light.initProperties(_Light);
			Fragments._MetricType__MetricType.initProperties(_MetricType);
			Fragments._NotifyAction__NotifyAction.initProperties(_NotifyAction);
			Fragments._OperationalState__OperationalState.initProperties(_OperationalState);
			Fragments._PowerAction__PowerAction.initProperties(_PowerAction);
			Fragments._PowerCommand__PowerCommand.initProperties(_PowerCommand);
			Fragments._Projector__Projector.initProperties(_Projector);
			Fragments._ScheduleSlot__ScheduleSlot.initProperties(_ScheduleSlot);
			Fragments._Sensor__Sensor.initProperties(_Sensor);
			Fragments._SensorType__SensorType.initProperties(_SensorType);
			Fragments._SetHvacModeAction__SetHvacModeAction.initProperties(_SetHvacModeAction);
			Fragments._Simulation__Simulation.initProperties(_Simulation);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _ComparisonOp__EQUALS = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OP.getEEnumLiteral("EQUALS"), Types._ComparisonOp, 0);
		public static final EcoreExecutorEnumerationLiteral _ComparisonOp__GREATER_THAN = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OP.getEEnumLiteral("GREATER_THAN"), Types._ComparisonOp, 1);
		public static final EcoreExecutorEnumerationLiteral _ComparisonOp__LESS_THAN = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OP.getEEnumLiteral("LESS_THAN"), Types._ComparisonOp, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _ComparisonOp = {
			_ComparisonOp__EQUALS,
			_ComparisonOp__GREATER_THAN,
			_ComparisonOp__LESS_THAN
		};

		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__MONDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("MONDAY"), Types._DayOfWeek, 0);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__TUESDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("TUESDAY"), Types._DayOfWeek, 1);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__WEDNESDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("WEDNESDAY"), Types._DayOfWeek, 2);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__THURSDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("THURSDAY"), Types._DayOfWeek, 3);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__FRIDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("FRIDAY"), Types._DayOfWeek, 4);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__SATURDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("SATURDAY"), Types._DayOfWeek, 5);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__SUNDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("SUNDAY"), Types._DayOfWeek, 6);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _DayOfWeek = {
			_DayOfWeek__MONDAY,
			_DayOfWeek__TUESDAY,
			_DayOfWeek__WEDNESDAY,
			_DayOfWeek__THURSDAY,
			_DayOfWeek__FRIDAY,
			_DayOfWeek__SATURDAY,
			_DayOfWeek__SUNDAY
		};

		public static final EcoreExecutorEnumerationLiteral _HvacMode__OFF = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("OFF"), Types._HvacMode, 0);
		public static final EcoreExecutorEnumerationLiteral _HvacMode__HEATING = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("HEATING"), Types._HvacMode, 1);
		public static final EcoreExecutorEnumerationLiteral _HvacMode__COOLING = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("COOLING"), Types._HvacMode, 2);
		public static final EcoreExecutorEnumerationLiteral _HvacMode__AUTOMATIC = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("AUTOMATIC"), Types._HvacMode, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _HvacMode = {
			_HvacMode__OFF,
			_HvacMode__HEATING,
			_HvacMode__COOLING,
			_HvacMode__AUTOMATIC
		};

		public static final EcoreExecutorEnumerationLiteral _MetricType__OCCUPANCY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.METRIC_TYPE.getEEnumLiteral("OCCUPANCY"), Types._MetricType, 0);
		public static final EcoreExecutorEnumerationLiteral _MetricType__OCCUPANCY_PERCENT = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.METRIC_TYPE.getEEnumLiteral("OCCUPANCY_PERCENT"), Types._MetricType, 1);
		public static final EcoreExecutorEnumerationLiteral _MetricType__TEMPERATURE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.METRIC_TYPE.getEEnumLiteral("TEMPERATURE"), Types._MetricType, 2);
		public static final EcoreExecutorEnumerationLiteral _MetricType__ILLUMINANCE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.METRIC_TYPE.getEEnumLiteral("ILLUMINANCE"), Types._MetricType, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _MetricType = {
			_MetricType__OCCUPANCY,
			_MetricType__OCCUPANCY_PERCENT,
			_MetricType__TEMPERATURE,
			_MetricType__ILLUMINANCE
		};

		public static final EcoreExecutorEnumerationLiteral _OperationalState__ACTIVE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.OPERATIONAL_STATE.getEEnumLiteral("ACTIVE"), Types._OperationalState, 0);
		public static final EcoreExecutorEnumerationLiteral _OperationalState__INACTIVE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.OPERATIONAL_STATE.getEEnumLiteral("INACTIVE"), Types._OperationalState, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _OperationalState = {
			_OperationalState__ACTIVE,
			_OperationalState__INACTIVE
		};

		public static final EcoreExecutorEnumerationLiteral _PowerCommand__TURN_ON = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.POWER_COMMAND.getEEnumLiteral("TURN_ON"), Types._PowerCommand, 0);
		public static final EcoreExecutorEnumerationLiteral _PowerCommand__TURN_OFF = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.POWER_COMMAND.getEEnumLiteral("TURN_OFF"), Types._PowerCommand, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _PowerCommand = {
			_PowerCommand__TURN_ON,
			_PowerCommand__TURN_OFF
		};

		public static final EcoreExecutorEnumerationLiteral _SensorType__OCCUPANCY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("OCCUPANCY"), Types._SensorType, 0);
		public static final EcoreExecutorEnumerationLiteral _SensorType__TEMPERATURE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("TEMPERATURE"), Types._SensorType, 1);
		public static final EcoreExecutorEnumerationLiteral _SensorType__ILLUMINANCE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("ILLUMINANCE"), Types._SensorType, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _SensorType = {
			_SensorType__OCCUPANCY,
			_SensorType__TEMPERATURE,
			_SensorType__ILLUMINANCE
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._ComparisonOp.initLiterals(_ComparisonOp);
			Types._DayOfWeek.initLiterals(_DayOfWeek);
			Types._HvacMode.initLiterals(_HvacMode);
			Types._MetricType.initLiterals(_MetricType);
			Types._OperationalState.initLiterals(_OperationalState);
			Types._PowerCommand.initLiterals(_PowerCommand);
			Types._SensorType.initLiterals(_SensorType);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new ClassroomTables();
	}

	private ClassroomTables() {
		super(ClassroomPackage.eNS_URI);
	}
}
