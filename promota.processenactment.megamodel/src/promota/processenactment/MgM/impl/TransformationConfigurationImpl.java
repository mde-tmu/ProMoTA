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
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.TransformationConfiguration;
import ca.magic.processenactment.MgM.TransformationInOut;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transformation Configuration</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl#getInout <em>Inout</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl#getModel <em>Model</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransformationConfigurationImpl extends MinimalEObjectImpl.Container implements TransformationConfiguration {
	/**
	 * The cached value of the '{@link #getInout() <em>Inout</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInout()
	 * @generated
	 * @ordered
	 */
	protected TransformationInOut inout;

	/**
	 * The cached value of the '{@link #getModel() <em>Model</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModel()
	 * @generated
	 * @ordered
	 */
	protected Model model;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransformationConfigurationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.TRANSFORMATION_CONFIGURATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TransformationInOut getInout() {
		if (inout != null && inout.eIsProxy()) {
			InternalEObject oldInout = (InternalEObject)inout;
			inout = (TransformationInOut)eResolveProxy(oldInout);
			if (inout != oldInout) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT, oldInout, inout));
			}
		}
		return inout;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TransformationInOut basicGetInout() {
		return inout;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setInout(TransformationInOut newInout) {
		TransformationInOut oldInout = inout;
		inout = newInout;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT, oldInout, inout));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Model getModel() {
		if (model != null && model.eIsProxy()) {
			InternalEObject oldModel = (InternalEObject)model;
			model = (Model)eResolveProxy(oldModel);
			if (model != oldModel) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL, oldModel, model));
			}
		}
		return model;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Model basicGetModel() {
		return model;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setModel(Model newModel) {
		Model oldModel = model;
		model = newModel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL, oldModel, model));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT:
				if (resolve) return getInout();
				return basicGetInout();
			case MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL:
				if (resolve) return getModel();
				return basicGetModel();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT:
				setInout((TransformationInOut)newValue);
				return;
			case MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL:
				setModel((Model)newValue);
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
			case MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT:
				setInout((TransformationInOut)null);
				return;
			case MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL:
				setModel((Model)null);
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
			case MgMPackage.TRANSFORMATION_CONFIGURATION__INOUT:
				return inout != null;
			case MgMPackage.TRANSFORMATION_CONFIGURATION__MODEL:
				return model != null;
		}
		return super.eIsSet(featureID);
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public String toDebugString() {
		if (eIsProxy()) return super.toString();

		StringBuffer result = new StringBuffer();
		result.append("(");
		result.append(inout.getDirection());
		result.append(": ");
		result.append(inout.getReference());
		result.append(") -> ");
		result.append(model);
		result.append(" // <");
		result.append(model.getUri().toString());
		result.append(">");
		return result.toString();
	}

} //TransformationConfigurationImpl
