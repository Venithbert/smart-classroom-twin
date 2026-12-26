/**
 */
package cmp453.group26.classroom;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>HVAC</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.HVAC#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getHVAC()
 * @model
 * @generated
 */
public interface HVAC extends Equipment {
	/**
	 * Returns the value of the '<em><b>Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.HvacMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mode</em>' attribute.
	 * @see cmp453.group26.classroom.HvacMode
	 * @see #setMode(HvacMode)
	 * @see cmp453.group26.classroom.ClassroomPackage#getHVAC_Mode()
	 * @model
	 * @generated
	 */
	HvacMode getMode();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.HVAC#getMode <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mode</em>' attribute.
	 * @see cmp453.group26.classroom.HvacMode
	 * @see #getMode()
	 * @generated
	 */
	void setMode(HvacMode value);

} // HVAC
