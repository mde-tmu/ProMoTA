/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package promota.processenactment.MgM;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Meta Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link promota.processenactment.MgM.MetaModel#getInstances <em>Instances</em>}</li>
 * </ul>
 *
 * @see promota.processenactment.MgM.MgMPackage#getMetaModel()
 * @model
 * @generated
 */
public interface MetaModel extends Model {
	/**
	 * Returns the value of the '<em><b>Instances</b></em>' reference list.
	 * The list contents are of type {@link promota.processenactment.MgM.Model}.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.Model#getConformsTo <em>Conforms To</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Instances</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Instances</em>' reference list.
	 * @see promota.processenactment.MgM.MgMPackage#getMetaModel_Instances()
	 * @see promota.processenactment.MgM.Model#getConformsTo
	 * @model opposite="conformsTo"
	 * @generated
	 */
	EList<Model> getInstances();

} // MetaModel
