package promota.processenactment.enacter.processmodel.acceleohandler;

import promota.processenactment.MgM.Model;
import promota.processenactment.MgM.Resource;
import promota.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import promota.processenactment.loaders.acceleo.AcceleoTransformationLoader;

public class AcceleoTransformationMatcher implements IResourceMatcher {
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model)) {
			return false;
		}
		
		return ((Model)resource).getConformsTo().getName().equals(AcceleoTransformationLoader.ACCELEO_METAMODEL_NAME);
	}
}