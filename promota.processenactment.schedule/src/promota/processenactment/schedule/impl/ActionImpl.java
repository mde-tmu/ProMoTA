/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule.impl;

import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.EObjectParameterValue;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Parameter;
import ca.magic.processenactment.schedule.ReferenceParameterValue;
import ca.magic.processenactment.schedule.ScheduleFactory;
import ca.magic.processenactment.schedule.SchedulePackage;
import ca.magic.processenactment.schedule.StringParameterValue;
import ca.magic.processenactment.schedule.URIParameterValue;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Action</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.impl.ActionImpl#getHandlerClass <em>Handler Class</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.impl.ActionImpl#getParameters <em>Parameters</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.impl.ActionImpl#isProcessing <em>Processing</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActionImpl extends NodeImpl implements Action {
	/**
	 * The default value of the '{@link #getHandlerClass() <em>Handler Class</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHandlerClass()
	 * @generated
	 * @ordered
	 */
	protected static final String HANDLER_CLASS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getHandlerClass() <em>Handler Class</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHandlerClass()
	 * @generated
	 * @ordered
	 */
	protected String handlerClass = HANDLER_CLASS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getParameters() <em>Parameters</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParameters()
	 * @generated
	 * @ordered
	 */
	protected EList<Parameter> parameters;

	/**
	 * The default value of the '{@link #isProcessing() <em>Processing</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isProcessing()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PROCESSING_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isProcessing() <em>Processing</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isProcessing()
	 * @generated
	 * @ordered
	 */
	protected boolean processing = PROCESSING_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SchedulePackage.Literals.ACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getHandlerClass() {
		return handlerClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHandlerClass(String newHandlerClass) {
		String oldHandlerClass = handlerClass;
		handlerClass = newHandlerClass;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SchedulePackage.ACTION__HANDLER_CLASS, oldHandlerClass, handlerClass));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Parameter> getParameters() {
		if (parameters == null) {
			parameters = new EObjectContainmentEList<Parameter>(Parameter.class, this, SchedulePackage.ACTION__PARAMETERS);
		}
		return parameters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isProcessing() {
		return processing;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setProcessing(boolean newProcessing) {
		boolean oldProcessing = processing;
		processing = newProcessing;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SchedulePackage.ACTION__PROCESSING, oldProcessing, processing));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SchedulePackage.ACTION__PARAMETERS:
				return ((InternalEList<?>)getParameters()).basicRemove(otherEnd, msgs);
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
			case SchedulePackage.ACTION__HANDLER_CLASS:
				return getHandlerClass();
			case SchedulePackage.ACTION__PARAMETERS:
				return getParameters();
			case SchedulePackage.ACTION__PROCESSING:
				return isProcessing();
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
			case SchedulePackage.ACTION__HANDLER_CLASS:
				setHandlerClass((String)newValue);
				return;
			case SchedulePackage.ACTION__PARAMETERS:
				getParameters().clear();
				getParameters().addAll((Collection<? extends Parameter>)newValue);
				return;
			case SchedulePackage.ACTION__PROCESSING:
				setProcessing((Boolean)newValue);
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
			case SchedulePackage.ACTION__HANDLER_CLASS:
				setHandlerClass(HANDLER_CLASS_EDEFAULT);
				return;
			case SchedulePackage.ACTION__PARAMETERS:
				getParameters().clear();
				return;
			case SchedulePackage.ACTION__PROCESSING:
				setProcessing(PROCESSING_EDEFAULT);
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
			case SchedulePackage.ACTION__HANDLER_CLASS:
				return HANDLER_CLASS_EDEFAULT == null ? handlerClass != null : !HANDLER_CLASS_EDEFAULT.equals(handlerClass);
			case SchedulePackage.ACTION__PARAMETERS:
				return parameters != null && !parameters.isEmpty();
			case SchedulePackage.ACTION__PROCESSING:
				return processing != PROCESSING_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuffer result = new StringBuffer(super.toString());
		result.append(" (handlerClass: ");
		result.append(handlerClass);
		result.append(", processing: ");
		result.append(processing);
		result.append(')');
		return result.toString();
	}
	
	private boolean complete = false;
	
	@Override
	public void setComplete(boolean c) {
		complete = c;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public boolean isComplete() {
		return complete;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Parameter addParameter(String key, Object value) {
		Parameter param = ScheduleFactory.eINSTANCE.createParameter();
		param.setKey(key);
		
		if (value instanceof URI) {
			URIParameterValue upv = ScheduleFactory.eINSTANCE.createURIParameterValue();
			upv.setValue((URI)value);
			param.setValue(upv);
		} else if (value instanceof EObject) {
			EObjectParameterValue epv = ScheduleFactory.eINSTANCE.createEObjectParameterValue();
			epv.setValue((EObject)value);
			param.setValue(epv);
		} else if (value instanceof Parameter) {
			ReferenceParameterValue rpv = ScheduleFactory.eINSTANCE.createReferenceParameterValue();
			rpv.setReference((Parameter)value);
			param.setValue(rpv);
		} else {
			StringParameterValue spv = ScheduleFactory.eINSTANCE.createStringParameterValue();
			if (value instanceof String)
				spv.setValue((String)value);
			else
				spv.setValue("<undef>");
			param.setValue(spv);
		}
		
		getParameters().add(param);
		return param;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public void setNext(Node next) {
		getNext().remove(next);
		getNext().add(next);
	}

} //ActionImpl
