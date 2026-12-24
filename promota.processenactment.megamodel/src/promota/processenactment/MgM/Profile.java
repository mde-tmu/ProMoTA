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
 * A representation of the model object '<em><b>Profile</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link promota.processenactment.MgM.Profile#getProfileinstances <em>Profileinstances</em>}</li>
 * </ul>
 *
 * @see promota.processenactment.MgM.MgMPackage#getProfile()
 * @model
 * @generated
 */
public interface Profile extends MetaModel, UMLModel {

	/**
	 * Returns the value of the '<em><b>Profileinstances</b></em>' reference list.
	 * The list contents are of type {@link promota.processenactment.MgM.UMLModel}.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.UMLModel#getProfiles <em>Profiles</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Profileinstances</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Profileinstances</em>' reference list.
	 * @see promota.processenactment.MgM.MgMPackage#getProfile_Profileinstances()
	 * @see promota.processenactment.MgM.UMLModel#getProfiles
	 * @model opposite="profiles"
	 * @generated
	 */
	EList<UMLModel> getProfileinstances();
} // Profile
