/**
 */
package ca.magic.processenactment.process;

import org.eclipse.emf.common.util.URI;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.process.ModelValue#getModelReference <em>Model Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.ModelValue#getModel <em>Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.ModelValue#getMetaModelReference <em>Meta Model Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.ModelValue#getMetaModel <em>Meta Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.ModelValue#getDirection <em>Direction</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue()
 * @model
 * @generated
 */
public interface ModelValue extends Value {
	/**
	 * Returns the value of the '<em><b>Model Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Model Reference</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Model Reference</em>' attribute.
	 * @see #setModelReference(String)
	 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue_ModelReference()
	 * @model
	 * @generated
	 */
	String getModelReference();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.ModelValue#getModelReference <em>Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Model Reference</em>' attribute.
	 * @see #getModelReference()
	 * @generated
	 */
	void setModelReference(String value);

	/**
	 * Returns the value of the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Model</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Model</em>' attribute.
	 * @see #setModel(URI)
	 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue_Model()
	 * @model dataType="ca.magic.processenactment.process.URI"
	 * @generated
	 */
	URI getModel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.ModelValue#getModel <em>Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Model</em>' attribute.
	 * @see #getModel()
	 * @generated
	 */
	void setModel(URI value);

	/**
	 * Returns the value of the '<em><b>Meta Model Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Meta Model Reference</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Meta Model Reference</em>' attribute.
	 * @see #setMetaModelReference(String)
	 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue_MetaModelReference()
	 * @model
	 * @generated
	 */
	String getMetaModelReference();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.ModelValue#getMetaModelReference <em>Meta Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Meta Model Reference</em>' attribute.
	 * @see #getMetaModelReference()
	 * @generated
	 */
	void setMetaModelReference(String value);

	/**
	 * Returns the value of the '<em><b>Meta Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Meta Model</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Meta Model</em>' attribute.
	 * @see #setMetaModel(URI)
	 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue_MetaModel()
	 * @model dataType="ca.magic.processenactment.process.URI"
	 * @generated
	 */
	URI getMetaModel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.ModelValue#getMetaModel <em>Meta Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Meta Model</em>' attribute.
	 * @see #getMetaModel()
	 * @generated
	 */
	void setMetaModel(URI value);

	/**
	 * Returns the value of the '<em><b>Direction</b></em>' attribute.
	 * The literals are from the enumeration {@link ca.magic.processenactment.process.Direction}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Direction</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Direction</em>' attribute.
	 * @see ca.magic.processenactment.process.Direction
	 * @see #setDirection(Direction)
	 * @see ca.magic.processenactment.process.ProcessPackage#getModelValue_Direction()
	 * @model
	 * @generated
	 */
	Direction getDirection();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.process.ModelValue#getDirection <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Direction</em>' attribute.
	 * @see ca.magic.processenactment.process.Direction
	 * @see #getDirection()
	 * @generated
	 */
	void setDirection(Direction value);

} // ModelValue
