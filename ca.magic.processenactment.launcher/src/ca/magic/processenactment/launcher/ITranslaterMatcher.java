/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher;

import ca.magic.processenactment.MgM.ProcessModel;

/**
 * Interface for a translater matcher. Allows to derminer what translater can be
 * used for some process models.
 */
public interface ITranslaterMatcher {
	boolean match(ProcessModel pm);
}
