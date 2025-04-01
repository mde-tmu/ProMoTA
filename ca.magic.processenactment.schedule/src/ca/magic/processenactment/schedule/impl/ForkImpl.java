/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule.impl;

import ca.magic.processenactment.schedule.Fork;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.SchedulePackage;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fork</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class ForkImpl extends ControlImpl implements Fork {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ForkImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SchedulePackage.Literals.FORK;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public boolean isComplete() {
		return true;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public void addNext(Node next) {
		getNext().add(next);
	}

} //ForkImpl
