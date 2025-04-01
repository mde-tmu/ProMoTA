/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationExecution;
import ca.magic.processenactment.MgM.TransformationInOut;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transformation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationImpl#getInouts <em>Inouts</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationImpl#getTrace <em>Trace</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransformationImpl extends ModelImpl implements Transformation {
	/**
	 * The cached value of the '{@link #getInouts() <em>Inouts</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInouts()
	 * @generated
	 * @ordered
	 */
	protected EList<TransformationInOut> inouts;

	/**
	 * The cached value of the '{@link #getTrace() <em>Trace</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrace()
	 * @generated
	 * @ordered
	 */
	protected EList<TransformationExecution> trace;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransformationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.TRANSFORMATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<TransformationInOut> getInouts() {
		if (inouts == null) {
			inouts = new EObjectContainmentWithInverseEList<TransformationInOut>(TransformationInOut.class, this, MgMPackage.TRANSFORMATION__INOUTS, MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION);
		}
		return inouts;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<TransformationExecution> getTrace() {
		if (trace == null) {
			trace = new EObjectContainmentEList<TransformationExecution>(TransformationExecution.class, this, MgMPackage.TRANSFORMATION__TRACE);
		}
		return trace;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void execute(TransformationExecution execution) {
		// TODO: implement this method
		// Ensure that you remove @generated or mark it @generated NOT
		throw new UnsupportedOperationException();
		
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getInouts()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				return ((InternalEList<?>)getInouts()).basicRemove(otherEnd, msgs);
			case MgMPackage.TRANSFORMATION__TRACE:
				return ((InternalEList<?>)getTrace()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				return getInouts();
			case MgMPackage.TRANSFORMATION__TRACE:
				return getTrace();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				getInouts().clear();
				getInouts().addAll((Collection<? extends TransformationInOut>)newValue);
				return;
			case MgMPackage.TRANSFORMATION__TRACE:
				getTrace().clear();
				getTrace().addAll((Collection<? extends TransformationExecution>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				getInouts().clear();
				return;
			case MgMPackage.TRANSFORMATION__TRACE:
				getTrace().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION__INOUTS:
				return inouts != null && !inouts.isEmpty();
			case MgMPackage.TRANSFORMATION__TRACE:
				return trace != null && !trace.isEmpty();
		}
		return super.eIsSet(featureID);
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case MgMPackage.TRANSFORMATION___EXECUTE__TRANSFORMATIONEXECUTION:
				execute((TransformationExecution)arguments.get(0));
				return null;
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void addInOut(TransformationInOut inout) {
		inout.setTransformation(this);
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public TransformationInOut getFromReference(String ref) {
		for (TransformationInOut io : inouts) {
			if (io.getReference().equals(ref))
				return io;
		}
		return null;
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public Resource clone() {
		Transformation t = (Transformation)super.clone();
		t.getInouts().addAll(inouts);
		return t;
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void addTrace(TransformationExecution exec) {
		trace.add(exec);
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public String toDebugString() {
		StringBuffer result = new StringBuffer();
		result.append("<T>");
		result.append(super.toString());
		result.append(" <");
		result.append(getConformsTo());
		result.append("> // <");
		result.append(getUri().toString());
		result.append("> :\n");
		
		for (TransformationInOut io : inouts) {
			result.append(" => ");
			result.append(io);
			result.append("\n");
		}
		
		return result.toString();
	}

} //TransformationImpl
