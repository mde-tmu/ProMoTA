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
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationConfiguration;
import ca.magic.processenactment.MgM.TransformationExecution;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transformation Execution</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationExecutionImpl#getConfigurations <em>Configurations</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationExecutionImpl#getTime <em>Time</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransformationExecutionImpl extends MinimalEObjectImpl.Container implements TransformationExecution {
	/**
	 * The cached value of the '{@link #getConfigurations() <em>Configurations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConfigurations()
	 * @generated
	 * @ordered
	 */
	protected EList<TransformationConfiguration> configurations;

	/**
	 * The default value of the '{@link #getTime() <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTime()
	 * @generated
	 * @ordered
	 */
	protected static final Timestamp TIME_EDEFAULT = null;
	/**
	 * The cached value of the '{@link #getTime() <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTime()
	 * @generated
	 * @ordered
	 */
	protected Timestamp time = TIME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransformationExecutionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.TRANSFORMATION_EXECUTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<TransformationConfiguration> getConfigurations() {
		if (configurations == null) {
			configurations = new EObjectContainmentEList<TransformationConfiguration>(TransformationConfiguration.class, this, MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS);
		}
		return configurations;
	}
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Timestamp getTime() {
		return time;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTime(Timestamp newTime) {
		Timestamp oldTime = time;
		time = newTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_EXECUTION__TIME, oldTime, time));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS:
				return ((InternalEList<?>)getConfigurations()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void addConfiguration(TransformationConfiguration conf) {
		configurations.add(conf);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS:
				return getConfigurations();
			case MgMPackage.TRANSFORMATION_EXECUTION__TIME:
				return getTime();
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
			case MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS:
				getConfigurations().clear();
				getConfigurations().addAll((Collection<? extends TransformationConfiguration>)newValue);
				return;
			case MgMPackage.TRANSFORMATION_EXECUTION__TIME:
				setTime((Timestamp)newValue);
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
			case MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS:
				getConfigurations().clear();
				return;
			case MgMPackage.TRANSFORMATION_EXECUTION__TIME:
				setTime(TIME_EDEFAULT);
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
			case MgMPackage.TRANSFORMATION_EXECUTION__CONFIGURATIONS:
				return configurations != null && !configurations.isEmpty();
			case MgMPackage.TRANSFORMATION_EXECUTION__TIME:
				return TIME_EDEFAULT == null ? time != null : !TIME_EDEFAULT.equals(time);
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
		result.append(" (time: ");
		result.append(time);
		result.append(')');
		return result.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public String toDebugString() {
		Transformation t = configurations.get(0).getInout().getTransformation();
		
		StringBuffer result = new StringBuffer();
		// Print transformation
		result.append("<T>");
		result.append(t.getOrigin().toDebugString());
		result.append(t.getName());
		result.append(t.isExists() ? "" : "*");
		result.append(" [");
		result.append(t.getMetadata());
		result.append("]");
		result.append(" <");
		result.append(t.getConformsTo().getName());
		result.append("> // <");
		result.append(t.getUri().toString());
		result.append("> :\n");
		
		// Print configuration
		for (TransformationConfiguration c : configurations) {
			result.append(" => ");
			result.append(c);
			result.append("\n");
		}
		
		return result.toString();
	}

} //TransformationExecutionImpl
