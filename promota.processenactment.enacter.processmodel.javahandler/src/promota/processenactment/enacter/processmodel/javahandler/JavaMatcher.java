package promota.processenactment.enacter.processmodel.javahandler;

import promota.processenactment.MgM.Model;
import promota.processenactment.MgM.Resource;
import promota.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import promota.processenactment.loaders.java.JavaLoader;


public class JavaMatcher implements IResourceMatcher {

	
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model))
			return false;
		return ((Model)resource).getConformsTo().getName().equals(JavaLoader.JAVA_METAMODEL_NAME);
	}
}
