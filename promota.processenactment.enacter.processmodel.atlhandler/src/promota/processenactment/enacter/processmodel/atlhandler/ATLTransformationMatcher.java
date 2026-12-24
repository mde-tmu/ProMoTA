/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.atlhandler;

import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import ca.magic.processenactment.loaders.atl.ATLTransformationLoader;

/**
 * IResourceMatcher implementation for matching ATL transformations.
 */
public class ATLTransformationMatcher implements IResourceMatcher {
	/**
	 * Determine if the associated handler is applicable to the given resource.
	 * @param resource resource to test
	 * @return true if the associated handler is applicable to the given resource
	 */
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model))
			return false;
		return ((Model)resource).getConformsTo().getName().equals(ATLTransformationLoader.ATL_METAMODEL_NAME);
	}

}
