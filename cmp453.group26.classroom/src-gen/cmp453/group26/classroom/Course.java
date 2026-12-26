/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Course</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Course#getCode <em>Code</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Course#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Course#getEnrolledCount <em>Enrolled Count</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Course#getSlots <em>Slots</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getCourse()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF09_RequiredCourseName'"
 * @generated
 */
public interface Course extends EObject {
	/**
	 * Returns the value of the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Code</em>' attribute.
	 * @see #setCode(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCourse_Code()
	 * @model
	 * @generated
	 */
	String getCode();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Course#getCode <em>Code</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Code</em>' attribute.
	 * @see #getCode()
	 * @generated
	 */
	void setCode(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCourse_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Course#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Enrolled Count</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Enrolled Count</em>' attribute.
	 * @see #setEnrolledCount(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCourse_EnrolledCount()
	 * @model required="true"
	 * @generated
	 */
	int getEnrolledCount();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Course#getEnrolledCount <em>Enrolled Count</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Enrolled Count</em>' attribute.
	 * @see #getEnrolledCount()
	 * @generated
	 */
	void setEnrolledCount(int value);

	/**
	 * Returns the value of the '<em><b>Slots</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.ScheduleSlot}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Slots</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getCourse_Slots()
	 * @model containment="true"
	 * @generated
	 */
	EList<ScheduleSlot> getSlots();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.slots-&gt;forAll(s | s.classroom &lt;&gt; null implies self.enrolledCount &lt;= s.classroom.capacity)'"
	 * @generated
	 */
	boolean DC10_EnrollmentWithinCapacity(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.enrolledCount &gt;= 0'"
	 * @generated
	 */
	boolean WF04_NonNegativeEnrollment(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name &lt;&gt; null and self.name.trim().size() &gt; 0'"
	 * @generated
	 */
	boolean WF09_RequiredCourseName(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Course
