/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference Parameter Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.ReferenceParameterValue#getReference <em>Reference</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getReferenceParameterValue()
 * @model
 * @generated
 */
public interface ReferenceParameterValue extends ParameterValue {
	/**
	 * Returns the value of the '<em><b>Reference</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Reference</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reference</em>' reference.
	 * @see #setReference(Parameter)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getReferenceParameterValue_Reference()
	 * @model
	 * @generated
	 */
	Parameter getReference();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.ReferenceParameterValue#getReference <em>Reference</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reference</em>' reference.
	 * @see #getReference()
	 * @generated
	 */
	void setReference(Parameter value);

} // ReferenceParameterValue
