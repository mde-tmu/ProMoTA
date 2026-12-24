/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule.impl;

import ca.magic.processenactment.schedule.Merge;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.SchedulePackage;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Merge</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class MergeImpl extends ControlImpl implements Merge {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MergeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SchedulePackage.Literals.MERGE;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public boolean isComplete() {
		for (Node n : getPrevious())
			if (n.isComplete())
				return true;
		return false;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public void setNext(Node next) {
		getNext().remove(next);
		getNext().add(next);
	}

} //MergeImpl
