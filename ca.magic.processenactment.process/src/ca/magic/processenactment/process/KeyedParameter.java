/**
 */
package ca.magic.processenactment.process;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Keyed Parameter</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.process.KeyedParameter#getKey <em>Key</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.KeyedParameter#getSeparator <em>Separator</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.process.ProcessPackage#getKeyedParameter()
 * @model
 * @generated
 */
public interface KeyedParameter extends Parameter {
	/**
	 * Returns the value of the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Key</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Key</em>' attribute.
	 * @see #setKey(String)
	 * @see ca.magic.processenactment.process.ProcessPackage#getKeyedParameter_Key()
	 * @model
	 * @generated
	 */
	String getKey();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.KeyedParameter#getKey <em>Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Key</em>' attribute.
	 * @see #getKey()
	 * @generated
	 */
	void setKey(String value);

	/**
	 * Returns the value of the '<em><b>Separator</b></em>' attribute.
	 * The default value is <code>""</code>.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Separator</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Separator</em>' attribute.
	 * @see #setSeparator(String)
	 * @see ca.magic.processenactment.process.ProcessPackage#getKeyedParameter_Separator()
	 * @model default=""
	 * @generated
	 */
	String getSeparator();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.KeyedParameter#getSeparator <em>Separator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Separator</em>' attribute.
	 * @see #getSeparator()
	 * @generated
	 */
	void setSeparator(String value);

} // KeyedParameter
