/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package promota.processenactment.launcher;

import org.eclipse.core.runtime.IProgressMonitor;

import promota.processenactment.MgM.MgMManager;
import promota.processenactment.MgM.ProcessModel;
import promota.processenactment.enacter.processmodel.handlers.ProcessModelHandlerFactory;
import promota.processenactment.schedule.Schedule;

/**
 * Interface of a translater, ie: the process that transforms a process model into a Schedule.
 */
public interface ITranslater {
	/**
	 * Initialize the translation process.
	 * @param handlerFactory handler factory that will be used to configure the actions in the schedule
	 * @param processmodel source process model
	 * @throws TranslationException
	 */
	void initialize(MgMManager manager, ProcessModelHandlerFactory handlerFactory, ProcessModel processmodel) throws TranslationException;
	
	/**
	 * Translate the process model given in initialize() to a schedule.
	 * @param monitor progress monitor to notify the user of the advancement
	 * @throws TranslationException
	 */
	void translate(IProgressMonitor monitor) throws TranslationException;
	
	/**
	 * Result of the translation
	 * @return the result (null before translate)
	 */
	Schedule result();
}
