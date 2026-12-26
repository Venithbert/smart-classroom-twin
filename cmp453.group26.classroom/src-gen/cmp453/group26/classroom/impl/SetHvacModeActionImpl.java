/**
 */
package cmp453.group26.classroom.impl;

import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.ClassroomTables;
import cmp453.group26.classroom.Equipment;
import cmp453.group26.classroom.HvacMode;
import cmp453.group26.classroom.SetHvacModeAction;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Set Hvac Mode Action</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.impl.SetHvacModeActionImpl#getTargetMode <em>Target Mode</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SetHvacModeActionImpl extends DeviceActionImpl implements SetHvacModeAction {
	/**
	 * The default value of the '{@link #getTargetMode() <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMode()
	 * @generated
	 * @ordered
	 */
	protected static final HvacMode TARGET_MODE_EDEFAULT = HvacMode.OFF;

	/**
	 * The cached value of the '{@link #getTargetMode() <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMode()
	 * @generated
	 * @ordered
	 */
	protected HvacMode targetMode = TARGET_MODE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SetHvacModeActionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.SET_HVAC_MODE_ACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HvacMode getTargetMode() {
		return targetMode;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetMode(HvacMode newTargetMode) {
		HvacMode oldTargetMode = targetMode;
		targetMode = newTargetMode == null ? TARGET_MODE_EDEFAULT : newTargetMode;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SET_HVAC_MODE_ACTION__TARGET_MODE,
					oldTargetMode, targetMode));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC14_SetHvacModeTargetsHvac(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SetHvacModeAction::DC14_SetHvacModeTargetsHvac";
		try {
			/**
			 *
			 * inv DC14_SetHvacModeTargetsHvac:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.equipment <> null implies
			 *         self.equipment.oclIsKindOf(HVAC)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SET_HVAC_MODE_ACTION___DC14_SET_HVAC_MODE_TARGETS_HVAC__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_classroom_c_c_HVAC = idResolver
						.getClass(ClassroomTables.CLSSid_HVAC, null);
				final /*@NonInvalid*/ Boolean result;
				final /*@NonInvalid*/ Equipment equipment = this.getEquipment();
				final /*@NonInvalid*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE
						.evaluate(executor, equipment, TYP_classroom_c_c_HVAC).booleanValue();
				result = oclIsKindOf;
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.SET_HVAC_MODE_ACTION__TARGET_MODE:
			return getTargetMode();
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
		case ClassroomPackage.SET_HVAC_MODE_ACTION__TARGET_MODE:
			setTargetMode((HvacMode) newValue);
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
		case ClassroomPackage.SET_HVAC_MODE_ACTION__TARGET_MODE:
			setTargetMode(TARGET_MODE_EDEFAULT);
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
		case ClassroomPackage.SET_HVAC_MODE_ACTION__TARGET_MODE:
			return targetMode != TARGET_MODE_EDEFAULT;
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
		case ClassroomPackage.SET_HVAC_MODE_ACTION___DC14_SET_HVAC_MODE_TARGETS_HVAC__DIAGNOSTICCHAIN_MAP:
			return DC14_SetHvacModeTargetsHvac((DiagnosticChain) arguments.get(0),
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
		result.append(" (targetMode: ");
		result.append(targetMode);
		result.append(')');
		return result.toString();
	}

} //SetHvacModeActionImpl
