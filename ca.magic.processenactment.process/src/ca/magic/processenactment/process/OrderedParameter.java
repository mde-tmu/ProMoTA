/**
 */
package ca.magic.processenactment.process;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ordered Parameter</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.process.OrderedParameter#getOrder <em>Order</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.process.ProcessPackage#getOrderedParameter()
 * @model
 * @generated
 */
public interface OrderedParameter extends Parameter {
	/**
	 * Returns the value of the '<em><b>Order</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Order</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Order</em>' attribute.
	 * @see #setOrder(int)
	 * @see ca.magic.processenactment.process.ProcessPackage#getOrderedParameter_Order()
	 * @model
	 * @generated
	 */
	int getOrder();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.OrderedParameter#getOrder <em>Order</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Order</em>' attribute.
	 * @see #getOrder()
	 * @generated
	 */
	void setOrder(int value);

} // OrderedParameter
