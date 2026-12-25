/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Simulation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Simulation#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Simulation#getStartMinute <em>Start Minute</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Simulation#getDurationMinutes <em>Duration Minutes</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Simulation#getStepMinutes <em>Step Minutes</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Simulation#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF06_ValidSimulationBounds'"
 * @generated
 */
public interface Simulation extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Simulation#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Start Minute</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Minute</em>' attribute.
	 * @see #setStartMinute(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation_StartMinute()
	 * @model required="true"
	 * @generated
	 */
	int getStartMinute();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Simulation#getStartMinute <em>Start Minute</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Minute</em>' attribute.
	 * @see #getStartMinute()
	 * @generated
	 */
	void setStartMinute(int value);

	/**
	 * Returns the value of the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duration Minutes</em>' attribute.
	 * @see #setDurationMinutes(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation_DurationMinutes()
	 * @model required="true"
	 * @generated
	 */
	int getDurationMinutes();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Simulation#getDurationMinutes <em>Duration Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duration Minutes</em>' attribute.
	 * @see #getDurationMinutes()
	 * @generated
	 */
	void setDurationMinutes(int value);

	/**
	 * Returns the value of the '<em><b>Step Minutes</b></em>' attribute.
	 * The default value is <code>"5"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Step Minutes</em>' attribute.
	 * @see #setStepMinutes(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation_StepMinutes()
	 * @model default="5" required="true"
	 * @generated
	 */
	int getStepMinutes();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Simulation#getStepMinutes <em>Step Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Step Minutes</em>' attribute.
	 * @see #getStepMinutes()
	 * @generated
	 */
	void setStepMinutes(int value);

	/**
	 * Returns the value of the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classroom</em>' reference.
	 * @see #setClassroom(Classroom)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSimulation_Classroom()
	 * @model required="true"
	 * @generated
	 */
	Classroom getClassroom();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Simulation#getClassroom <em>Classroom</em>}' reference.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.durationMinutes &gt; 0 and self.stepMinutes &gt; 0'"
	 * @generated
	 */
	boolean DC15_PositiveSimulationParams(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.startMinute &gt;= 0 and self.startMinute &lt; 1440 and self.stepMinutes &lt;= self.durationMinutes'"
	 * @generated
	 */
	boolean WF06_ValidSimulationBounds(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Simulation
