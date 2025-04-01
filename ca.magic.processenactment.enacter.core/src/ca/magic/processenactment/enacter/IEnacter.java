/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter;

import ca.magic.processenactment.enacter.errors.EnactmentException;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Interface for an enacter.
 */
public interface IEnacter {
	/**
	 * Enact the given schedule.
	 * @param schedule schedule to enact
	 * @throws EnactmentException
	 */
	void enact(Schedule schedule) throws EnactmentException;
}
