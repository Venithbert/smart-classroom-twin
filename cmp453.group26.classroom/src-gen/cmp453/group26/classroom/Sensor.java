/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Sensor#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Sensor#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Sensor#getIntervalMinutes <em>Interval Minutes</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getSensor()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF03_PositiveSensorInterval'"
 * @generated
 */
public interface Sensor extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSensor_Id()
	 * @model
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Sensor#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.SensorType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see cmp453.group26.classroom.SensorType
	 * @see #setType(SensorType)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSensor_Type()
	 * @model
	 * @generated
	 */
	SensorType getType();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Sensor#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see cmp453.group26.classroom.SensorType
	 * @see #getType()
	 * @generated
	 */
	void setType(SensorType value);

	/**
	 * Returns the value of the '<em><b>Interval Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interval Minutes</em>' attribute.
	 * @see #setIntervalMinutes(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getSensor_IntervalMinutes()
	 * @model required="true"
	 * @generated
	 */
	int getIntervalMinutes();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Sensor#getIntervalMinutes <em>Interval Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interval Minutes</em>' attribute.
	 * @see #getIntervalMinutes()
	 * @generated
	 */
	void setIntervalMinutes(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.oclContainer() &lt;&gt; null and self.oclContainer().oclIsKindOf(Classroom)'"
	 * @generated
	 */
	boolean DC05_SensorBelongsToClassroom(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.intervalMinutes &gt; 0'"
	 * @generated
	 */
	boolean WF03_PositiveSensorInterval(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Sensor
