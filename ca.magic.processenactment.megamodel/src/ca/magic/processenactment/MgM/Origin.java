/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Origin</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.Origin#getOf <em>Of</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getOrigin()
 * @model abstract="true"
 * @generated
 */
public interface Origin extends EObject {
	/**
	 * Returns the value of the '<em><b>Of</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Resource#getOrigin <em>Origin</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Of</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Of</em>' container reference.
	 * @see #setOf(Resource)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getOrigin_Of()
	 * @see ca.magic.processenactment.MgM.Resource#getOrigin
	 * @model opposite="origin" transient="false"
	 * @generated
	 */
	Resource getOf();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.Origin#getOf <em>Of</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Of</em>' container reference.
	 * @see #getOf()
	 * @generated
	 */
	void setOf(Resource value);

	/**
	 * @generated NOT
	 */
	public String toDebugString();
} // Origin
