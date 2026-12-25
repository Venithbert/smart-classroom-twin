/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ClassroomTables;
import cmp453.group26.classroom.DayOfWeek;
import cmp453.group26.classroom.ScheduleSlot;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.classifier.ClassifierOclContainerOperation;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Schedule Slot</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.impl.ScheduleSlotImpl#getDay <em>Day</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ScheduleSlotImpl#getStartMinute <em>Start Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ScheduleSlotImpl#getEndMinute <em>End Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.ScheduleSlotImpl#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScheduleSlotImpl extends MinimalEObjectImpl.Container implements ScheduleSlot {
	/**
	 * The default value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected static final DayOfWeek DAY_EDEFAULT = DayOfWeek.MONDAY;

	/**
	 * The cached value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected DayOfWeek day = DAY_EDEFAULT;

	/**
	 * The default value of the '{@link #getStartMinute() <em>Start Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStartMinute()
	 * @generated
	 * @ordered
	 */
	protected static final int START_MINUTE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getStartMinute() <em>Start Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStartMinute()
	 * @generated
	 * @ordered
	 */
	protected int startMinute = START_MINUTE_EDEFAULT;

	/**
	 * The default value of the '{@link #getEndMinute() <em>End Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndMinute()
	 * @generated
	 * @ordered
	 */
	protected static final int END_MINUTE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getEndMinute() <em>End Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndMinute()
	 * @generated
	 * @ordered
	 */
	protected int endMinute = END_MINUTE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getClassroom() <em>Classroom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClassroom()
	 * @generated
	 * @ordered
	 */
	protected Classroom classroom;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ScheduleSlotImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.SCHEDULE_SLOT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DayOfWeek getDay() {
		return day;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDay(DayOfWeek newDay) {
		DayOfWeek oldDay = day;
		day = newDay == null ? DAY_EDEFAULT : newDay;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SCHEDULE_SLOT__DAY, oldDay, day));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getStartMinute() {
		return startMinute;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStartMinute(int newStartMinute) {
		int oldStartMinute = startMinute;
		startMinute = newStartMinute;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SCHEDULE_SLOT__START_MINUTE,
					oldStartMinute, startMinute));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getEndMinute() {
		return endMinute;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEndMinute(int newEndMinute) {
		int oldEndMinute = endMinute;
		endMinute = newEndMinute;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SCHEDULE_SLOT__END_MINUTE,
					oldEndMinute, endMinute));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Classroom getClassroom() {
		if (classroom != null && classroom.eIsProxy()) {
			InternalEObject oldClassroom = (InternalEObject) classroom;
			classroom = (Classroom) eResolveProxy(oldClassroom);
			if (classroom != oldClassroom) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ClassroomPackage.SCHEDULE_SLOT__CLASSROOM,
							oldClassroom, classroom));
			}
		}
		return classroom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Classroom basicGetClassroom() {
		return classroom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setClassroom(Classroom newClassroom) {
		Classroom oldClassroom = classroom;
		classroom = newClassroom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SCHEDULE_SLOT__CLASSROOM,
					oldClassroom, classroom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC08_StartBeforeEnd(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "ScheduleSlot::DC08_StartBeforeEnd";
		try {
			/**
			 *
			 * inv DC08_StartBeforeEnd:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.startMinute >= 0 and self.endMinute <= 1440 and self.startMinute < self.endMinute
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SCHEDULE_SLOT___DC08_START_BEFORE_END__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ int endMinute_0 = this.getEndMinute();
					final /*@NonInvalid*/ int startMinute_0 = this.getStartMinute();
					final /*@NonInvalid*/ IntegerValue BOXED_endMinute_0 = ValueUtil.integerValueOf(endMinute_0);
					final /*@NonInvalid*/ IntegerValue BOXED_startMinute_0 = ValueUtil.integerValueOf(startMinute_0);
					final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
							.evaluate(executor, BOXED_startMinute_0, ClassroomTables.INT_0).booleanValue();
					final /*@NonInvalid*/ Boolean and;
					if (!ge) {
						and = ValueUtil.FALSE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
								.evaluate(executor, BOXED_endMinute_0, ClassroomTables.INT_1440).booleanValue();
						if (!le_0) {
							and = ValueUtil.FALSE_VALUE;
						} else {
							and = ValueUtil.TRUE_VALUE;
						}
					}
					final /*@Thrown*/ Boolean result;
					if (and == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean lt = OclComparableLessThanOperation.INSTANCE
								.evaluate(executor, BOXED_startMinute_0, BOXED_endMinute_0).booleanValue();
						if (!lt) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (and == null) {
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
	public boolean WF10_ScheduleSlotBelongsToCourse(final DiagnosticChain diagnostics,
			final Map<Object, Object> context) {
		final String constraintName = "ScheduleSlot::WF10_ScheduleSlotBelongsToCourse";
		try {
			/**
			 *
			 * inv WF10_ScheduleSlotBelongsToCourse:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.oclContainer() <> null and
			 *         self.oclContainer()
			 *         .oclIsKindOf(Course)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SCHEDULE_SLOT___WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ Object oclContainer = ClassifierOclContainerOperation.INSTANCE
							.evaluate(executor, this);
					final /*@NonInvalid*/ boolean ne = oclContainer != null;
					final /*@Thrown*/ Boolean result;
					if (!ne) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_oclIsKindOf;
						try {
							final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_classroom_c_c_Course = idResolver
									.getClass(ClassroomTables.CLSSid_Course, null);
							final /*@Thrown*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE
									.evaluate(executor, oclContainer, TYP_classroom_c_c_Course).booleanValue();
							CAUGHT_oclIsKindOf = oclIsKindOf;
						} catch (Exception e) {
							CAUGHT_oclIsKindOf = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_oclIsKindOf == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_oclIsKindOf instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_oclIsKindOf;
							}
							result = ValueUtil.TRUE_VALUE;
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.SCHEDULE_SLOT__DAY:
			return getDay();
		case ClassroomPackage.SCHEDULE_SLOT__START_MINUTE:
			return getStartMinute();
		case ClassroomPackage.SCHEDULE_SLOT__END_MINUTE:
			return getEndMinute();
		case ClassroomPackage.SCHEDULE_SLOT__CLASSROOM:
			if (resolve)
				return getClassroom();
			return basicGetClassroom();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ClassroomPackage.SCHEDULE_SLOT__DAY:
			setDay((DayOfWeek) newValue);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__START_MINUTE:
			setStartMinute((Integer) newValue);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__END_MINUTE:
			setEndMinute((Integer) newValue);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__CLASSROOM:
			setClassroom((Classroom) newValue);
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
		case ClassroomPackage.SCHEDULE_SLOT__DAY:
			setDay(DAY_EDEFAULT);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__START_MINUTE:
			setStartMinute(START_MINUTE_EDEFAULT);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__END_MINUTE:
			setEndMinute(END_MINUTE_EDEFAULT);
			return;
		case ClassroomPackage.SCHEDULE_SLOT__CLASSROOM:
			setClassroom((Classroom) null);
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
		case ClassroomPackage.SCHEDULE_SLOT__DAY:
			return day != DAY_EDEFAULT;
		case ClassroomPackage.SCHEDULE_SLOT__START_MINUTE:
			return startMinute != START_MINUTE_EDEFAULT;
		case ClassroomPackage.SCHEDULE_SLOT__END_MINUTE:
			return endMinute != END_MINUTE_EDEFAULT;
		case ClassroomPackage.SCHEDULE_SLOT__CLASSROOM:
			return classroom != null;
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
		case ClassroomPackage.SCHEDULE_SLOT___DC08_START_BEFORE_END__DIAGNOSTICCHAIN_MAP:
			return DC08_StartBeforeEnd((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.SCHEDULE_SLOT___WF10_SCHEDULE_SLOT_BELONGS_TO_COURSE__DIAGNOSTICCHAIN_MAP:
			return WF10_ScheduleSlotBelongsToCourse((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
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
		result.append(" (day: ");
		result.append(day);
		result.append(", startMinute: ");
		result.append(startMinute);
		result.append(", endMinute: ");
		result.append(endMinute);
		result.append(')');
		return result.toString();
	}

} //ScheduleSlotImpl
