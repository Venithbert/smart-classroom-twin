/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Classroom</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Classroom#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Classroom#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Classroom#getCapacity <em>Capacity</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Classroom#getFloor <em>Floor</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Classroom#getEquipment <em>Equipment</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Classroom#getSensors <em>Sensors</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC04_UniqueSensorId'"
 * @generated
 */
public interface Classroom extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * The default value is <code>""</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Id()
	 * @model default=""
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Classroom#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Classroom#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capacity</em>' attribute.
	 * @see #setCapacity(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Capacity()
	 * @model required="true"
	 * @generated
	 */
	int getCapacity();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Classroom#getCapacity <em>Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Capacity</em>' attribute.
	 * @see #getCapacity()
	 * @generated
	 */
	void setCapacity(int value);

	/**
	 * Returns the value of the '<em><b>Floor</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Floor</em>' attribute.
	 * @see #setFloor(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Floor()
	 * @model required="true"
	 * @generated
	 */
	int getFloor();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Classroom#getFloor <em>Floor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Floor</em>' attribute.
	 * @see #getFloor()
	 * @generated
	 */
	void setFloor(int value);

	/**
	 * Returns the value of the '<em><b>Equipment</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Equipment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Equipment</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Equipment()
	 * @model containment="true"
	 * @generated
	 */
	EList<Equipment> getEquipment();

	/**
	 * Returns the value of the '<em><b>Sensors</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Sensor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sensors</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getClassroom_Sensors()
	 * @model containment="true"
	 * @generated
	 */
	EList<Sensor> getSensors();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.capacity &gt; 0'"
	 * @generated
	 */
	boolean DC02_PositiveCapacity(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name &lt;&gt; null and self.name.trim().size() &gt; 0'"
	 * @generated
	 */
	boolean WF08_RequiredClassroomName(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.equipment-&gt;forAll(e | e.id &lt;&gt; null and e.id.trim().size() &gt; 0) and self.equipment-&gt;isUnique(e | e.id)'"
	 * @generated
	 */
	boolean DC03_UniqueEquipmentId(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.sensors-&gt;forAll(s | s.id &lt;&gt; null and s.id.trim().size() &gt; 0) and self.sensors-&gt;isUnique(s | s.id)'"
	 * @generated
	 */
	boolean DC04_UniqueSensorId(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Classroom
