/**
 */
package cmp453.group26.classroom;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Power Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.PowerAction#getCommand <em>Command</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getPowerAction()
 * @model
 * @generated
 */
public interface PowerAction extends DeviceAction {
	/**
	 * Returns the value of the '<em><b>Command</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.PowerCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Command</em>' attribute.
	 * @see cmp453.group26.classroom.PowerCommand
	 * @see #setCommand(PowerCommand)
	 * @see cmp453.group26.classroom.ClassroomPackage#getPowerAction_Command()
	 * @model
	 * @generated
	 */
	PowerCommand getCommand();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.PowerAction#getCommand <em>Command</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Command</em>' attribute.
	 * @see cmp453.group26.classroom.PowerCommand
	 * @see #getCommand()
	 * @generated
	 */
	void setCommand(PowerCommand value);

} // PowerAction
