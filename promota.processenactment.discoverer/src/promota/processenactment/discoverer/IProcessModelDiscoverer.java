/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.weave.IWeaver;

/**
 * Specific interface for defining a special type of discoverer that can read a process model
 * (and yields a weave model)
 */
public interface IProcessModelDiscoverer extends IDiscoverer {
	/**
	 * Get the corresponding process model discovered by this object.
	 * @return the process model
	 */
	ProcessModel getResource();
	
	/**
	 * Get the weave object generated when discovering the process model.
	 * @return the weave object
	 */
	IWeaver getWeave();
}
