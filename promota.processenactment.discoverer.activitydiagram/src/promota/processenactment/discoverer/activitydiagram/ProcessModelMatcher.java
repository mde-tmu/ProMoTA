/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.activitydiagram;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.PlatformUI;
import org.eclipse.papyrus.infra.emf.utils.BusinessModelResolver;
import org.eclipse.uml2.uml.Activity;
import org.eclipse.uml2.uml.ActivityEdge;
import org.eclipse.uml2.uml.ActivityNode;
import org.eclipse.uml2.uml.Element;
import org.eclipse.uml2.uml.Model;

import ca.magic.processenactment.discoverer.IDiscovererMatcher;

/**
 * Determine when the ProcessModelDiscoverer is applicable.
 */
public class ProcessModelMatcher implements IDiscovererMatcher {
	
	/**
	 * Helper function to retrieve the current selected element as an EObject.
	 * @return current selected EObject (or null if none or if the selection is not an EObject)
	 */
	private static EObject getSelectedElement() {
		EObject eobj = null;
		Object selection = null;
		
		IWorkbenchWindow activeWorkbenchWindow = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
		if (activeWorkbenchWindow != null) {
			selection = activeWorkbenchWindow.getSelectionService().getSelection();
			
			if (selection instanceof IStructuredSelection)
				selection = ((IStructuredSelection)selection).getFirstElement();
			
			if (selection != null) {
				Object bo = BusinessModelResolver.getInstance().getBusinessModel(selection);
				if (bo instanceof EObject)
					eobj = (EObject)bo;
			}
		}
		
		return eobj;
	}

	/**
	 * Match the execution event to determine if it correspond to an activity.
	 * @param event the execution event to test
	 * @return true if the event correspond to what is exepcted
	 */
	@Override
	public boolean match(ExecutionEvent event) {
		EObject resource = getSelectedElement();
		
		return (resource instanceof Model)
			|| (resource instanceof Activity)
			|| (resource instanceof ActivityNode)
			|| (resource instanceof ActivityEdge);
	}
	
	/**
	 * Helper function to retrieve the activity from an execution event.
	 * @param event event from which to retrieve the activity
	 * @return corresponding activity
	 */
	static Activity normalize(ExecutionEvent event) {
		EObject resource = getSelectedElement();
		
		if (resource instanceof Model) {
			Model m = (Model)resource;
			for (Element e : m.allOwnedElements())
				if (e instanceof Activity)
					return (Activity)e;
		} else if (resource instanceof Activity) {
			return (Activity)resource;
		} else if (resource instanceof ActivityNode) {
			return ((ActivityNode)resource).getActivity();
		} else if (resource instanceof ActivityEdge) {
			return ((ActivityEdge)resource).getActivity();
		}
		return null;
	}

}
