/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

import org.eclipse.core.commands.ExecutionEvent;

/**
 * Matcher interface. Can be implemented by the user and provided through an extension point
 * at the same time than the discoverer to specify when the discoverer is relevant.
 * 
 * Typically, a discoverer specialized in Epsilon transformation should only be proposed to
 * the user when she is actually selecting an Epsilon transformation file; this filtering
 * is done based on the implementation of this class provided with the discoverer through
 * the extension point.
 */
public interface IDiscovererMatcher {
	/**
	 * Determine if the corresponding discoverer is relevant for the given resource.
	 * @param resource what to test, under the form of an execution event (basically, a selection)
	 * @return true if the event can be handled by the corresponding discoverer
	 * @see org.eclipse.core.commands.ExecutionEvent
	 */
	boolean match(ExecutionEvent resource);
}
