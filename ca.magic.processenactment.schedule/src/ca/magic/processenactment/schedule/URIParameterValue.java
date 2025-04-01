/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule;

import org.eclipse.emf.common.util.URI;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>URI Parameter Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.URIParameterValue#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getURIParameterValue()
 * @model
 * @generated
 */
public interface URIParameterValue extends ParameterValue {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Value</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(URI)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getURIParameterValue_Value()
	 * @model dataType="ca.magic.processenactment.schedule.URI"
	 * @generated
	 */
	URI getValue();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.URIParameterValue#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(URI value);

} // URIParameterValue
