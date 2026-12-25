/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.AutomationRule;
import cmp453.group26.classroom.CampusTwin;
import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ClassroomTables;
import cmp453.group26.classroom.Course;
import cmp453.group26.classroom.DayOfWeek;
import cmp453.group26.classroom.ScheduleSlot;
import cmp453.group26.classroom.Simulation;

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

import org.eclipse.ocl.pivot.StandardLibrary;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.internal.library.executor.ExecutorMultipleIterationManager;

import org.eclipse.ocl.pivot.library.AbstractSimpleOperation;

import org.eclipse.ocl.pivot.library.LibraryIteration.LibraryIterationExtension;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;
import org.eclipse.ocl.pivot.library.string.StringTrimOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Campus Twin</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.impl.CampusTwinImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.CampusTwinImpl#getClassrooms <em>Classrooms</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.CampusTwinImpl#getSimulations <em>Simulations</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.CampusTwinImpl#getCourses <em>Courses</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.CampusTwinImpl#getRules <em>Rules</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CampusTwinImpl extends MinimalEObjectImpl.Container implements CampusTwin {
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
	 * The cached value of the '{@link #getClassrooms() <em>Classrooms</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClassrooms()
	 * @generated
	 * @ordered
	 */
	protected EList<Classroom> classrooms;

	/**
	 * The cached value of the '{@link #getSimulations() <em>Simulations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSimulations()
	 * @generated
	 * @ordered
	 */
	protected EList<Simulation> simulations;

	/**
	 * The cached value of the '{@link #getCourses() <em>Courses</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCourses()
	 * @generated
	 * @ordered
	 */
	protected EList<Course> courses;

	/**
	 * The cached value of the '{@link #getRules() <em>Rules</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRules()
	 * @generated
	 * @ordered
	 */
	protected EList<AutomationRule> rules;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CampusTwinImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.CAMPUS_TWIN;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CAMPUS_TWIN__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Classroom> getClassrooms() {
		if (classrooms == null) {
			classrooms = new EObjectContainmentEList<Classroom>(Classroom.class, this,
					ClassroomPackage.CAMPUS_TWIN__CLASSROOMS);
		}
		return classrooms;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Simulation> getSimulations() {
		if (simulations == null) {
			simulations = new EObjectContainmentEList<Simulation>(Simulation.class, this,
					ClassroomPackage.CAMPUS_TWIN__SIMULATIONS);
		}
		return simulations;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Course> getCourses() {
		if (courses == null) {
			courses = new EObjectContainmentEList<Course>(Course.class, this, ClassroomPackage.CAMPUS_TWIN__COURSES);
		}
		return courses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<AutomationRule> getRules() {
		if (rules == null) {
			rules = new EObjectContainmentEList<AutomationRule>(AutomationRule.class, this,
					ClassroomPackage.CAMPUS_TWIN__RULES);
		}
		return rules;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC01_UniqueClassroomId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "CampusTwin::DC01_UniqueClassroomId";
		try {
			/**
			 *
			 * inv DC01_UniqueClassroomId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.classrooms->forAll(c | c.id <> null and
			 *           c.id.trim()
			 *           .size() > 0) and
			 *         self.classrooms->isUnique(c | c.id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CAMPUS_TWIN___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP);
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
						final /*@NonInvalid*/ List<Classroom> classrooms = this.getClassrooms();
						final /*@NonInvalid*/ OrderedSetValue BOXED_classrooms = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Classroom, classrooms);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_c = BOXED_classrooms.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_c.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ Classroom c = (Classroom) ITERATOR_c.next();
							/**
							 * c.id <> null and c.id.trim().size() > 0
							 */
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ String id = c.getId();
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
							final /*@NonInvalid*/ List<Classroom> classrooms_0 = this.getClassrooms();
							final /*@NonInvalid*/ OrderedSetValue BOXED_classrooms_0 = idResolver
									.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Classroom, classrooms_0);
							/*@Thrown*/ Accumulator accumulator_0 = ValueUtil
									.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Classroom);
							Iterator<Object> ITERATOR_c_0 = BOXED_classrooms_0.iterator();
							/*@Thrown*/ boolean isUnique;
							while (true) {
								if (!ITERATOR_c_0.hasNext()) {
									isUnique = true;
									break;
								}
								/*@NonInvalid*/ Classroom c_0 = (Classroom) ITERATOR_c_0.next();
								/**
								 * c.id
								 */
								final /*@NonInvalid*/ String id_1 = c_0.getId();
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
	public boolean WF01_UniqueRuleName(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "CampusTwin::WF01_UniqueRuleName";
		try {
			/**
			 *
			 * inv WF01_UniqueRuleName:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.rules->forAll(r | r.name <> null and
			 *           r.name.trim()
			 *           .size() > 0) and
			 *         self.rules->isUnique(r | r.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CAMPUS_TWIN___WF01_UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP);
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
						final /*@NonInvalid*/ List<AutomationRule> rules = this.getRules();
						final /*@NonInvalid*/ OrderedSetValue BOXED_rules = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_AutomationRule, rules);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_r = BOXED_rules.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_r.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ AutomationRule r = (AutomationRule) ITERATOR_r.next();
							/**
							 * r.name <> null and r.name.trim().size() > 0
							 */
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ String name = r.getName();
								final /*@NonInvalid*/ boolean ne = name != null;
								final /*@Thrown*/ Boolean and;
								if (!ne) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_gt;
									try {
										if (name == null) {
											throw new InvalidValueException(
													"Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ String trim = StringTrimOperation.INSTANCE.evaluate(name);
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
							final /*@NonInvalid*/ List<AutomationRule> rules_0 = this.getRules();
							final /*@NonInvalid*/ OrderedSetValue BOXED_rules_0 = idResolver
									.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_AutomationRule, rules_0);
							/*@Thrown*/ Accumulator accumulator_0 = ValueUtil
									.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_AutomationRule);
							Iterator<Object> ITERATOR_r_0 = BOXED_rules_0.iterator();
							/*@Thrown*/ boolean isUnique;
							while (true) {
								if (!ITERATOR_r_0.hasNext()) {
									isUnique = true;
									break;
								}
								/*@NonInvalid*/ AutomationRule r_0 = (AutomationRule) ITERATOR_r_0.next();
								/**
								 * r.name
								 */
								final /*@NonInvalid*/ String name_1 = r_0.getName();
								//
								if (accumulator_0.includes(name_1) == ValueUtil.TRUE_VALUE) {
									isUnique = false;
									break; // Abort after second find
								} else {
									accumulator_0.add(name_1);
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
	public boolean WF02_UniqueCourseCode(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "CampusTwin::WF02_UniqueCourseCode";
		try {
			/**
			 *
			 * inv WF02_UniqueCourseCode:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.courses->forAll(c | c.code <> null and
			 *           c.code.trim()
			 *           .size() > 0) and
			 *         self.courses->isUnique(c | c.code)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CAMPUS_TWIN___WF02_UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP);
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
						final /*@NonInvalid*/ List<Course> courses = this.getCourses();
						final /*@NonInvalid*/ OrderedSetValue BOXED_courses = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Course, courses);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_c = BOXED_courses.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_c.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ Course c = (Course) ITERATOR_c.next();
							/**
							 * c.code <> null and c.code.trim().size() > 0
							 */
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ String code = c.getCode();
								final /*@NonInvalid*/ boolean ne = code != null;
								final /*@Thrown*/ Boolean and;
								if (!ne) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_gt;
									try {
										if (code == null) {
											throw new InvalidValueException(
													"Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ String trim = StringTrimOperation.INSTANCE.evaluate(code);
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
							final /*@NonInvalid*/ List<Course> courses_0 = this.getCourses();
							final /*@NonInvalid*/ OrderedSetValue BOXED_courses_0 = idResolver
									.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Course, courses_0);
							/*@Thrown*/ Accumulator accumulator_0 = ValueUtil
									.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Course);
							Iterator<Object> ITERATOR_c_0 = BOXED_courses_0.iterator();
							/*@Thrown*/ boolean isUnique;
							while (true) {
								if (!ITERATOR_c_0.hasNext()) {
									isUnique = true;
									break;
								}
								/*@NonInvalid*/ Course c_0 = (Course) ITERATOR_c_0.next();
								/**
								 * c.code
								 */
								final /*@NonInvalid*/ String code_1 = c_0.getCode();
								//
								if (accumulator_0.includes(code_1) == ValueUtil.TRUE_VALUE) {
									isUnique = false;
									break; // Abort after second find
								} else {
									accumulator_0.add(code_1);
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
	public boolean DC09_NoScheduleConflict(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "CampusTwin::DC09_NoScheduleConflict";
		try {
			/**
			 *
			 * inv DC09_NoScheduleConflict:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.courses->forAll(c1, c2 | c1 <> c2 implies
			 *           c1.slots->forAll(s1 |
			 *             c2.slots->forAll(s2 | s1.classroom <> null and s1.classroom = s2.classroom and s1.day = s2.day implies s1.endMinute <= s2.startMinute or s2.endMinute <= s1.startMinute)))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ StandardLibrary standardLibrary = idResolver.getStandardLibrary();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CAMPUS_TWIN___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Course> courses = this.getCourses();
					final /*@NonInvalid*/ OrderedSetValue BOXED_courses = idResolver
							.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Course, courses);
					final org.eclipse.ocl.pivot.Class TYPE_result_0 = executor.getStaticTypeOfValue(null,
							BOXED_courses);
					final LibraryIterationExtension IMPL_result_0 = (LibraryIterationExtension) TYPE_result_0
							.lookupImplementation(standardLibrary, OCLstdlibTables.Operations._Collection__1_forAll);
					final /*@NonNull*/ Object ACC_result_0 = IMPL_result_0.createAccumulatorValue(executor,
							TypeId.BOOLEAN, TypeId.BOOLEAN);
					/**
					 * Implementation of the iterator body.
					 */
					final AbstractSimpleOperation BODY_result_0 = new AbstractSimpleOperation() {
						/**
						 * c1 <> c2 implies
						 * c1.slots->forAll(s1 |
						 *   c2.slots->forAll(s2 | s1.classroom <> null and s1.classroom = s2.classroom and s1.day = s2.day implies s1.endMinute <= s2.startMinute or s2.endMinute <= s1.startMinute))
						 */
						@Override
						public /*@Nullable*/ Object evaluate(final Executor executor, final TypeId typeId,
								final /*@Nullable*/ Object /*@NonNull*/ [] sourceAndArgumentValues) {
							final /*@NonInvalid*/ OrderedSetValue BOXED_courses = (OrderedSetValue) sourceAndArgumentValues[0];
							final /*@NonInvalid*/ Object c1 = sourceAndArgumentValues[1];
							final /*@NonInvalid*/ Object c2 = sourceAndArgumentValues[2];
							/*@Caught*/ Object CAUGHT_implies_0;
							try {
								final /*@NonInvalid*/ Course CAST_null = (Course) c1;
								final /*@NonInvalid*/ Course CAST_null_0 = (Course) c2;
								final /*@NonInvalid*/ boolean ne = (CAST_null != null) ? !CAST_null.equals(CAST_null_0)
										: (CAST_null_0 != null);
								final /*@Thrown*/ Boolean implies_0;
								if (!ne) {
									implies_0 = ValueUtil.TRUE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_forAll;
									try {
										if (CAST_null == null) {
											throw new InvalidValueException(
													"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group26/classroom\'::Course::slots\'");
										}
										final /*@Thrown*/ List<ScheduleSlot> slots = CAST_null.getSlots();
										final /*@Thrown*/ OrderedSetValue BOXED_slots = idResolver
												.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_ScheduleSlot, slots);
										/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
										Iterator<Object> ITERATOR_s1 = BOXED_slots.iterator();
										/*@Thrown*/ Boolean forAll;
										while (true) {
											if (!ITERATOR_s1.hasNext()) {
												if (accumulator == null) {
													forAll = null;
												} else if (accumulator == ValueUtil.TRUE_VALUE) {
													forAll = ValueUtil.TRUE_VALUE;
												} else {
													throw (InvalidValueException) accumulator;
												}
												break;
											}
											/*@NonInvalid*/ ScheduleSlot s1 = (ScheduleSlot) ITERATOR_s1.next();
											/**
											 *
											 * c2.slots->forAll(s2 | s1.classroom <> null and s1.classroom = s2.classroom and s1.day = s2.day implies s1.endMinute <= s2.startMinute or s2.endMinute <= s1.startMinute)
											 */
											/*@Caught*/ Object CAUGHT_forAll_0;
											try {
												if (CAST_null_0 == null) {
													throw new InvalidValueException(
															"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group26/classroom\'::Course::slots\'");
												}
												final /*@Thrown*/ List<ScheduleSlot> slots_0 = CAST_null_0.getSlots();
												final /*@Thrown*/ OrderedSetValue BOXED_slots_0 = idResolver
														.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_ScheduleSlot,
																slots_0);
												/*@Thrown*/ Object accumulator_0 = ValueUtil.TRUE_VALUE;
												Iterator<Object> ITERATOR_s2 = BOXED_slots_0.iterator();
												/*@Thrown*/ Boolean forAll_0;
												while (true) {
													if (!ITERATOR_s2.hasNext()) {
														if (accumulator_0 == null) {
															forAll_0 = null;
														} else if (accumulator_0 == ValueUtil.TRUE_VALUE) {
															forAll_0 = ValueUtil.TRUE_VALUE;
														} else {
															throw (InvalidValueException) accumulator_0;
														}
														break;
													}
													/*@NonInvalid*/ ScheduleSlot s2 = (ScheduleSlot) ITERATOR_s2.next();
													/**
													 * s1.classroom <> null and s1.classroom = s2.classroom and s1.day = s2.day implies s1.endMinute <= s2.startMinute or s2.endMinute <= s1.startMinute
													 */
													/*@Caught*/ Object CAUGHT_implies;
													try {
														/*@Caught*/ Object CAUGHT_and_0;
														try {
															final /*@NonInvalid*/ Boolean and;
															final /*@NonInvalid*/ Classroom classroom = s1
																	.getClassroom();
															final /*@NonInvalid*/ Classroom classroom_0 = s2
																	.getClassroom();
															final /*@NonInvalid*/ boolean eq = classroom
																	.equals(classroom_0);
															and = eq;
															final /*@Thrown*/ Boolean and_0;
															if (and == ValueUtil.FALSE_VALUE) {
																and_0 = ValueUtil.FALSE_VALUE;
															} else {
																final /*@NonInvalid*/ DayOfWeek day = s1.getDay();
																final /*@NonInvalid*/ DayOfWeek day_0 = s2.getDay();
																final /*@NonInvalid*/ boolean eq_0 = (day != null)
																		? day.equals(day_0)
																		: (day_0 == null);
																if (!eq_0) {
																	and_0 = ValueUtil.FALSE_VALUE;
																} else {
																	if (and == null) {
																		and_0 = null;
																	} else {
																		and_0 = ValueUtil.TRUE_VALUE;
																	}
																}
															}
															CAUGHT_and_0 = and_0;
														} catch (Exception e) {
															CAUGHT_and_0 = ValueUtil.createInvalidValue(e);
														}
														final /*@Thrown*/ Boolean implies;
														if (CAUGHT_and_0 == ValueUtil.FALSE_VALUE) {
															implies = ValueUtil.TRUE_VALUE;
														} else {
															final /*@NonInvalid*/ int endMinute = s1.getEndMinute();
															final /*@NonInvalid*/ IntegerValue BOXED_endMinute = ValueUtil
																	.integerValueOf(endMinute);
															final /*@NonInvalid*/ int startMinute = s2.getStartMinute();
															final /*@NonInvalid*/ IntegerValue BOXED_startMinute = ValueUtil
																	.integerValueOf(startMinute);
															final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
																	.evaluate(executor, BOXED_endMinute,
																			BOXED_startMinute)
																	.booleanValue();
															final /*@NonInvalid*/ Boolean or;
															if (le_0) {
																or = ValueUtil.TRUE_VALUE;
															} else {
																final /*@NonInvalid*/ int endMinute_0 = s2
																		.getEndMinute();
																final /*@NonInvalid*/ IntegerValue BOXED_endMinute_0 = ValueUtil
																		.integerValueOf(endMinute_0);
																final /*@NonInvalid*/ int startMinute_0 = s1
																		.getStartMinute();
																final /*@NonInvalid*/ IntegerValue BOXED_startMinute_0 = ValueUtil
																		.integerValueOf(startMinute_0);
																final /*@NonInvalid*/ boolean le_1 = OclComparableLessThanEqualOperation.INSTANCE
																		.evaluate(executor, BOXED_endMinute_0,
																				BOXED_startMinute_0)
																		.booleanValue();
																if (le_1) {
																	or = ValueUtil.TRUE_VALUE;
																} else {
																	or = ValueUtil.FALSE_VALUE;
																}
															}
															if (or == ValueUtil.TRUE_VALUE) {
																implies = ValueUtil.TRUE_VALUE;
															} else {
																if (CAUGHT_and_0 instanceof InvalidValueException) {
																	throw (InvalidValueException) CAUGHT_and_0;
																}
																if ((CAUGHT_and_0 == null) || (or == null)) {
																	implies = null;
																} else {
																	implies = ValueUtil.FALSE_VALUE;
																}
															}
														}
														CAUGHT_implies = implies;
													} catch (Exception e) {
														CAUGHT_implies = ValueUtil.createInvalidValue(e);
													}
													//
													if (CAUGHT_implies == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
														forAll_0 = ValueUtil.FALSE_VALUE;
														break; // Stop immediately
													} else if (CAUGHT_implies == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
														; // Carry on
													} else if (CAUGHT_implies == null) { // Abnormal null body evaluation result
														if (accumulator_0 == ValueUtil.TRUE_VALUE) {
															accumulator_0 = null; // Cache a null failure
														}
													} else if (CAUGHT_implies instanceof InvalidValueException) { // Abnormal exception evaluation result
														accumulator_0 = CAUGHT_implies; // Cache an exception failure
													} else { // Impossible badly typed result
														accumulator_0 = new InvalidValueException(
																PivotMessages.NonBooleanBody, "forAll");
													}
												}
												CAUGHT_forAll_0 = forAll_0;
											} catch (Exception e) {
												CAUGHT_forAll_0 = ValueUtil.createInvalidValue(e);
											}
											//
											if (CAUGHT_forAll_0 == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
												forAll = ValueUtil.FALSE_VALUE;
												break; // Stop immediately
											} else if (CAUGHT_forAll_0 == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
												; // Carry on
											} else if (CAUGHT_forAll_0 == null) { // Abnormal null body evaluation result
												if (accumulator == ValueUtil.TRUE_VALUE) {
													accumulator = null; // Cache a null failure
												}
											} else if (CAUGHT_forAll_0 instanceof InvalidValueException) { // Abnormal exception evaluation result
												accumulator = CAUGHT_forAll_0; // Cache an exception failure
											} else { // Impossible badly typed result
												accumulator = new InvalidValueException(PivotMessages.NonBooleanBody,
														"forAll");
											}
										}
										CAUGHT_forAll = forAll;
									} catch (Exception e) {
										CAUGHT_forAll = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_forAll == ValueUtil.TRUE_VALUE) {
										implies_0 = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_forAll instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_forAll;
										}
										if (CAUGHT_forAll == null) {
											implies_0 = null;
										} else {
											implies_0 = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_implies_0 = implies_0;
							} catch (Exception e) {
								CAUGHT_implies_0 = ValueUtil.createInvalidValue(e);
							}
							return CAUGHT_implies_0;
						}
					};
					final ExecutorMultipleIterationManager MGR_result_0 = new ExecutorMultipleIterationManager(executor,
							2, false, TypeId.BOOLEAN, BODY_result_0, BOXED_courses, ACC_result_0);
					final /*@Thrown*/ Boolean result = (Boolean) IMPL_result_0.evaluateIteration(MGR_result_0);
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
		case ClassroomPackage.CAMPUS_TWIN__CLASSROOMS:
			return ((InternalEList<?>) getClassrooms()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CAMPUS_TWIN__SIMULATIONS:
			return ((InternalEList<?>) getSimulations()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CAMPUS_TWIN__COURSES:
			return ((InternalEList<?>) getCourses()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CAMPUS_TWIN__RULES:
			return ((InternalEList<?>) getRules()).basicRemove(otherEnd, msgs);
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
		case ClassroomPackage.CAMPUS_TWIN__NAME:
			return getName();
		case ClassroomPackage.CAMPUS_TWIN__CLASSROOMS:
			return getClassrooms();
		case ClassroomPackage.CAMPUS_TWIN__SIMULATIONS:
			return getSimulations();
		case ClassroomPackage.CAMPUS_TWIN__COURSES:
			return getCourses();
		case ClassroomPackage.CAMPUS_TWIN__RULES:
			return getRules();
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
		case ClassroomPackage.CAMPUS_TWIN__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.CAMPUS_TWIN__CLASSROOMS:
			getClassrooms().clear();
			getClassrooms().addAll((Collection<? extends Classroom>) newValue);
			return;
		case ClassroomPackage.CAMPUS_TWIN__SIMULATIONS:
			getSimulations().clear();
			getSimulations().addAll((Collection<? extends Simulation>) newValue);
			return;
		case ClassroomPackage.CAMPUS_TWIN__COURSES:
			getCourses().clear();
			getCourses().addAll((Collection<? extends Course>) newValue);
			return;
		case ClassroomPackage.CAMPUS_TWIN__RULES:
			getRules().clear();
			getRules().addAll((Collection<? extends AutomationRule>) newValue);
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
		case ClassroomPackage.CAMPUS_TWIN__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.CAMPUS_TWIN__CLASSROOMS:
			getClassrooms().clear();
			return;
		case ClassroomPackage.CAMPUS_TWIN__SIMULATIONS:
			getSimulations().clear();
			return;
		case ClassroomPackage.CAMPUS_TWIN__COURSES:
			getCourses().clear();
			return;
		case ClassroomPackage.CAMPUS_TWIN__RULES:
			getRules().clear();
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
		case ClassroomPackage.CAMPUS_TWIN__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.CAMPUS_TWIN__CLASSROOMS:
			return classrooms != null && !classrooms.isEmpty();
		case ClassroomPackage.CAMPUS_TWIN__SIMULATIONS:
			return simulations != null && !simulations.isEmpty();
		case ClassroomPackage.CAMPUS_TWIN__COURSES:
			return courses != null && !courses.isEmpty();
		case ClassroomPackage.CAMPUS_TWIN__RULES:
			return rules != null && !rules.isEmpty();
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
		case ClassroomPackage.CAMPUS_TWIN___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP:
			return DC01_UniqueClassroomId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CAMPUS_TWIN___WF01_UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP:
			return WF01_UniqueRuleName((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CAMPUS_TWIN___WF02_UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP:
			return WF02_UniqueCourseCode((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CAMPUS_TWIN___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP:
			return DC09_NoScheduleConflict((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //CampusTwinImpl
