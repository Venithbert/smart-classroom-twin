/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Set Hvac Mode Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.SetHvacModeAction#getTargetMode <em>Target Mode</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getSetHvacModeAction()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC14_SetHvacModeTargetsHvac'"
 * @generated
 */
public interface SetHvacModeAction extends DeviceAction {
	/**
	 * Returns the value of the '<em><b>Target Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.HvacMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Mode</em>' attribute.
	 * @see cmp453.group26.classroom.HvacMode
	 * @see #setTargetMode(HvacMode)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSetHvacModeAction_TargetMode()
	 * @model
	 * @generated
	 */
	HvacMode getTargetMode();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.SetHvacModeAction#getTargetMode <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Mode</em>' attribute.
	 * @see cmp453.group26.classroom.HvacMode
	 * @see #getTargetMode()
	 * @generated
	 */
	void setTargetMode(HvacMode value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.equipment &lt;&gt; null implies self.equipment.oclIsKindOf(HVAC)'"
	 * @generated
	 */
	boolean DC14_SetHvacModeTargetsHvac(DiagnosticChain diagnostics, Map<Object, Object> context);

} // SetHvacModeAction
