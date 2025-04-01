/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule.impl;

import ca.magic.processenactment.schedule.Join;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.SchedulePackage;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Join</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class JoinImpl extends ControlImpl implements Join {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected JoinImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SchedulePackage.Literals.JOIN;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public boolean isComplete() {
		for (Node n : getPrevious())
			if (!n.isComplete())
				return false;
		return true;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public void setNext(Node next) {
		getNext().remove(next);
		getNext().add(next);
	}

} //JoinImpl
