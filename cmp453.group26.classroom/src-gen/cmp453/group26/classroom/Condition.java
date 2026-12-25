/**
 */
package cmp453.group26.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group26.classroom.Condition#getMetric <em>Metric</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Condition#getOperator <em>Operator</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Condition#getThreshold <em>Threshold</em>}</li>
 *   <li>{@link cmp453.group26.classroom.Condition#getDurationMinutes <em>Duration Minutes</em>}</li>
 * </ul>
 *
 * @see cmp453.group26.classroom.ClassroomPackage#getCondition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='WF05_ValidConditionParams'"
 * @generated
 */
public interface Condition extends EObject {
	/**
	 * Returns the value of the '<em><b>Metric</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.MetricType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metric</em>' attribute.
	 * @see cmp453.group26.classroom.MetricType
	 * @see #setMetric(MetricType)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCondition_Metric()
	 * @model
	 * @generated
	 */
	MetricType getMetric();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Condition#getMetric <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric</em>' attribute.
	 * @see cmp453.group26.classroom.MetricType
	 * @see #getMetric()
	 * @generated
	 */
	void setMetric(MetricType value);

	/**
	 * Returns the value of the '<em><b>Operator</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group26.classroom.ComparisonOp}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operator</em>' attribute.
	 * @see cmp453.group26.classroom.ComparisonOp
	 * @see #setOperator(ComparisonOp)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCondition_Operator()
	 * @model
	 * @generated
	 */
	ComparisonOp getOperator();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Condition#getOperator <em>Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operator</em>' attribute.
	 * @see cmp453.group26.classroom.ComparisonOp
	 * @see #getOperator()
	 * @generated
	 */
	void setOperator(ComparisonOp value);

	/**
	 * Returns the value of the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Threshold</em>' attribute.
	 * @see #setThreshold(double)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCondition_Threshold()
	 * @model required="true"
	 * @generated
	 */
	double getThreshold();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Condition#getThreshold <em>Threshold</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Threshold</em>' attribute.
	 * @see #getThreshold()
	 * @generated
	 */
	void setThreshold(double value);

	/**
	 * Returns the value of the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duration Minutes</em>' attribute.
	 * @see #setDurationMinutes(int)
	 * @see cmp453.group26.classroom.ClassroomPackage#getCondition_DurationMinutes()
	 * @model required="true"
	 * @generated
	 */
	int getDurationMinutes();

	/**
	 * Sets the value of the '{@link cmp453.group26.classroom.Condition#getDurationMinutes <em>Duration Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duration Minutes</em>' attribute.
	 * @see #getDurationMinutes()
	 * @generated
	 */
	void setDurationMinutes(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.durationMinutes &gt;= 0 and\n\t\t\t(self.metric = MetricType::OCCUPANCY_PERCENT implies (self.threshold &gt;= 0.0 and self.threshold &lt;= 100.0))'"
	 * @generated
	 */
	boolean WF05_ValidConditionParams(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Condition
