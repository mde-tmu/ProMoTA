/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package promota.processenactment.MgM;

import org.eclipse.emf.common.util.URI;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link promota.processenactment.MgM.Resource#getName <em>Name</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#getUri <em>Uri</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#getOrigin <em>Origin</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#getHistory <em>History</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#getMetadata <em>Metadata</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#getMegamodel <em>Megamodel</em>}</li>
 *   <li>{@link promota.processenactment.MgM.Resource#isExists <em>Exists</em>}</li>
 * </ul>
 *
 * @see promota.processenactment.MgM.MgMPackage#getResource()
 * @model abstract="true"
 * @generated
 */
public interface Resource extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Name</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Uri</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Uri</em>' attribute.
	 * @see #setUri(URI)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Uri()
	 * @model dataType="promota.processenactment.MgM.URI"
	 * @generated
	 */
	URI getUri();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getUri <em>Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Uri</em>' attribute.
	 * @see #getUri()
	 * @generated
	 */
	void setUri(URI value);

	/**
	 * Returns the value of the '<em><b>Origin</b></em>' containment reference.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.Origin#getOf <em>Of</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Origin</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Origin</em>' containment reference.
	 * @see #setOrigin(Origin)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Origin()
	 * @see promota.processenactment.MgM.Origin#getOf
	 * @model opposite="of" containment="true"
	 * @generated
	 */
	Origin getOrigin();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getOrigin <em>Origin</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Origin</em>' containment reference.
	 * @see #getOrigin()
	 * @generated
	 */
	void setOrigin(Origin value);

	/**
	 * Returns the value of the '<em><b>History</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.History#getVersions <em>Versions</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>History</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>History</em>' reference.
	 * @see #setHistory(History)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_History()
	 * @see promota.processenactment.MgM.History#getVersions
	 * @model opposite="versions"
	 * @generated
	 */
	History getHistory();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getHistory <em>History</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>History</em>' reference.
	 * @see #getHistory()
	 * @generated
	 */
	void setHistory(History value);

	/**
	 * Returns the value of the '<em><b>Metadata</b></em>' containment reference.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.MetaData#getResource <em>Resource</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Metadata</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metadata</em>' containment reference.
	 * @see #setMetadata(MetaData)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Metadata()
	 * @see promota.processenactment.MgM.MetaData#getResource
	 * @model opposite="resource" containment="true"
	 * @generated
	 */
	MetaData getMetadata();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getMetadata <em>Metadata</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metadata</em>' containment reference.
	 * @see #getMetadata()
	 * @generated
	 */
	void setMetadata(MetaData value);

	/**
	 * Returns the value of the '<em><b>Megamodel</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.MgM.MegaModel#getResources <em>Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Megamodel</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Megamodel</em>' container reference.
	 * @see #setMegamodel(MegaModel)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Megamodel()
	 * @see promota.processenactment.MgM.MegaModel#getResources
	 * @model opposite="resources" transient="false"
	 * @generated
	 */
	MegaModel getMegamodel();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#getMegamodel <em>Megamodel</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Megamodel</em>' container reference.
	 * @see #getMegamodel()
	 * @generated
	 */
	void setMegamodel(MegaModel value);

	/**
	 * Returns the value of the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Exists</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Exists</em>' attribute.
	 * @see #setExists(boolean)
	 * @see promota.processenactment.MgM.MgMPackage#getResource_Exists()
	 * @model
	 * @generated
	 */
	boolean isExists();

	/**
	 * Sets the value of the '{@link promota.processenactment.MgM.Resource#isExists <em>Exists</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Exists</em>' attribute.
	 * @see #isExists()
	 * @generated
	 */
	void setExists(boolean value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	Resource clone();
	
	/**
	 * @generated NOT
	 */
	String toDebugString();

} // Resource
