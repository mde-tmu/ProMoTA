/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.weave;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import org.eclipse.emf.ecore.EObject;

import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.WeavingModel;

/**
 * Interface for defining a weaving model, used when discovering process models.
 */
public interface IWeaver {
	/**
	 * Get the corresponding megamodel.
	 * @return the megamodel
	 */
	MegaModel getMegamodel();
	
	/**
	 * Get the elements of the process model mapped to the given resource.
	 * @param rsc the resource
	 * @return the collection of elements mapped to the resource
	 */
	Collection<EObject> getFromResource(EObject rsc);
	
	/**
	 * Get the resources mapped to the given process model element.
	 * @param elt the element
	 * @return the collection of resources mapped to the element
	 */
	Collection<EObject> getFromElement(EObject elt);
	
	/**
	 * Ask the weave to register itself in the megamodel at the given base path
	 * (which only represent a directory).
	 * @param base the base path
	 * @return the registered resource under the form of a WeavingModel object
	 * @throws IOException if anything happen during the creation of the weave file
	 */
	WeavingModel autoRegisterAndSave(File base) throws IOException;
}
