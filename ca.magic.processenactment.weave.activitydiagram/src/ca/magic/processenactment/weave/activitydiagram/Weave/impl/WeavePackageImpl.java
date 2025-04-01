/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.MgM.MgMPackage;

import ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeaveFactory;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.eclipse.uml2.uml.UMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class WeavePackageImpl extends EPackageImpl implements WeavePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass mgMMappingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass elementMappingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actionMappingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass objectNodeMappingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass inOutMappingEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private WeavePackageImpl() {
		super(eNS_URI, WeaveFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 * 
	 * <p>This method is used to initialize {@link WeavePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static WeavePackage init() {
		if (isInited) return (WeavePackage)EPackage.Registry.INSTANCE.getEPackage(WeavePackage.eNS_URI);

		// Obtain or create and register package
		WeavePackageImpl theWeavePackage = (WeavePackageImpl)(EPackage.Registry.INSTANCE.get(eNS_URI) instanceof WeavePackageImpl ? EPackage.Registry.INSTANCE.get(eNS_URI) : new WeavePackageImpl());

		isInited = true;

		// Initialize simple dependencies
		MgMPackage.eINSTANCE.eClass();
		UMLPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theWeavePackage.createPackageContents();

		// Initialize created meta-data
		theWeavePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theWeavePackage.freeze();

  
		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(WeavePackage.eNS_URI, theWeavePackage);
		return theWeavePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getMgMMapping() {
		return mgMMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMgMMapping_Megamodel() {
		return (EReference)mgMMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMgMMapping_Activity() {
		return (EReference)mgMMappingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMgMMapping_Mappings() {
		return (EReference)mgMMappingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getElementMapping() {
		return elementMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getElementMapping_Megamodel() {
		return (EReference)elementMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActionMapping() {
		return actionMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActionMapping_Transformation() {
		return (EReference)actionMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActionMapping_Action() {
		return (EReference)actionMappingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActionMapping_Inouts() {
		return (EReference)actionMappingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getObjectNodeMapping() {
		return objectNodeMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getObjectNodeMapping_Model() {
		return (EReference)objectNodeMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getObjectNodeMapping_Metamodel() {
		return (EReference)objectNodeMappingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getObjectNodeMapping_Profiles() {
		return (EReference)objectNodeMappingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getObjectNodeMapping_Source() {
		return (EReference)objectNodeMappingEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getObjectNodeMapping_Targets() {
		return (EReference)objectNodeMappingEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getInOutMapping() {
		return inOutMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getInOutMapping_Transformation() {
		return (EReference)inOutMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getInOutMapping_Inout() {
		return (EReference)inOutMappingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getInOutMapping_Mapping() {
		return (EReference)inOutMappingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeaveFactory getWeaveFactory() {
		return (WeaveFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		mgMMappingEClass = createEClass(MG_MMAPPING);
		createEReference(mgMMappingEClass, MG_MMAPPING__MEGAMODEL);
		createEReference(mgMMappingEClass, MG_MMAPPING__ACTIVITY);
		createEReference(mgMMappingEClass, MG_MMAPPING__MAPPINGS);

		elementMappingEClass = createEClass(ELEMENT_MAPPING);
		createEReference(elementMappingEClass, ELEMENT_MAPPING__MEGAMODEL);

		actionMappingEClass = createEClass(ACTION_MAPPING);
		createEReference(actionMappingEClass, ACTION_MAPPING__TRANSFORMATION);
		createEReference(actionMappingEClass, ACTION_MAPPING__ACTION);
		createEReference(actionMappingEClass, ACTION_MAPPING__INOUTS);

		objectNodeMappingEClass = createEClass(OBJECT_NODE_MAPPING);
		createEReference(objectNodeMappingEClass, OBJECT_NODE_MAPPING__MODEL);
		createEReference(objectNodeMappingEClass, OBJECT_NODE_MAPPING__METAMODEL);
		createEReference(objectNodeMappingEClass, OBJECT_NODE_MAPPING__PROFILES);
		createEReference(objectNodeMappingEClass, OBJECT_NODE_MAPPING__SOURCE);
		createEReference(objectNodeMappingEClass, OBJECT_NODE_MAPPING__TARGETS);

		inOutMappingEClass = createEClass(IN_OUT_MAPPING);
		createEReference(inOutMappingEClass, IN_OUT_MAPPING__TRANSFORMATION);
		createEReference(inOutMappingEClass, IN_OUT_MAPPING__INOUT);
		createEReference(inOutMappingEClass, IN_OUT_MAPPING__MAPPING);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		MgMPackage theMgMPackage = (MgMPackage)EPackage.Registry.INSTANCE.getEPackage(MgMPackage.eNS_URI);
		UMLPackage theUMLPackage = (UMLPackage)EPackage.Registry.INSTANCE.getEPackage(UMLPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		actionMappingEClass.getESuperTypes().add(this.getElementMapping());
		objectNodeMappingEClass.getESuperTypes().add(this.getElementMapping());
		inOutMappingEClass.getESuperTypes().add(this.getElementMapping());

		// Initialize classes, features, and operations; add parameters
		initEClass(mgMMappingEClass, MgMMapping.class, "MgMMapping", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMgMMapping_Megamodel(), theMgMPackage.getMegaModel(), null, "megamodel", null, 0, 1, MgMMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMgMMapping_Activity(), theUMLPackage.getActivity(), null, "activity", null, 0, 1, MgMMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMgMMapping_Mappings(), this.getElementMapping(), this.getElementMapping_Megamodel(), "mappings", null, 0, -1, MgMMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(elementMappingEClass, ElementMapping.class, "ElementMapping", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getElementMapping_Megamodel(), this.getMgMMapping(), this.getMgMMapping_Mappings(), "megamodel", null, 1, 1, ElementMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(actionMappingEClass, ActionMapping.class, "ActionMapping", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActionMapping_Transformation(), theMgMPackage.getTransformation(), null, "transformation", null, 0, 1, ActionMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getActionMapping_Action(), theUMLPackage.getOpaqueAction(), null, "action", null, 0, 1, ActionMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getActionMapping_Inouts(), this.getInOutMapping(), this.getInOutMapping_Transformation(), "inouts", null, 0, -1, ActionMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(objectNodeMappingEClass, ObjectNodeMapping.class, "ObjectNodeMapping", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getObjectNodeMapping_Model(), theMgMPackage.getModel(), null, "model", null, 0, 1, ObjectNodeMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getObjectNodeMapping_Metamodel(), theMgMPackage.getMetaModel(), null, "metamodel", null, 0, 1, ObjectNodeMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getObjectNodeMapping_Profiles(), theMgMPackage.getProfile(), null, "profiles", null, 0, -1, ObjectNodeMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getObjectNodeMapping_Source(), theUMLPackage.getObjectNode(), null, "source", null, 0, 1, ObjectNodeMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getObjectNodeMapping_Targets(), theUMLPackage.getObjectNode(), null, "targets", null, 0, -1, ObjectNodeMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(inOutMappingEClass, InOutMapping.class, "InOutMapping", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getInOutMapping_Transformation(), this.getActionMapping(), this.getActionMapping_Inouts(), "transformation", null, 0, 1, InOutMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getInOutMapping_Inout(), theMgMPackage.getTransformationInOut(), null, "inout", null, 0, 1, InOutMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getInOutMapping_Mapping(), this.getObjectNodeMapping(), null, "mapping", null, 0, 1, InOutMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);
	}

} //WeavePackageImpl
