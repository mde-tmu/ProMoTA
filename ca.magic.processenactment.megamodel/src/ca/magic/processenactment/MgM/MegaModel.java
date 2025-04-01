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
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * <p>A representation of the model object '<em><b>Mega Model</b></em>'.</p>
 * 
 * <p>The megamodel is a repository for storing resources of all types, keeping track of their changes, origins,
 * conformity, etc.</p>
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.MegaModel#getResources <em>Resources</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.MegaModel#getHistories <em>Histories</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getMegaModel()
 * @model
 * @generated
 */
public interface MegaModel extends EObject {
	/**
	 * Returns the value of the '<em><b>Resources</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.Resource}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Resource#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * Get every resources registered inside the mega model
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resources</em>' containment reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getMegaModel_Resources()
	 * @see ca.magic.processenactment.MgM.Resource#getMegamodel
	 * @model opposite="megamodel" containment="true"
	 * @generated
	 */
	EList<Resource> getResources();

	/**
	 * Returns the value of the '<em><b>Histories</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.History}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.History#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Histories</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Histories</em>' containment reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getMegaModel_Histories()
	 * @see ca.magic.processenactment.MgM.History#getMegamodel
	 * @model opposite="megamodel" containment="true"
	 * @generated
	 */
	EList<History> getHistories();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model nameRequired="true"
	 * @generated
	 */
	Resource get(String name, MetaData specific, boolean mustExist);

	/**
	 * <!-- begin-user-doc -->
	 * <p>Append a resource to the megamodel.</p>
	 * 
	 * @param r resource to add
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	void addResource(Resource r);

} // MegaModel
