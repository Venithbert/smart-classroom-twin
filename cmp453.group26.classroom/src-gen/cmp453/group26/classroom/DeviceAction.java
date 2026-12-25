/**
 */
package cmp453.group26.classroom;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Device Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.DeviceAction#getEquipment <em>Equipment</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getDeviceAction()
 * @model abstract="true"
 * @generated
 */
public interface DeviceAction extends Action {
	/**
	 * Returns the value of the '<em><b>Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Equipment</em>' reference.
	 * @see #setEquipment(Equipment)
	 * @see cmp453.group26.classroom.ClassroomPackage#getDeviceAction_Equipment()
	 * @model required="true"
	 * @generated
	 */
	Equipment getEquipment();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.DeviceAction#getEquipment <em>Equipment</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Equipment</em>' reference.
	 * @see #getEquipment()
	 * @generated
	 */
	void setEquipment(Equipment value);

} // DeviceAction
