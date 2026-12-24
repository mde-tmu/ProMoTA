package ca.magic.processenactment.enacter.processmodel.acceleohandler;

import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import ca.magic.processenactment.loaders.acceleo.AcceleoTransformationLoader;

public class AcceleoTransformationMatcher implements IResourceMatcher {
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model)) {
			return false;
		}
		
		return ((Model)resource).getConformsTo().getName().equals(AcceleoTransformationLoader.ACCELEO_METAMODEL_NAME);
	}
}