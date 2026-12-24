/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel <em>Megamodel</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getElementMapping()
 * @model abstract="true"
 * @generated
 */
public interface ElementMapping extends EObject {
	/**
	 * Returns the value of the '<em><b>Megamodel</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMappings <em>Mappings</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Megamodel</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Megamodel</em>' container reference.
	 * @see #setMegamodel(MgMMapping)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getElementMapping_Megamodel()
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMappings
	 * @model opposite="mappings" required="true" transient="false"
	 * @generated
	 */
	MgMMapping getMegamodel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel <em>Megamodel</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Megamodel</em>' container reference.
	 * @see #getMegamodel()
	 * @generated
	 */
	void setMegamodel(MgMMapping value);

} // ElementMapping
