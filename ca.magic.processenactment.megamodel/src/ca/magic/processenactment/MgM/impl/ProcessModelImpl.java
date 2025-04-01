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
import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.MgM.WeavingModel;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Process Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ProcessModelImpl#getWeave <em>Weave</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProcessModelImpl extends ModelImpl implements ProcessModel {
	/**
	 * The cached value of the '{@link #getWeave() <em>Weave</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeave()
	 * @generated
	 * @ordered
	 */
	protected WeavingModel weave;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProcessModelImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.PROCESS_MODEL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeavingModel getWeave() {
		if (weave != null && weave.eIsProxy()) {
			InternalEObject oldWeave = (InternalEObject)weave;
			weave = (WeavingModel)eResolveProxy(oldWeave);
			if (weave != oldWeave) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.PROCESS_MODEL__WEAVE, oldWeave, weave));
			}
		}
		return weave;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeavingModel basicGetWeave() {
		return weave;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setWeave(WeavingModel newWeave) {
		WeavingModel oldWeave = weave;
		weave = newWeave;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.PROCESS_MODEL__WEAVE, oldWeave, weave));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MgMPackage.PROCESS_MODEL__WEAVE:
				if (resolve) return getWeave();
				return basicGetWeave();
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
			case MgMPackage.PROCESS_MODEL__WEAVE:
				setWeave((WeavingModel)newValue);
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
			case MgMPackage.PROCESS_MODEL__WEAVE:
				setWeave((WeavingModel)null);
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
			case MgMPackage.PROCESS_MODEL__WEAVE:
				return weave != null;
		}
		return super.eIsSet(featureID);
	}

} //ProcessModelImpl
