/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package promota.processenactment.schedule.impl;

import promota.processenactment.schedule.Fork;
import promota.processenactment.schedule.Node;
import promota.processenactment.schedule.SchedulePackage;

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
