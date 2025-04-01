/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.translator.activity;

import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.launcher.ITranslaterMatcher;

/**
 * ITranslaterMatcher implementation that goes with the ActivityDiagramTransaltor.
 * Such translator is usable whenever the process model is a UML file.
 * 
 * TODO: may need a more thorough validating.
 */
public class ActivityDiagramMatcher implements ITranslaterMatcher {

	/**
	 * Test if the given process model can be read by the associated translater.
	 * @param pm the process model to test
	 * @return true iff the pm can be matched
	 */
	//@Override
	public boolean match(ProcessModel pm) {
		URI uri = pm.getUri();
		return "uml".equals(uri.fileExtension());
	}

}
