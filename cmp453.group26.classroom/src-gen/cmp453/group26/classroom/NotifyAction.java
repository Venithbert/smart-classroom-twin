/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Notify Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.NotifyAction#getMessage <em>Message</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getNotifyAction()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF07_NonEmptyNotification'"
 * @generated
 */
public interface NotifyAction extends Action {
	/**
	 * Returns the value of the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Message</em>' attribute.
	 * @see #setMessage(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getNotifyAction_Message()
	 * @model
	 * @generated
	 */
	String getMessage();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.NotifyAction#getMessage <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Message</em>' attribute.
	 * @see #getMessage()
	 * @generated
	 */
	void setMessage(String value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.message &lt;&gt; null and self.message.trim().size() &gt; 0'"
	 * @generated
	 */
	boolean WF07_NonEmptyNotification(DiagnosticChain diagnostics, Map<Object, Object> context);

} // NotifyAction
