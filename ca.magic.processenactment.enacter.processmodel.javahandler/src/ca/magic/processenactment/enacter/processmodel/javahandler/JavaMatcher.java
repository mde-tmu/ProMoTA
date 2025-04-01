package ca.magic.processenactment.enacter.processmodel.javahandler;

import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.processmodel.handlers.IResourceMatcher;
import ca.magic.processenactment.loaders.java.JavaLoader;


public class JavaMatcher implements IResourceMatcher {

	
	@Override
	public boolean applicable(Resource resource) {
		if (!(resource instanceof Model))
			return false;
		return ((Model)resource).getConformsTo().getName().equals(JavaLoader.JAVA_METAMODEL_NAME);
	}
}
