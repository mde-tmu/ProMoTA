/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.util;

import ca.magic.processenactment.MgM.*;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;
import org.eclipse.emf.common.util.URI;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see ca.magic.processenactment.MgM.MgMPackage
 * @generated
 */
public class MgMValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final MgMValidator INSTANCE = new MgMValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "ca.magic.processenactment.MgM";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MgMValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return MgMPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case MgMPackage.ORIGIN:
				return validateOrigin((Origin)value, diagnostics, context);
			case MgMPackage.UNKNOWN:
				return validateUnknown((Unknown)value, diagnostics, context);
			case MgMPackage.USER_PROVIDED:
				return validateUserProvided((UserProvided)value, diagnostics, context);
			case MgMPackage.DERIVED:
				return validateDerived((Derived)value, diagnostics, context);
			case MgMPackage.TRANSFORMATION_RESULT:
				return validateTransformationResult((TransformationResult)value, diagnostics, context);
			case MgMPackage.DISCOVERED:
				return validateDiscovered((Discovered)value, diagnostics, context);
			case MgMPackage.RESOURCE:
				return validateResource((Resource)value, diagnostics, context);
			case MgMPackage.META_DATA:
				return validateMetaData((MetaData)value, diagnostics, context);
			case MgMPackage.MEGA_MODEL:
				return validateMegaModel((MegaModel)value, diagnostics, context);
			case MgMPackage.HISTORY:
				return validateHistory((History)value, diagnostics, context);
			case MgMPackage.TRANSFORMATION:
				return validateTransformation((Transformation)value, diagnostics, context);
			case MgMPackage.MODEL:
				return validateModel((Model)value, diagnostics, context);
			case MgMPackage.UML_MODEL:
				return validateUMLModel((UMLModel)value, diagnostics, context);
			case MgMPackage.META_MODEL:
				return validateMetaModel((MetaModel)value, diagnostics, context);
			case MgMPackage.PROFILE:
				return validateProfile((Profile)value, diagnostics, context);
			case MgMPackage.PROCESS_MODEL:
				return validateProcessModel((ProcessModel)value, diagnostics, context);
			case MgMPackage.WEAVING_MODEL:
				return validateWeavingModel((WeavingModel)value, diagnostics, context);
			case MgMPackage.TRANSFORMATION_IN_OUT:
				return validateTransformationInOut((TransformationInOut)value, diagnostics, context);
			case MgMPackage.TRANSFORMATION_CONFIGURATION:
				return validateTransformationConfiguration((TransformationConfiguration)value, diagnostics, context);
			case MgMPackage.TRANSFORMATION_EXECUTION:
				return validateTransformationExecution((TransformationExecution)value, diagnostics, context);
			case MgMPackage.DIRECTION:
				return validateDirection((Direction)value, diagnostics, context);
			case MgMPackage.URI:
				return validateURI((URI)value, diagnostics, context);
			case MgMPackage.TIMESTAMP:
				return validateTimestamp((Timestamp)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOrigin(Origin origin, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(origin, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUnknown(Unknown unknown, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(unknown, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserProvided(UserProvided userProvided, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(userProvided, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDerived(Derived derived, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(derived, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(transformationResult, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationResult_CoherentTransformation(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationResult_CoherentExecution(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationResult_ConfigurationIsInExecution(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationResult_ExecutionIsInTransformationTrace(transformationResult, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationResult_IsAnOutput(transformationResult, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the CoherentTransformation constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_RESULT__COHERENT_TRANSFORMATION__EEXPRESSION = "\n" +
		"\t\t\tself.transformation = self.configuration.inout.transformation\n" +
		"\t\t";

	/**
	 * Validates the CoherentTransformation constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult_CoherentTransformation(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_RESULT,
				 transformationResult,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "CoherentTransformation",
				 TRANSFORMATION_RESULT__COHERENT_TRANSFORMATION__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the CoherentExecution constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_RESULT__COHERENT_EXECUTION__EEXPRESSION = "\n" +
		"\t\t\tself.execution.configurations->collect(inout.transformation)\n" +
		"\t\t\t\t->forAll(t | t = self.transformation)\n" +
		"\t\t";

	/**
	 * Validates the CoherentExecution constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult_CoherentExecution(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_RESULT,
				 transformationResult,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "CoherentExecution",
				 TRANSFORMATION_RESULT__COHERENT_EXECUTION__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the ConfigurationIsInExecution constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_RESULT__CONFIGURATION_IS_IN_EXECUTION__EEXPRESSION = "\n" +
		"\t\t\tself.execution.configurations->includes(self.configuration)\n" +
		"\t\t";

	/**
	 * Validates the ConfigurationIsInExecution constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult_ConfigurationIsInExecution(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_RESULT,
				 transformationResult,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "ConfigurationIsInExecution",
				 TRANSFORMATION_RESULT__CONFIGURATION_IS_IN_EXECUTION__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the ExecutionIsInTransformationTrace constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_RESULT__EXECUTION_IS_IN_TRANSFORMATION_TRACE__EEXPRESSION = "\n" +
		"\t\t\tself.transformation.trace->includes(self.execution)\n" +
		"\t\t";

	/**
	 * Validates the ExecutionIsInTransformationTrace constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult_ExecutionIsInTransformationTrace(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_RESULT,
				 transformationResult,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "ExecutionIsInTransformationTrace",
				 TRANSFORMATION_RESULT__EXECUTION_IS_IN_TRANSFORMATION_TRACE__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the IsAnOutput constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_RESULT__IS_AN_OUTPUT__EEXPRESSION = "\n" +
		"\t\t\tself.configuration.inout.direction = Direction::OUT\n" +
		"\t\t";

	/**
	 * Validates the IsAnOutput constraint of '<em>Transformation Result</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationResult_IsAnOutput(TransformationResult transformationResult, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_RESULT,
				 transformationResult,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "IsAnOutput",
				 TRANSFORMATION_RESULT__IS_AN_OUTPUT__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDiscovered(Discovered discovered, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(discovered, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResource(Resource resource, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(resource, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMetaData(MetaData metaData, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(metaData, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMegaModel(MegaModel megaModel, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(megaModel, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateHistory(History history, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(history, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformation(Transformation transformation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(transformation, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformation_HomogeneousExecution(transformation, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformation_HomogemeousConfiguration(transformation, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the HomogeneousExecution constraint of '<em>Transformation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION__HOMOGENEOUS_EXECUTION__EEXPRESSION = "\n" +
		"\t\t\tself.trace->forAll(e | e.configurations->forAll(c | c.inout.transformation = self))\n" +
		"\t\t";

	/**
	 * Validates the HomogeneousExecution constraint of '<em>Transformation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformation_HomogeneousExecution(Transformation transformation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION,
				 transformation,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "HomogeneousExecution",
				 TRANSFORMATION__HOMOGENEOUS_EXECUTION__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the HomogemeousConfiguration constraint of '<em>Transformation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION__HOMOGEMEOUS_CONFIGURATION__EEXPRESSION = "\n" +
		"\t\t\tself.trace->forAll(te | te.configurations->collect(c | c.inout)->asSet() = self.inouts->asSet())\n" +
		"\t\t";

	/**
	 * Validates the HomogemeousConfiguration constraint of '<em>Transformation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformation_HomogemeousConfiguration(Transformation transformation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION,
				 transformation,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "HomogemeousConfiguration",
				 TRANSFORMATION__HOMOGEMEOUS_CONFIGURATION__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateModel(Model model, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(model, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUMLModel(UMLModel umlModel, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(umlModel, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMetaModel(MetaModel metaModel, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(metaModel, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProfile(Profile profile, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(profile, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessModel(ProcessModel processModel, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(processModel, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateWeavingModel(WeavingModel weavingModel, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(weavingModel, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationInOut(TransformationInOut transformationInOut, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(transformationInOut, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationConfiguration(TransformationConfiguration transformationConfiguration, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(transformationConfiguration, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationConfiguration_CoherantConformance(transformationConfiguration, diagnostics, context);
		if (result || diagnostics != null) result &= validateTransformationConfiguration_EveryOutIsATransformationResult(transformationConfiguration, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the CoherantConformance constraint of '<em>Transformation Configuration</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_CONFIGURATION__COHERANT_CONFORMANCE__EEXPRESSION = "\n" +
		"\t\t\tmodel.conformsTo->includes(inout.metamodel)\n" +
		"\t\t";

	/**
	 * Validates the CoherantConformance constraint of '<em>Transformation Configuration</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationConfiguration_CoherantConformance(TransformationConfiguration transformationConfiguration, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_CONFIGURATION,
				 transformationConfiguration,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "CoherantConformance",
				 TRANSFORMATION_CONFIGURATION__COHERANT_CONFORMANCE__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * The cached validation expression for the EveryOutIsATransformationResult constraint of '<em>Transformation Configuration</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String TRANSFORMATION_CONFIGURATION__EVERY_OUT_IS_ATRANSFORMATION_RESULT__EEXPRESSION = "\n" +
		"\t\t\tinout.direction = Direction::OUT implies model.origin.oclIsKindOf(TransformationResult)\n" +
		"\t\t";

	/**
	 * Validates the EveryOutIsATransformationResult constraint of '<em>Transformation Configuration</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationConfiguration_EveryOutIsATransformationResult(TransformationConfiguration transformationConfiguration, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return
			validate
				(MgMPackage.Literals.TRANSFORMATION_CONFIGURATION,
				 transformationConfiguration,
				 diagnostics,
				 context,
				 "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
				 "EveryOutIsATransformationResult",
				 TRANSFORMATION_CONFIGURATION__EVERY_OUT_IS_ATRANSFORMATION_RESULT__EEXPRESSION,
				 Diagnostic.ERROR,
				 DIAGNOSTIC_SOURCE,
				 0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransformationExecution(TransformationExecution transformationExecution, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(transformationExecution, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDirection(Direction direction, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateURI(URI uri, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTimestamp(Timestamp timestamp, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //MgMValidator
