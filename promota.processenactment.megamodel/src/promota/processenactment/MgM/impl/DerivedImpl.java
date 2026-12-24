/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.Derived;
import ca.magic.processenactment.MgM.MgMPackage;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Derived</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public abstract class DerivedImpl extends OriginImpl implements Derived {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DerivedImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.DERIVED;
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String toDebugString() {
		return "!";
	}

} //DerivedImpl
