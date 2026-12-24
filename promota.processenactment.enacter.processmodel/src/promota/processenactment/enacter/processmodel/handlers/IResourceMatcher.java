/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import ca.magic.processenactment.MgM.Resource;

/**
 * Interface of a matcher associated with a handler to determine when it should be
 * used.
 * When reading the process model, the translation algorithm will try to guess which handler
 * to use for each action (e.g.: ATL transformation handler? Java execution?), using this
 * matcher class.
 */
public interface IResourceMatcher {
	/**
	 * Determine if the associated handler is applicable to the given resource.
	 * @param resource resource to test
	 * @return true if the associated handler is applicable to the given resource
	 */
	boolean applicable(Resource resource);
}
