/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ClassroomTables;
import cmp453.group26.classroom.Equipment;
import cmp453.group26.classroom.Sensor;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;
import org.eclipse.ocl.pivot.library.string.StringTrimOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Classroom</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getCapacity <em>Capacity</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getFloor <em>Floor</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getEquipment <em>Equipment</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ClassroomImpl#getSensors <em>Sensors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ClassroomImpl extends MinimalEObjectImpl.Container implements Classroom {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = "";

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getCapacity() <em>Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacity()
	 * @generated
	 * @ordered
	 */
	protected static final int CAPACITY_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCapacity() <em>Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacity()
	 * @generated
	 * @ordered
	 */
	protected int capacity = CAPACITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getFloor() <em>Floor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFloor()
	 * @generated
	 * @ordered
	 */
	protected static final int FLOOR_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getFloor() <em>Floor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFloor()
	 * @generated
	 * @ordered
	 */
	protected int floor = FLOOR_EDEFAULT;

	/**
	 * The cached value of the '{@link #getEquipment() <em>Equipment</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEquipment()
	 * @generated
	 * @ordered
	 */
	protected EList<Equipment> equipment;

	/**
	 * The cached value of the '{@link #getSensors() <em>Sensors</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSensors()
	 * @generated
	 * @ordered
	 */
	protected EList<Sensor> sensors;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ClassroomImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.CLASSROOM;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCapacity() {
		return capacity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCapacity(int newCapacity) {
		int oldCapacity = capacity;
		capacity = newCapacity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__CAPACITY, oldCapacity,
					capacity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getFloor() {
		return floor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFloor(int newFloor) {
		int oldFloor = floor;
		floor = newFloor;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__FLOOR, oldFloor, floor));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Equipment> getEquipment() {
		if (equipment == null) {
			equipment = new EObjectContainmentEList<Equipment>(Equipment.class, this,
					ClassroomPackage.CLASSROOM__EQUIPMENT);
		}
		return equipment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Sensor> getSensors() {
		if (sensors == null) {
			sensors = new EObjectContainmentEList<Sensor>(Sensor.class, this, ClassroomPackage.CLASSROOM__SENSORS);
		}
		return sensors;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC02_PositiveCapacity(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC02_PositiveCapacity";
		try {
			/**
			 *
			 * inv DC02_PositiveCapacity:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.capacity > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int capacity = this.getCapacity();
				final /*@NonInvalid*/ IntegerValue BOXED_capacity = ValueUtil.integerValueOf(capacity);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_capacity, ClassroomTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean WF08_RequiredClassroomName(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::WF08_RequiredClassroomName";
		try {
			/**
			 *
			 * inv WF08_RequiredClassroomName:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.name <> null and
			 *         self.name.trim()
			 *         .size() > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___WF08_REQUIRED_CLASSROOM_NAME__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ Boolean result;
				final /*@NonInvalid*/ String name = this.getName();
				final /*@NonInvalid*/ String trim = StringTrimOperation.INSTANCE.evaluate(name);
				final /*@NonInvalid*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(trim);
				final /*@NonInvalid*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, size, ClassroomTables.INT_0).booleanValue();
				result = gt;
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC03_UniqueEquipmentId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC03_UniqueEquipmentId";
		try {
			/**
			 *
			 * inv DC03_UniqueEquipmentId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.equipment->forAll(e | e.id <> null and
			 *           e.id.trim()
			 *           .size() > 0) and
			 *         self.equipment->isUnique(e | e.id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					/*@Caught*/ Object CAUGHT_forAll;
					try {
						final /*@NonInvalid*/ List<Equipment> equipment = this.getEquipment();
						final /*@NonInvalid*/ OrderedSetValue BOXED_equipment = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Equipment, equipment);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_e_0 = BOXED_equipment.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_e_0.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ Equipment e_0 = (Equipment) ITERATOR_e_0.next();
							/**
							 * e.id <> null and e.id.trim().size() > 0
							 */
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ String id = e_0.getId();
								final /*@NonInvalid*/ boolean ne = id != null;
								final /*@Thrown*/ Boolean and;
								if (!ne) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_gt;
									try {
										if (id == null) {
											throw new InvalidValueException(
													"Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ String trim = StringTrimOperation.INSTANCE.evaluate(id);
										final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE
												.evaluate(trim);
										final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
												.evaluate(executor, size, ClassroomTables.INT_0).booleanValue();
										CAUGHT_gt = gt;
									} catch (Exception e) {
										CAUGHT_gt = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
										and = ValueUtil.FALSE_VALUE;
									} else {
										if (CAUGHT_gt instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_gt;
										}
										and = ValueUtil.TRUE_VALUE;
									}
								}
								CAUGHT_and = and;
							} catch (Exception e) {
								CAUGHT_and = ValueUtil.createInvalidValue(e);
							}
							//
							if (CAUGHT_and == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
								forAll = ValueUtil.FALSE_VALUE;
								break; // Stop immediately
							} else if (CAUGHT_and == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
								; // Carry on
							} else if (CAUGHT_and == null) { // Abnormal null body evaluation result
								if (accumulator == ValueUtil.TRUE_VALUE) {
									accumulator = null; // Cache a null failure
								}
							} else if (CAUGHT_and instanceof InvalidValueException) { // Abnormal exception evaluation result
								accumulator = CAUGHT_and; // Cache an exception failure
							} else { // Impossible badly typed result
								accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
							}
						}
						CAUGHT_forAll = forAll;
					} catch (Exception e) {
						CAUGHT_forAll = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_forAll == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_isUnique;
						try {
							final /*@NonInvalid*/ List<Equipment> equipment_0 = this.getEquipment();
							final /*@NonInvalid*/ OrderedSetValue BOXED_equipment_0 = idResolver
									.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Equipment, equipment_0);
							/*@Thrown*/ Accumulator accumulator_0 = ValueUtil
									.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Equipment);
							Iterator<Object> ITERATOR_e_1 = BOXED_equipment_0.iterator();
							/*@Thrown*/ boolean isUnique;
							while (true) {
								if (!ITERATOR_e_1.hasNext()) {
									isUnique = true;
									break;
								}
								/*@NonInvalid*/ Equipment e_1 = (Equipment) ITERATOR_e_1.next();
								/**
								 * e.id
								 */
								final /*@NonInvalid*/ String id_1 = e_1.getId();
								//
								if (accumulator_0.includes(id_1) == ValueUtil.TRUE_VALUE) {
									isUnique = false;
									break; // Abort after second find
								} else {
									accumulator_0.add(id_1);
								}
							}
							CAUGHT_isUnique = isUnique;
						} catch (Exception e) {
							CAUGHT_isUnique = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_isUnique == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_forAll instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_forAll;
							}
							if (CAUGHT_isUnique instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_isUnique;
							}
							if (CAUGHT_forAll == null) {
								result = null;
							} else {
								result = ValueUtil.TRUE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC04_UniqueSensorId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC04_UniqueSensorId";
		try {
			/**
			 *
			 * inv DC04_UniqueSensorId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.sensors->forAll(s | s.id <> null and
			 *           s.id.trim()
			 *           .size() > 0) and
			 *         self.sensors->isUnique(s | s.id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					/*@Caught*/ Object CAUGHT_forAll;
					try {
						final /*@NonInvalid*/ List<Sensor> sensors = this.getSensors();
						final /*@NonInvalid*/ OrderedSetValue BOXED_sensors = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Sensor, sensors);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_s = BOXED_sensors.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_s.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ Sensor s = (Sensor) ITERATOR_s.next();
							/**
							 * s.id <> null and s.id.trim().size() > 0
							 */
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ String id = s.getId();
								final /*@NonInvalid*/ boolean ne = id != null;
								final /*@Thrown*/ Boolean and;
								if (!ne) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_gt;
									try {
										if (id == null) {
											throw new InvalidValueException(
													"Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ String trim = StringTrimOperation.INSTANCE.evaluate(id);
										final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE
												.evaluate(trim);
										final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
												.evaluate(executor, size, ClassroomTables.INT_0).booleanValue();
										CAUGHT_gt = gt;
									} catch (Exception e) {
										CAUGHT_gt = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
										and = ValueUtil.FALSE_VALUE;
									} else {
										if (CAUGHT_gt instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_gt;
										}
										and = ValueUtil.TRUE_VALUE;
									}
								}
								CAUGHT_and = and;
							} catch (Exception e) {
								CAUGHT_and = ValueUtil.createInvalidValue(e);
							}
							//
							if (CAUGHT_and == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
								forAll = ValueUtil.FALSE_VALUE;
								break; // Stop immediately
							} else if (CAUGHT_and == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
								; // Carry on
							} else if (CAUGHT_and == null) { // Abnormal null body evaluation result
								if (accumulator == ValueUtil.TRUE_VALUE) {
									accumulator = null; // Cache a null failure
								}
							} else if (CAUGHT_and instanceof InvalidValueException) { // Abnormal exception evaluation result
								accumulator = CAUGHT_and; // Cache an exception failure
							} else { // Impossible badly typed result
								accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
							}
						}
						CAUGHT_forAll = forAll;
					} catch (Exception e) {
						CAUGHT_forAll = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_forAll == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_isUnique;
						try {
							final /*@NonInvalid*/ List<Sensor> sensors_0 = this.getSensors();
							final /*@NonInvalid*/ OrderedSetValue BOXED_sensors_0 = idResolver
									.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Sensor, sensors_0);
							/*@Thrown*/ Accumulator accumulator_0 = ValueUtil
									.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Sensor);
							Iterator<Object> ITERATOR_s_0 = BOXED_sensors_0.iterator();
							/*@Thrown*/ boolean isUnique;
							while (true) {
								if (!ITERATOR_s_0.hasNext()) {
									isUnique = true;
									break;
								}
								/*@NonInvalid*/ Sensor s_0 = (Sensor) ITERATOR_s_0.next();
								/**
								 * s.id
								 */
								final /*@NonInvalid*/ String id_1 = s_0.getId();
								//
								if (accumulator_0.includes(id_1) == ValueUtil.TRUE_VALUE) {
									isUnique = false;
									break; // Abort after second find
								} else {
									accumulator_0.add(id_1);
								}
							}
							CAUGHT_isUnique = isUnique;
						} catch (Exception e) {
							CAUGHT_isUnique = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_isUnique == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_forAll instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_forAll;
							}
							if (CAUGHT_isUnique instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_isUnique;
							}
							if (CAUGHT_forAll == null) {
								result = null;
							} else {
								result = ValueUtil.TRUE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__EQUIPMENT:
			return ((InternalEList<?>) getEquipment()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CLASSROOM__SENSORS:
			return ((InternalEList<?>) getSensors()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			return getId();
		case ClassroomPackage.CLASSROOM__NAME:
			return getName();
		case ClassroomPackage.CLASSROOM__CAPACITY:
			return getCapacity();
		case ClassroomPackage.CLASSROOM__FLOOR:
			return getFloor();
		case ClassroomPackage.CLASSROOM__EQUIPMENT:
			return getEquipment();
		case ClassroomPackage.CLASSROOM__SENSORS:
			return getSensors();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			setId((String) newValue);
			return;
		case ClassroomPackage.CLASSROOM__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.CLASSROOM__CAPACITY:
			setCapacity((Integer) newValue);
			return;
		case ClassroomPackage.CLASSROOM__FLOOR:
			setFloor((Integer) newValue);
			return;
		case ClassroomPackage.CLASSROOM__EQUIPMENT:
			getEquipment().clear();
			getEquipment().addAll((Collection<? extends Equipment>) newValue);
			return;
		case ClassroomPackage.CLASSROOM__SENSORS:
			getSensors().clear();
			getSensors().addAll((Collection<? extends Sensor>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			setId(ID_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__CAPACITY:
			setCapacity(CAPACITY_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__FLOOR:
			setFloor(FLOOR_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__EQUIPMENT:
			getEquipment().clear();
			return;
		case ClassroomPackage.CLASSROOM__SENSORS:
			getSensors().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
		case ClassroomPackage.CLASSROOM__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.CLASSROOM__CAPACITY:
			return capacity != CAPACITY_EDEFAULT;
		case ClassroomPackage.CLASSROOM__FLOOR:
			return floor != FLOOR_EDEFAULT;
		case ClassroomPackage.CLASSROOM__EQUIPMENT:
			return equipment != null && !equipment.isEmpty();
		case ClassroomPackage.CLASSROOM__SENSORS:
			return sensors != null && !sensors.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
		case ClassroomPackage.CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP:
			return DC02_PositiveCapacity((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___WF08_REQUIRED_CLASSROOM_NAME__DIAGNOSTICCHAIN_MAP:
			return WF08_RequiredClassroomName((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP:
			return DC03_UniqueEquipmentId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP:
			return DC04_UniqueSensorId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (id: ");
		result.append(id);
		result.append(", name: ");
		result.append(name);
		result.append(", capacity: ");
		result.append(capacity);
		result.append(", floor: ");
		result.append(floor);
		result.append(')');
		return result.toString();
	}

} //ClassroomImpl
