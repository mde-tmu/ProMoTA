/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.workspace;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.runtime.IAdaptable;
import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.handlers.HandlerUtil;

import ca.magic.processenactment.discoverer.IDiscovererMatcher;

/**
 * Corresponding matcher for the WorkspaceDiscoverer.
 * Match when there is a non-empty selection.
 * Mainly provide an helper function for retrieving the resource out of an ExecutionEvent.
 */
public class WorkspaceMatcher implements IDiscovererMatcher {
	/**
	 * Extract the selected resources out of an execution event.
	 * @param event the event to read
	 * @return the list of selected resources
	 */
	private static Collection<IResource> getResource(ExecutionEvent event) {
		Collection<IResource> result = new ArrayList<>();
		ISelection selection = HandlerUtil.getActiveWorkbenchWindow(event).getActivePage().getSelection();
		
		if (selection instanceof IStructuredSelection) {
	        IStructuredSelection ssel = (IStructuredSelection) selection;
	        Iterator<?> it = ssel.iterator();
	        while (it.hasNext()) {
	        	Object obj = it.next();
	        	IResource rsc = Platform.getAdapterManager().getAdapter(obj, IResource.class);
		        if (rsc == null) {
		            if (obj instanceof IAdaptable) {
		                rsc = ((IAdaptable) obj).getAdapter(IResource.class);
		            }
		        }
		        result.add(rsc);
	        }
	    }
		
		return result;
	}

	/**
	 * Matching function.
	 * @param event event to test
	 * @return true if the event contains at least one resource
	 */
	@Override
	public boolean match(ExecutionEvent event) {
		return !getResource(event).isEmpty();
	}
	
	/**
	 * Public wrapper for the getResource function (legacy reasons).
	 *
	 * Extract the selected resources out of an execution event.
	 * @param event the event to read
	 * @return the list of selected resources
	 */
	public static Collection<IResource> normalize(ExecutionEvent event) {
		return getResource(event);
	}

}
