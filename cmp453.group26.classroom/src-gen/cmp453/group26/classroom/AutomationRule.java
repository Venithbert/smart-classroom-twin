/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Automation Rule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.AutomationRule#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.AutomationRule#getClassroom <em>Classroom</em>}</li>
 *   <li>{@link cmp453.group26.classroom.AutomationRule#getConditions <em>Conditions</em>}</li>
 *   <li>{@link cmp453.group26.classroom.AutomationRule#getActions <em>Actions</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getAutomationRule()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC13_ActionTargetsClassroomEquipment'"
 * @generated
 */
public interface AutomationRule extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getAutomationRule_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.AutomationRule#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classroom</em>' reference.
	 * @see #setClassroom(Classroom)
	 * @see cmp453.group26.classroom.ClassroomPackage#getAutomationRule_Classroom()
	 * @model required="true"
	 * @generated
	 */
	Classroom getClassroom();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.AutomationRule#getClassroom <em>Classroom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Classroom</em>' reference.
	 * @see #getClassroom()
	 * @generated
	 */
	void setClassroom(Classroom value);

	/**
	 * Returns the value of the '<em><b>Conditions</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Condition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Conditions</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getAutomationRule_Conditions()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Condition> getConditions();

	/**
	 * Returns the value of the '<em><b>Actions</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group26.classroom.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actions</em>' containment reference list.
	 * @see cmp453.group26.classroom.ClassroomPackage#getAutomationRule_Actions()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Action> getActions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.classroom &lt;&gt; null implies self.actions-&gt;select(a | a.oclIsKindOf(DeviceAction))\n\t\t\t\t-&gt;forAll(a | self.classroom.equipment-&gt;includes(a.oclAsType(DeviceAction).equipment))'"
	 * @generated
	 */
	boolean DC13_ActionTargetsClassroomEquipment(DiagnosticChain diagnostics, Map<Object, Object> context);

} // AutomationRule
