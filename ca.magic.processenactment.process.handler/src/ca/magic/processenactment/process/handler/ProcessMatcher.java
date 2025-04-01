package ca.magic.processenactment.process.handler;

import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import ca.magic.processenactment.process.loader.ProcessLoader;

public class ProcessMatcher implements IResourceMatcher {

	/**
	 * Determine if the associated handler is applicable to the given resource.
	 * @param resource resource to test
	 * @return true if the associated handler is applicable to the given resource
	 */
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model))
			return false;
		return ((Model)resource).getConformsTo().getName().equals(ProcessLoader.PROCESS_METAMODEL_NAME);
	}
	
}
