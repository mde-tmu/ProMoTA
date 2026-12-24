package promota.processenactment.process.handler;

import promota.processenactment.MgM.Model;
import promota.processenactment.MgM.Resource;
import promota.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import promota.processenactment.process.loader.ProcessLoader;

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
