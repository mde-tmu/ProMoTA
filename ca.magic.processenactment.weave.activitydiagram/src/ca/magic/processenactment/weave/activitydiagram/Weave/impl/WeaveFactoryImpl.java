/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.weave.activitydiagram.Weave.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class WeaveFactoryImpl extends EFactoryImpl implements WeaveFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static WeaveFactory init() {
		try {
			WeaveFactory theWeaveFactory = (WeaveFactory)EPackage.Registry.INSTANCE.getEFactory(WeavePackage.eNS_URI);
			if (theWeaveFactory != null) {
				return theWeaveFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new WeaveFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeaveFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case WeavePackage.MG_MMAPPING: return createMgMMapping();
			case WeavePackage.ACTION_MAPPING: return createActionMapping();
			case WeavePackage.OBJECT_NODE_MAPPING: return createObjectNodeMapping();
			case WeavePackage.IN_OUT_MAPPING: return createInOutMapping();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MgMMapping createMgMMapping() {
		MgMMappingImpl mgMMapping = new MgMMappingImpl();
		return mgMMapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ActionMapping createActionMapping() {
		ActionMappingImpl actionMapping = new ActionMappingImpl();
		return actionMapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ObjectNodeMapping createObjectNodeMapping() {
		ObjectNodeMappingImpl objectNodeMapping = new ObjectNodeMappingImpl();
		return objectNodeMapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public InOutMapping createInOutMapping() {
		InOutMappingImpl inOutMapping = new InOutMappingImpl();
		return inOutMapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeavePackage getWeavePackage() {
		return (WeavePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static WeavePackage getPackage() {
		return WeavePackage.eINSTANCE;
	}

} //WeaveFactoryImpl
