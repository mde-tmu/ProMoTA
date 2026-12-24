/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package promota.processenactment.MgM;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link promota.processenactment.MgM.Model#getConformsTo <em>Conforms To</em>}</li>
 * </ul>
 *
 * @see promota.processenactment.MgM.MgMPackage#getModel()
 * @model
 * @generated
 */
public interface Model extends Resource {
	/**
	 * Returns the value of the '<em><b>Conforms To</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.MetaModel#getInstances <em>Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Conforms To</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Conforms To</em>' reference.
	 * @see #setConformsTo(MetaModel)
	 * @see promota.processenactment.MgM.MgMPackage#getModel_ConformsTo()
	 * @see promota.processenactment.MgM.MetaModel#getInstances
	 * @model opposite="instances"
	 * @generated
	 */
	MetaModel getConformsTo();
	
	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Model#getConformsTo <em>Conforms To</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Conforms To</em>' reference.
	 * @see #getConformsTo()
	 * @generated
	 */
	void setConformsTo(MetaModel value);

} // Model
