/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package promota.processenactment.enacter;

import promota.processenactment.enacter.errors.EnactmentException;
import promota.processenactment.schedule.Schedule;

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
