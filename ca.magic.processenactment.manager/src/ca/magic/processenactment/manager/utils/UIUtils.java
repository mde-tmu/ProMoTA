/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.utils;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.MultiStatus;
import org.eclipse.core.runtime.Status;

/**
 * Utility functions for dealing with UI-related issues.
 */
public interface UIUtils {
	/**
	 * Create a multi-status object based on a message and a throwable.
	 * Every sub-status of the multi-status is an element of the trace of the throwable.
	 * @param pluginId id of the plug-in to show in the status
	 * @param msg message of the status
	 * @param t throwable of the status
	 * @return the newly created MultiStatus
	 */
	public static MultiStatus createMultiStatus(String pluginId, String msg, Throwable t) {
        List<Status> childStatuses = new ArrayList<>();
        StackTraceElement[] stackTraces = t.getStackTrace();

        for (StackTraceElement stackTrace: stackTraces) {
            Status status = new Status(IStatus.ERROR,
                    pluginId, stackTrace.toString());
            childStatuses.add(status);
        }
        
        if (t.getCause() != null) {
        	childStatuses.add(createMultiStatus(pluginId, "Caused by:", t.getCause()));
        }

        MultiStatus ms = new MultiStatus(pluginId,
                IStatus.ERROR, childStatuses.toArray(new Status[] {}),
                t.toString(), t);
        return ms;
    }
}
