/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage
 * @generated
 */
public interface WeaveFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	WeaveFactory eINSTANCE = ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeaveFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Mg MMapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Mg MMapping</em>'.
	 * @generated
	 */
	MgMMapping createMgMMapping();

	/**
	 * Returns a new object of class '<em>Action Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Action Mapping</em>'.
	 * @generated
	 */
	ActionMapping createActionMapping();

	/**
	 * Returns a new object of class '<em>Object Node Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Object Node Mapping</em>'.
	 * @generated
	 */
	ObjectNodeMapping createObjectNodeMapping();

	/**
	 * Returns a new object of class '<em>In Out Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>In Out Mapping</em>'.
	 * @generated
	 */
	InOutMapping createInOutMapping();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	WeavePackage getWeavePackage();

} //WeaveFactory
