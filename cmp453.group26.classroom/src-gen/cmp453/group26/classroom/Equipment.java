/**
 */
package cmp453.group26.classroom;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Equipment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Equipment#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Equipment#getState <em>State</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getEquipment()
 * @model abstract="true"
 * @generated
 */
public interface Equipment extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getEquipment_Id()
	 * @model
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Equipment#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>State</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.OperationalState}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>State</em>' attribute.
	 * @see cmp453.group26.classroom.OperationalState
	 * @see #setState(OperationalState)
	 * @see cmp453.group26.classroom.ClassroomPackage#getEquipment_State()
	 * @model
	 * @generated
	 */
	OperationalState getState();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Equipment#getState <em>State</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>State</em>' attribute.
	 * @see cmp453.group26.classroom.OperationalState
	 * @see #getState()
	 * @generated
	 */
	void setState(OperationalState value);

} // Equipment
