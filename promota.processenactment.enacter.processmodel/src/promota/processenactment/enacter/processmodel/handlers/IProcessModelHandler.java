/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import java.util.Map;

import org.eclipse.core.runtime.IProgressMonitor;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Resource;

public interface IProcessModelHandler {
	/**
	 * Initialize the handler with every information needed to be executed.
	 * This allows to carry on the initialization during the initialization phase of the enactment
	 * so that the execution is as smooth as possible.
	 * @param manager the megamodel (as a manager) from which resources are taken
	 * @param resource the main resource to enact (typically, a transformation)
	 * @param parameters parameters to enact the resource (content is implementation dependent)
	 * @throws Exception
	 */
	void initialize(MgMManager manager, Resource resource, Map<String,Object> parameters) throws Exception;
	
	/**
	 * Execute the handler (occur only if handler has been properly initialized).
	 * @param monitor progress monitor to notify the user
	 * @throws Exception
	 */
	void execute(IProgressMonitor monitor) throws Exception;
}
