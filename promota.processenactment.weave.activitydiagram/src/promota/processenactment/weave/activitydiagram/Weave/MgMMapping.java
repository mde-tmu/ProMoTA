/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package promota.processenactment.weave.activitydiagram.Weave;

import promota.processenactment.MgM.MegaModel;
import promota.processenactment.MgM.MetaModel;
import promota.processenactment.MgM.Model;
import promota.processenactment.MgM.Profile;
import promota.processenactment.MgM.Transformation;
import promota.processenactment.MgM.TransformationInOut;
import promota.processenactment.weave.IWeaver;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.uml2.uml.Activity;
import org.eclipse.uml2.uml.ObjectNode;
import org.eclipse.uml2.uml.OpaqueAction;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Mg MMapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link promota.processenactment.weave.activitydiagram.Weave.MgMMapping#getMegamodel <em>Megamodel</em>}</li>
 *   <li>{@link promota.processenactment.weave.activitydiagram.Weave.MgMMapping#getActivity <em>Activity</em>}</li>
 *   <li>{@link promota.processenactment.weave.activitydiagram.Weave.MgMMapping#getMappings <em>Mappings</em>}</li>
 * </ul>
 *
 * @see promota.processenactment.weave.activitydiagram.Weave.WeavePackage#getMgMMapping()
 * @model
 * @generated
 */
public interface MgMMapping extends EObject, IWeaver {
	/**
	 * Returns the value of the '<em><b>Megamodel</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Megamodel</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Megamodel</em>' reference.
	 * @see #setMegamodel(MegaModel)
	 * @see promota.processenactment.weave.activitydiagram.Weave.WeavePackage#getMgMMapping_Megamodel()
	 * @model
	 * @generated
	 */
	MegaModel getMegamodel();

	/**
	 * Sets the value of the '{@link promota.processenactment.weave.activitydiagram.Weave.MgMMapping#getMegamodel <em>Megamodel</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Megamodel</em>' reference.
	 * @see #getMegamodel()
	 * @generated
	 */
	void setMegamodel(MegaModel value);

	/**
	 * Returns the value of the '<em><b>Activity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Activity</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activity</em>' reference.
	 * @see #setActivity(Activity)
	 * @see promota.processenactment.weave.activitydiagram.Weave.WeavePackage#getMgMMapping_Activity()
	 * @model
	 * @generated
	 */
	Activity getActivity();

	/**
	 * Sets the value of the '{@link promota.processenactment.weave.activitydiagram.Weave.MgMMapping#getActivity <em>Activity</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Activity</em>' reference.
	 * @see #getActivity()
	 * @generated
	 */
	void setActivity(Activity value);

	/**
	 * Returns the value of the '<em><b>Mappings</b></em>' containment reference list.
	 * The list contents are of type {@link promota.processenactment.weave.activitydiagram.Weave.ElementMapping}.
	 * It is bidirectional and its opposite is '{@link promota.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Mappings</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mappings</em>' containment reference list.
	 * @see promota.processenactment.weave.activitydiagram.Weave.WeavePackage#getMgMMapping_Mappings()
	 * @see promota.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel
	 * @model opposite="megamodel" containment="true"
	 * @generated
	 */
	EList<ElementMapping> getMappings();
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public static MgMMapping make(MegaModel mgm, Activity act) {
		MgMMapping mapping = WeaveFactory.eINSTANCE.createMgMMapping();
		mapping.setMegamodel(mgm);
		mapping.setActivity(act);
		return mapping;
	}
	
	/**
	 * @generated NOT
	 */
	ActionMapping appendMapping(Transformation transformation, OpaqueAction action);
	
	/**
	 * @generated NOT
	 */
	ObjectNodeMapping appendMapping(ObjectNode source, Collection<ObjectNode> targets, Model model, MetaModel metamodel, Profile...profiles);
	
	/**
	 * @generate NOT
	 */
	InOutMapping appendMapping(ActionMapping transformation, ObjectNodeMapping objectnode, TransformationInOut inout);
	
	/**
	 * @param collection
	 * @param element
	 * @return
	 * @generated NOT
	 */
	public static boolean contains(Collection<ObjectNode> collection, EObject element) {
		for (EObject elt : collection) {
			if (EcoreUtil.equals(element, elt))
				return true;
		}
		return false;
	}

} // MgMMapping
