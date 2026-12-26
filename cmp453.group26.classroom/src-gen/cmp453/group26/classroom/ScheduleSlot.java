/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Schedule Slot</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.ScheduleSlot#getDay <em>Day</em>}</li>
 *   <li>{@link cmp453.group26.classroom.ScheduleSlot#getStartMinute <em>Start Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.ScheduleSlot#getEndMinute <em>End Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.ScheduleSlot#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getScheduleSlot()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF10_ScheduleSlotBelongsToCourse'"
 * @generated
 */
public interface ScheduleSlot extends EObject {
	/**
	 * Returns the value of the '<em><b>Day</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.DayOfWeek}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Day</em>' attribute.
	 * @see cmp453.group26.classroom.DayOfWeek
	 * @see #setDay(DayOfWeek)
	 * @see cmp453.group26.classroom.ClassroomPackage#getScheduleSlot_Day()
	 * @model
	 * @generated
	 */
	DayOfWeek getDay();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.ScheduleSlot#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Day</em>' attribute.
	 * @see cmp453.group26.classroom.DayOfWeek
	 * @see #getDay()
	 * @generated
	 */
	void setDay(DayOfWeek value);

	/**
	 * Returns the value of the '<em><b>Start Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Minute</em>' attribute.
	 * @see #setStartMinute(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getScheduleSlot_StartMinute()
	 * @model required="true"
	 * @generated
	 */
	int getStartMinute();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.ScheduleSlot#getStartMinute <em>Start Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Minute</em>' attribute.
	 * @see #getStartMinute()
	 * @generated
	 */
	void setStartMinute(int value);

	/**
	 * Returns the value of the '<em><b>End Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End Minute</em>' attribute.
	 * @see #setEndMinute(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getScheduleSlot_EndMinute()
	 * @model required="true"
	 * @generated
	 */
	int getEndMinute();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.ScheduleSlot#getEndMinute <em>End Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End Minute</em>' attribute.
	 * @see #getEndMinute()
	 * @generated
	 */
	void setEndMinute(int value);

	/**
	 * Returns the value of the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classroom</em>' reference.
	 * @see #setClassroom(Classroom)
	 * @see cmp453.group26.classroom.ClassroomPackage#getScheduleSlot_Classroom()
	 * @model required="true"
	 * @generated
	 */
	Classroom getClassroom();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.ScheduleSlot#getClassroom <em>Classroom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Classroom</em>' reference.
	 * @see #getClassroom()
	 * @generated
	 */
	void setClassroom(Classroom value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.startMinute &gt;= 0 and self.endMinute &lt;= 1440 and self.startMinute &lt; self.endMinute'"
	 * @generated
	 */
	boolean DC08_StartBeforeEnd(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.oclContainer() &lt;&gt; null and self.oclContainer().oclIsKindOf(Course)'"
	 * @generated
	 */
	boolean WF10_ScheduleSlotBelongsToCourse(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ScheduleSlot
