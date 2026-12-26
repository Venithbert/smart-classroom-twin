/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ClassroomTables;
import cmp453.group26.classroom.Simulation;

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

import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Simulation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.impl.SimulationImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.SimulationImpl#getStartMinute <em>Start Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.SimulationImpl#getDurationMinutes <em>Duration Minutes</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.SimulationImpl#getStepMinutes <em>Step Minutes</em>}</li>
 *   <li>{@link cmp453.group26.classroom.impl.SimulationImpl#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SimulationImpl extends MinimalEObjectImpl.Container implements Simulation {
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
	 * The default value of the '{@link #getDurationMinutes() <em>Duration Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDurationMinutes()
	 * @generated
	 * @ordered
	 */
	protected static final int DURATION_MINUTES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDurationMinutes() <em>Duration Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDurationMinutes()
	 * @generated
	 * @ordered
	 */
	protected int durationMinutes = DURATION_MINUTES_EDEFAULT;

	/**
	 * The default value of the '{@link #getStepMinutes() <em>Step Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStepMinutes()
	 * @generated
	 * @ordered
	 */
	protected static final int STEP_MINUTES_EDEFAULT = 5;

	/**
	 * The cached value of the '{@link #getStepMinutes() <em>Step Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStepMinutes()
	 * @generated
	 * @ordered
	 */
	protected int stepMinutes = STEP_MINUTES_EDEFAULT;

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
	protected SimulationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.SIMULATION;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SIMULATION__NAME, oldName, name));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SIMULATION__START_MINUTE,
					oldStartMinute, startMinute));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDurationMinutes() {
		return durationMinutes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDurationMinutes(int newDurationMinutes) {
		int oldDurationMinutes = durationMinutes;
		durationMinutes = newDurationMinutes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SIMULATION__DURATION_MINUTES,
					oldDurationMinutes, durationMinutes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getStepMinutes() {
		return stepMinutes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStepMinutes(int newStepMinutes) {
		int oldStepMinutes = stepMinutes;
		stepMinutes = newStepMinutes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SIMULATION__STEP_MINUTES,
					oldStepMinutes, stepMinutes));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ClassroomPackage.SIMULATION__CLASSROOM,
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SIMULATION__CLASSROOM, oldClassroom,
					classroom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC15_PositiveSimulationParams(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Simulation::DC15_PositiveSimulationParams";
		try {
			/**
			 *
			 * inv DC15_PositiveSimulationParams:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.durationMinutes > 0 and self.stepMinutes > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SIMULATION___DC15_POSITIVE_SIMULATION_PARAMS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int durationMinutes = this.getDurationMinutes();
				final /*@NonInvalid*/ IntegerValue BOXED_durationMinutes = ValueUtil.integerValueOf(durationMinutes);
				final /*@NonInvalid*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_durationMinutes, ClassroomTables.INT_0).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!gt) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ int stepMinutes = this.getStepMinutes();
					final /*@NonInvalid*/ IntegerValue BOXED_stepMinutes = ValueUtil.integerValueOf(stepMinutes);
					final /*@NonInvalid*/ boolean gt_0 = OclComparableGreaterThanOperation.INSTANCE
							.evaluate(executor, BOXED_stepMinutes, ClassroomTables.INT_0).booleanValue();
					if (!gt_0) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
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
	public boolean WF06_ValidSimulationBounds(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Simulation::WF06_ValidSimulationBounds";
		try {
			/**
			 *
			 * inv WF06_ValidSimulationBounds:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.startMinute >= 0 and self.startMinute < 1440 and self.stepMinutes <= self.durationMinutes
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SIMULATION___WF06_VALID_SIMULATION_BOUNDS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ int startMinute_0 = this.getStartMinute();
					final /*@NonInvalid*/ IntegerValue BOXED_startMinute_0 = ValueUtil.integerValueOf(startMinute_0);
					final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
							.evaluate(executor, BOXED_startMinute_0, ClassroomTables.INT_0).booleanValue();
					final /*@NonInvalid*/ Boolean and;
					if (!ge) {
						and = ValueUtil.FALSE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean lt = OclComparableLessThanOperation.INSTANCE
								.evaluate(executor, BOXED_startMinute_0, ClassroomTables.INT_1440).booleanValue();
						if (!lt) {
							and = ValueUtil.FALSE_VALUE;
						} else {
							and = ValueUtil.TRUE_VALUE;
						}
					}
					final /*@Thrown*/ Boolean result;
					if (and == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						final /*@NonInvalid*/ int stepMinutes = this.getStepMinutes();
						final /*@NonInvalid*/ IntegerValue BOXED_stepMinutes = ValueUtil.integerValueOf(stepMinutes);
						final /*@NonInvalid*/ int durationMinutes = this.getDurationMinutes();
						final /*@NonInvalid*/ IntegerValue BOXED_durationMinutes = ValueUtil
								.integerValueOf(durationMinutes);
						final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
								.evaluate(executor, BOXED_stepMinutes, BOXED_durationMinutes).booleanValue();
						if (!le_0) {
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.SIMULATION__NAME:
			return getName();
		case ClassroomPackage.SIMULATION__START_MINUTE:
			return getStartMinute();
		case ClassroomPackage.SIMULATION__DURATION_MINUTES:
			return getDurationMinutes();
		case ClassroomPackage.SIMULATION__STEP_MINUTES:
			return getStepMinutes();
		case ClassroomPackage.SIMULATION__CLASSROOM:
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
		case ClassroomPackage.SIMULATION__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.SIMULATION__START_MINUTE:
			setStartMinute((Integer) newValue);
			return;
		case ClassroomPackage.SIMULATION__DURATION_MINUTES:
			setDurationMinutes((Integer) newValue);
			return;
		case ClassroomPackage.SIMULATION__STEP_MINUTES:
			setStepMinutes((Integer) newValue);
			return;
		case ClassroomPackage.SIMULATION__CLASSROOM:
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
		case ClassroomPackage.SIMULATION__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.SIMULATION__START_MINUTE:
			setStartMinute(START_MINUTE_EDEFAULT);
			return;
		case ClassroomPackage.SIMULATION__DURATION_MINUTES:
			setDurationMinutes(DURATION_MINUTES_EDEFAULT);
			return;
		case ClassroomPackage.SIMULATION__STEP_MINUTES:
			setStepMinutes(STEP_MINUTES_EDEFAULT);
			return;
		case ClassroomPackage.SIMULATION__CLASSROOM:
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
		case ClassroomPackage.SIMULATION__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.SIMULATION__START_MINUTE:
			return startMinute != START_MINUTE_EDEFAULT;
		case ClassroomPackage.SIMULATION__DURATION_MINUTES:
			return durationMinutes != DURATION_MINUTES_EDEFAULT;
		case ClassroomPackage.SIMULATION__STEP_MINUTES:
			return stepMinutes != STEP_MINUTES_EDEFAULT;
		case ClassroomPackage.SIMULATION__CLASSROOM:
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
		case ClassroomPackage.SIMULATION___DC15_POSITIVE_SIMULATION_PARAMS__DIAGNOSTICCHAIN_MAP:
			return DC15_PositiveSimulationParams((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.SIMULATION___WF06_VALID_SIMULATION_BOUNDS__DIAGNOSTICCHAIN_MAP:
			return WF06_ValidSimulationBounds((DiagnosticChain) arguments.get(0),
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
		result.append(" (name: ");
		result.append(name);
		result.append(", startMinute: ");
		result.append(startMinute);
		result.append(", durationMinutes: ");
		result.append(durationMinutes);
		result.append(", stepMinutes: ");
		result.append(stepMinutes);
		result.append(')');
		return result.toString();
	}

} //SimulationImpl
