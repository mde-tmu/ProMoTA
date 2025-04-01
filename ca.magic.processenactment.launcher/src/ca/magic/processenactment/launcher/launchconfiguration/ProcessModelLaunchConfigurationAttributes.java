/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.launchconfiguration;

/**
 * Attributes involved in the process enactment launch configuration.
 */
public class ProcessModelLaunchConfigurationAttributes {
	/**
	 * Prefix for every attribute.
	 */
	private static final String PREFIX = "ca.magic.processenactment.launcher";
	
	/**
	 * Type name of the launch configuration.
	 */
	public static final String LAUNCHCONFTYPE = PREFIX + ".launchConfigurationType";
	
	/**
	 * Megamodel for the configuration.
	 */
	public static final String MEGAMODEL = PREFIX + ".megamodel";
	
	/**
	 * Process model for the configuration.
	 */
	public static final String PROCESS_MODEL = PREFIX + ".processmodel";
	
	/**
	 * Translater for the configuration.
	 */
	public static final String TRANSLATER_ID = PREFIX + ".translater";
}
