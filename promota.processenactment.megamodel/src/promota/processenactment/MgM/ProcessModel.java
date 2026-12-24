/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Process Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.ProcessModel#getWeave <em>Weave</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getProcessModel()
 * @model
 * @generated
 */
public interface ProcessModel extends Model {
	/**
	 * Returns the value of the '<em><b>Weave</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Weave</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Weave</em>' reference.
	 * @see #setWeave(WeavingModel)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getProcessModel_Weave()
	 * @model
	 * @generated
	 */
	WeavingModel getWeave();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.ProcessModel#getWeave <em>Weave</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Weave</em>' reference.
	 * @see #getWeave()
	 * @generated
	 */
	void setWeave(WeavingModel value);

} // ProcessModel
