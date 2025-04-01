/**
 */
package ca.magic.processenactment.process.impl;

import ca.magic.processenactment.process.Direction;
import ca.magic.processenactment.process.ModelValue;
import ca.magic.processenactment.process.ProcessPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.URI;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model Value</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.process.impl.ModelValueImpl#getModelReference <em>Model Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.impl.ModelValueImpl#getModel <em>Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.impl.ModelValueImpl#getMetaModelReference <em>Meta Model Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.impl.ModelValueImpl#getMetaModel <em>Meta Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.process.impl.ModelValueImpl#getDirection <em>Direction</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelValueImpl extends ValueImpl implements ModelValue {
	/**
	 * The default value of the '{@link #getModelReference() <em>Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModelReference()
	 * @generated
	 * @ordered
	 */
	protected static final String MODEL_REFERENCE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getModelReference() <em>Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModelReference()
	 * @generated
	 * @ordered
	 */
	protected String modelReference = MODEL_REFERENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getModel() <em>Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModel()
	 * @generated
	 * @ordered
	 */
	protected static final URI MODEL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getModel() <em>Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModel()
	 * @generated
	 * @ordered
	 */
	protected URI model = MODEL_EDEFAULT;

	/**
	 * The default value of the '{@link #getMetaModelReference() <em>Meta Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetaModelReference()
	 * @generated
	 * @ordered
	 */
	protected static final String META_MODEL_REFERENCE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMetaModelReference() <em>Meta Model Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetaModelReference()
	 * @generated
	 * @ordered
	 */
	protected String metaModelReference = META_MODEL_REFERENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMetaModel() <em>Meta Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetaModel()
	 * @generated
	 * @ordered
	 */
	protected static final URI META_MODEL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMetaModel() <em>Meta Model</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetaModel()
	 * @generated
	 * @ordered
	 */
	protected URI metaModel = META_MODEL_EDEFAULT;

	/**
	 * The default value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected static final Direction DIRECTION_EDEFAULT = Direction.INPUT;

	/**
	 * The cached value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected Direction direction = DIRECTION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelValueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ProcessPackage.Literals.MODEL_VALUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getModelReference() {
		return modelReference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setModelReference(String newModelReference) {
		String oldModelReference = modelReference;
		modelReference = newModelReference;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ProcessPackage.MODEL_VALUE__MODEL_REFERENCE, oldModelReference, modelReference));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public URI getModel() {
		return model;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setModel(URI newModel) {
		URI oldModel = model;
		model = newModel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ProcessPackage.MODEL_VALUE__MODEL, oldModel, model));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMetaModelReference() {
		return metaModelReference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMetaModelReference(String newMetaModelReference) {
		String oldMetaModelReference = metaModelReference;
		metaModelReference = newMetaModelReference;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ProcessPackage.MODEL_VALUE__META_MODEL_REFERENCE, oldMetaModelReference, metaModelReference));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public URI getMetaModel() {
		return metaModel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMetaModel(URI newMetaModel) {
		URI oldMetaModel = metaModel;
		metaModel = newMetaModel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ProcessPackage.MODEL_VALUE__META_MODEL, oldMetaModel, metaModel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Direction getDirection() {
		return direction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDirection(Direction newDirection) {
		Direction oldDirection = direction;
		direction = newDirection == null ? DIRECTION_EDEFAULT : newDirection;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ProcessPackage.MODEL_VALUE__DIRECTION, oldDirection, direction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ProcessPackage.MODEL_VALUE__MODEL_REFERENCE:
				return getModelReference();
			case ProcessPackage.MODEL_VALUE__MODEL:
				return getModel();
			case ProcessPackage.MODEL_VALUE__META_MODEL_REFERENCE:
				return getMetaModelReference();
			case ProcessPackage.MODEL_VALUE__META_MODEL:
				return getMetaModel();
			case ProcessPackage.MODEL_VALUE__DIRECTION:
				return getDirection();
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
			case ProcessPackage.MODEL_VALUE__MODEL_REFERENCE:
				setModelReference((String)newValue);
				return;
			case ProcessPackage.MODEL_VALUE__MODEL:
				setModel((URI)newValue);
				return;
			case ProcessPackage.MODEL_VALUE__META_MODEL_REFERENCE:
				setMetaModelReference((String)newValue);
				return;
			case ProcessPackage.MODEL_VALUE__META_MODEL:
				setMetaModel((URI)newValue);
				return;
			case ProcessPackage.MODEL_VALUE__DIRECTION:
				setDirection((Direction)newValue);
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
			case ProcessPackage.MODEL_VALUE__MODEL_REFERENCE:
				setModelReference(MODEL_REFERENCE_EDEFAULT);
				return;
			case ProcessPackage.MODEL_VALUE__MODEL:
				setModel(MODEL_EDEFAULT);
				return;
			case ProcessPackage.MODEL_VALUE__META_MODEL_REFERENCE:
				setMetaModelReference(META_MODEL_REFERENCE_EDEFAULT);
				return;
			case ProcessPackage.MODEL_VALUE__META_MODEL:
				setMetaModel(META_MODEL_EDEFAULT);
				return;
			case ProcessPackage.MODEL_VALUE__DIRECTION:
				setDirection(DIRECTION_EDEFAULT);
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
			case ProcessPackage.MODEL_VALUE__MODEL_REFERENCE:
				return MODEL_REFERENCE_EDEFAULT == null ? modelReference != null : !MODEL_REFERENCE_EDEFAULT.equals(modelReference);
			case ProcessPackage.MODEL_VALUE__MODEL:
				return MODEL_EDEFAULT == null ? model != null : !MODEL_EDEFAULT.equals(model);
			case ProcessPackage.MODEL_VALUE__META_MODEL_REFERENCE:
				return META_MODEL_REFERENCE_EDEFAULT == null ? metaModelReference != null : !META_MODEL_REFERENCE_EDEFAULT.equals(metaModelReference);
			case ProcessPackage.MODEL_VALUE__META_MODEL:
				return META_MODEL_EDEFAULT == null ? metaModel != null : !META_MODEL_EDEFAULT.equals(metaModel);
			case ProcessPackage.MODEL_VALUE__DIRECTION:
				return direction != DIRECTION_EDEFAULT;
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
		result.append(" (modelReference: ");
		result.append(modelReference);
		result.append(", model: ");
		result.append(model);
		result.append(", metaModelReference: ");
		result.append(metaModelReference);
		result.append(", metaModel: ");
		result.append(metaModel);
		result.append(", direction: ");
		result.append(direction);
		result.append(')');
		return result.toString();
	}
	
	/**
	 * @generated NOT
	 */
	public String value() {
		if (this.getModel().isFile())
			return this.getModel().toFileString();
		else
			return this.getModel().toString();
	}

} //ModelValueImpl
