/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package promota.processenactment.enacter.processmodel.atlhandler;

import promota.processenactment.MgM.Model;
import promota.processenactment.MgM.Resource;
import promota.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import promota.processenactment.loaders.atl.ATLTransformationLoader;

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
