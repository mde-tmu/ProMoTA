/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>UML Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.UMLModel#getProfiles <em>Profiles</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getUMLModel()
 * @model
 * @generated
 */
public interface UMLModel extends Model {
	/**
	 * Returns the value of the '<em><b>Profiles</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.Profile}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Profile#getProfileinstances <em>Profileinstances</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Profiles</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Profiles</em>' reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getUMLModel_Profiles()
	 * @see ca.magic.processenactment.MgM.Profile#getProfileinstances
	 * @model opposite="profileinstances"
	 * @generated
	 */
	EList<Profile> getProfiles();

} // UMLModel
