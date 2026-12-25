/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Campus Twin</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.CampusTwin#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.CampusTwin#getClassrooms <em>Classrooms</em>}</li>
 *   <li>{@link cmp453.group26.classroom.CampusTwin#getSimulations <em>Simulations</em>}</li>
 *   <li>{@link cmp453.group26.classroom.CampusTwin#getCourses <em>Courses</em>}</li>
 *   <li>{@link cmp453.group26.classroom.CampusTwin#getRules <em>Rules</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC09_NoScheduleConflict'"
 * @generated
 */
public interface CampusTwin extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.CampusTwin#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Classrooms</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Classroom}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classrooms</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin_Classrooms()
	 * @model containment="true"
	 * @generated
	 */
	EList<Classroom> getClassrooms();

	/**
	 * Returns the value of the '<em><b>Simulations</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Simulation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Simulations</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin_Simulations()
	 * @model containment="true"
	 * @generated
	 */
	EList<Simulation> getSimulations();

	/**
	 * Returns the value of the '<em><b>Courses</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Course}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Courses</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin_Courses()
	 * @model containment="true"
	 * @generated
	 */
	EList<Course> getCourses();

	/**
	 * Returns the value of the '<em><b>Rules</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.AutomationRule}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rules</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getCampusTwin_Rules()
	 * @model containment="true"
	 * @generated
	 */
	EList<AutomationRule> getRules();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.classrooms-&gt;forAll(c | c.id &lt;&gt; null and c.id.trim().size() &gt; 0) and self.classrooms-&gt;isUnique(c | c.id)'"
	 * @generated
	 */
	boolean DC01_UniqueClassroomId(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.rules-&gt;forAll(r | r.name &lt;&gt; null and r.name.trim().size() &gt; 0) and self.rules-&gt;isUnique(r | r.name)'"
	 * @generated
	 */
	boolean WF01_UniqueRuleName(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.courses-&gt;forAll(c | c.code &lt;&gt; null and c.code.trim().size() &gt; 0) and self.courses-&gt;isUnique(c | c.code)'"
	 * @generated
	 */
	boolean WF02_UniqueCourseCode(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.courses-&gt;forAll(c1, c2 |\n\t\t\t\tc1 &lt;&gt; c2 implies\n\t\t\t\t\tc1.slots-&gt;forAll(s1 | c2.slots-&gt;forAll(s2 |\n\t\t\t\t\t\t(s1.classroom &lt;&gt; null and s1.classroom = s2.classroom and s1.day = s2.day)\n\t\t\t\t\t\timplies (s1.endMinute &lt;= s2.startMinute or s2.endMinute &lt;= s1.startMinute))))'"
	 * @generated
	 */
	boolean DC09_NoScheduleConflict(DiagnosticChain diagnostics, Map<Object, Object> context);

} // CampusTwin
