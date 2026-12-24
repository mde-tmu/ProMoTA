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
 * <p>A representation of the model object '<em><b>History</b></em>'.</p>
 * 
 * <p>An history is an object associated with every resource of the megamodel and tracks the
 * versions of that resource for traceability purposes.</p>
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.History#getVersions <em>Versions</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.History#getMegamodel <em>Megamodel</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getHistory()
 * @model
 * @generated
 */
public interface History extends EObject {
	/**
	 * Returns the value of the '<em><b>Versions</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.Resource}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Resource#getHistory <em>History</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>Retrieve all of the versions managed by this history.</p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Versions</em>' reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getHistory_Versions()
	 * @see ca.magic.processenactment.MgM.Resource#getHistory
	 * @model opposite="history"
	 * @generated
	 */
	EList<Resource> getVersions();

	/**
	 * Returns the value of the '<em><b>Megamodel</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.MegaModel#getHistories <em>Histories</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Megamodel</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Megamodel</em>' container reference.
	 * @see #setMegamodel(MegaModel)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getHistory_Megamodel()
	 * @see ca.magic.processenactment.MgM.MegaModel#getHistories
	 * @model opposite="histories" transient="false"
	 * @generated
	 */
	MegaModel getMegamodel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.History#getMegamodel <em>Megamodel</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Megamodel</em>' container reference.
	 * @see #getMegamodel()
	 * @generated
	 */
	void setMegamodel(MegaModel value);

	/**
	 * <!-- begin-user-doc -->
	 * <p>Retrieve the resource with the most recent timestamp of the history, either existing or not.</p>
	 * 
	 * @return the most recent resource in the history, existing or not, or existing only if mustExist is set to true
	 * @param mustExist indicate that the resource returned must actually exist. If set to false, the function can return any resource, existing or not, that is the latest, including place holders.
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	Resource latest(boolean mustExist);

	/**
	 * <!-- begin-user-doc -->
	 * <p>Append a new resource to the history pool</p>
	 * 
	 * @param r the resource to add
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	void addVersion(Resource r);
	
	/**
	 * @generated NOT
	 */
	String toDebugString();

} // History
