/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.util;

import ca.magic.processenactment.weave.activitydiagram.Weave.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage
 * @generated
 */
public class WeaveAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static WeavePackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeaveAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = WeavePackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeaveSwitch<Adapter> modelSwitch =
		new WeaveSwitch<Adapter>() {
			@Override
			public Adapter caseMgMMapping(MgMMapping object) {
				return createMgMMappingAdapter();
			}
			@Override
			public Adapter caseElementMapping(ElementMapping object) {
				return createElementMappingAdapter();
			}
			@Override
			public Adapter caseActionMapping(ActionMapping object) {
				return createActionMappingAdapter();
			}
			@Override
			public Adapter caseObjectNodeMapping(ObjectNodeMapping object) {
				return createObjectNodeMappingAdapter();
			}
			@Override
			public Adapter caseInOutMapping(InOutMapping object) {
				return createInOutMappingAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping <em>Mg MMapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping
	 * @generated
	 */
	public Adapter createMgMMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping <em>Element Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping
	 * @generated
	 */
	public Adapter createElementMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping <em>Action Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping
	 * @generated
	 */
	public Adapter createActionMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping <em>Object Node Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping
	 * @generated
	 */
	public Adapter createObjectNodeMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping <em>In Out Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping
	 * @generated
	 */
	public Adapter createInOutMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //WeaveAdapterFactory
