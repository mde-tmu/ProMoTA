/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.commands;

import java.io.IOException;

import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jface.dialogs.ErrorDialog;
import org.eclipse.jface.dialogs.ProgressMonitorDialog;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.PlatformUI;

import ca.magic.processenactment.discoverer.error.DiscoveryException;
import ca.magic.processenactment.manager.ManagedMegaModel;
import ca.magic.processenactment.manager.activator.Activator;
import ca.magic.processenactment.manager.ui.DiscoverDialog;
import ca.magic.processenactment.manager.utils.UIUtils;

/**
 * Command handler called when clicking the entry in the contextual menu.
 */
public class DiscoverCommandHandler extends AbstractHandler {

	@Override
	public Object execute(ExecutionEvent event) throws ExecutionException {
		// Ask the users the parameters of the discovery
		Shell activeShell = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell();
		DiscoverDialog dialog = new DiscoverDialog(activeShell, event);
		int result = dialog.open();
		
		if (result == Window.OK) {
			// Do the discovery
			String megamodel = dialog.getMegaModel();
			String discoverer = dialog.getDiscoverer();
			ProgressMonitorDialog monitorDialog = new ProgressMonitorDialog(activeShell);
			IProgressMonitor monitor = monitorDialog.getProgressMonitor();
			monitorDialog.setCancelable(false);
			monitorDialog.open();
			try {
				ManagedMegaModel.getFromMnemonic(megamodel).discover(discoverer, event, monitor);
			} catch (DiscoveryException | IOException e) {
				ErrorDialog.openError(activeShell, "Discover", "A problem happened while discovering resource: " + e.getMessage(), UIUtils.createMultiStatus(Activator.PLUGIN_ID, e.getMessage(), e));
			} finally {
				monitor.done();
				monitorDialog.close();
			}
		}
		return null;
	}

}
