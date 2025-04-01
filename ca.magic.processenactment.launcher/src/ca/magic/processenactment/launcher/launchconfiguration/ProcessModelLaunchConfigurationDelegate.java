/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.launchconfiguration;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.Arrays;

import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.Status;
import org.eclipse.debug.core.ILaunch;
import org.eclipse.debug.core.ILaunchConfiguration;
import org.eclipse.debug.core.model.LaunchConfigurationDelegate;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.dialogs.ProgressMonitorDialog;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.widgets.Display;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.IEnacter;
import ca.magic.processenactment.enacter.errors.ActionEnactmentException;
import ca.magic.processenactment.enacter.errors.EnactmentException;
import ca.magic.processenactment.enacter.processmodel.handlers.EnacterFactory;
import ca.magic.processenactment.enacter.processmodel.handlers.ExtensionReader.ExtensionReaderException;
import ca.magic.processenactment.launcher.ITranslater;
import ca.magic.processenactment.launcher.TranslaterFactory;
import ca.magic.processenactment.launcher.TranslationException;
import ca.magic.processenactment.launcher.activator.Activator;
import ca.magic.processenactment.launcher.ui.ParameterDialog;
import ca.magic.processenactment.manager.ManagedMegaModel;
import ca.magic.processenactment.schedule.Schedule;
import ca.magic.processenactment.schedule.SchedulePackage;
import ca.magic.processenactment.visualizers.PreEnactmentVisualizer;
import ca.magic.processenactment.visualizers.Schedule2Dot;

/**
 * Delegate class for handling launch configurations that enacts a process model.
 * The enactment is done in two parts: generating a schedule from the process model,
 * then enact that schedule using the ProcessModelEnacter.
 */
public class ProcessModelLaunchConfigurationDelegate extends LaunchConfigurationDelegate {
	/**
	 * Special type of core exception relative to this type of launch configuration.
	 */
	public static class ProcessModelLaunchCoreException extends CoreException {
		private static final long serialVersionUID = 1L;

		public ProcessModelLaunchCoreException(String message) {
			super(new Status(IStatus.ERROR, Activator.PLUGIN_ID, message));
		}
		
		public ProcessModelLaunchCoreException(String message, Throwable thro) {
			super(new Status(IStatus.ERROR, Activator.PLUGIN_ID, message, thro));
		}
	}
	
	/**
	 * Runnable for showing a dialog that allows the user to specify the models
	 * that should be involved in the enactment.
	 */
	private static class ParameterDialogRunnable implements Runnable {
		private Schedule schedule;
		private IPath prefPath;
		private boolean ok = false;
		
		public ParameterDialogRunnable(Schedule s, IPath pp) {
			schedule = s;
			prefPath = pp;
		}
		
		@Override
		public void run() {
			ParameterDialog dialog = new ParameterDialog(Display.getDefault().getActiveShell(), schedule, prefPath);
			int code = dialog.open();
			ok = (code == Window.OK);
		}
		
		public boolean isOk() {
			return ok;
		}
	}

	/**
	 * Launch the given configuration.
	 */
	@Override
	public void launch(ILaunchConfiguration conf, String mode, ILaunch launch, IProgressMonitor monitor) throws CoreException {
		String mgm = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.MEGAMODEL, "");
		String pm = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.PROCESS_MODEL, "");
		String translaterid = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.TRANSLATER_ID, "");
		
		/* Init */
		// Get models
		if (mgm.isEmpty() || pm.isEmpty() || translaterid.isEmpty())
			throw new ProcessModelLaunchCoreException("Megamodel, process model or translater have not been specified.");
		
		if (!ManagedMegaModel.isManaged(mgm))
			throw new ProcessModelLaunchCoreException("Unknown megamodel '" + mgm + "'.");
		
		ManagedMegaModel mmm = ManagedMegaModel.getFromMnemonic(mgm);
		MgMManager manager = mmm.getManager();
		
		
		
		PreEnactmentVisualizer vis = new PreEnactmentVisualizer(manager.getMegaModel());
		String dotresult = vis.build();
		try {
			Files.write(mmm.getPath().append("mgm.pre.dot").toFile().toPath(),Arrays.asList(dotresult.split("\n")), Charset.forName("UTF-8"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		Resource r = manager.get(pm);
		if (r == null || !(r instanceof ProcessModel))
			throw new ProcessModelLaunchCoreException("Process model '" + pm + "' is not part of megamodel '" + mgm + "'.");
		
		ProcessModel processmodel = (ProcessModel)r;
		
		// Get translator
		ITranslater translater = TranslaterFactory.instance().getTranslater(translaterid);
		
		/* Translation */
		Schedule schedule = null;
		try {
			translater.initialize(manager, EnacterFactory.getHandlerFactory(manager, monitor), processmodel);
			translater.translate(monitor);
			schedule = translater.result();
		} catch (TranslationException e) {
			throw new ProcessModelLaunchCoreException("Error while translating the process model: " + e.getMessage(), e);
		} catch (ExtensionReaderException e) {
			throw new ProcessModelLaunchCoreException("Problem while loading handlers: " + e.getMessage(), e);
		}
		
		if (!schedule.getParameters().isEmpty()) {
			Path prefPath = new Path(mmm.getMemberResourcePath("preferences", pm, "ser"));
			ParameterDialogRunnable runnable = new ParameterDialogRunnable(schedule, prefPath);
			Display.getDefault().syncExec(runnable);
			
			if (!runnable.isOk()) {
				throw new ProcessModelLaunchCoreException("Schedule configuration aborted.");
			}
		}
		
		try {
			schedule.save(new File(mmm.getMemberResourcePath("schedule", pm, SchedulePackage.FILE_EXTENSION)));
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		Schedule2Dot s2d = new Schedule2Dot(schedule);
		String dot = s2d.build();
        
		try {
			FileWriter writer = new FileWriter(new File(mmm.getMemberResourcePath("schedule", pm, SchedulePackage.FILE_EXTENSION + ".dot")));
			writer.append(dot);
	        writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/* Enactment */
		class Ref {
			private ProgressMonitorDialog mon;
			void setMon(ProgressMonitorDialog m) { mon = m; }
			ProgressMonitorDialog getMon() { return mon; }
		}
		final Ref theRef = new Ref();
		try {
			// Open a progress monitor dialog
			Display.getDefault().syncExec(() -> {
				ProgressMonitorDialog pmd = new ProgressMonitorDialog(Display.getDefault().getActiveShell());
				pmd.setCancelable(false);
				pmd.setBlockOnOpen(false);
				pmd.open();
				theRef.setMon(pmd);
			});
			
			IEnacter enacter = EnacterFactory.newEnacter(manager, theRef.getMon().getProgressMonitor());
			enacter.enact(schedule);
		} catch (ExtensionReaderException e) {
			throw new ProcessModelLaunchCoreException("Cannot create a new enacter; something wrong happened while reading available handlers: " + e.getMessage(), e);
		} catch (ActionEnactmentException e) {
			throw new ProcessModelLaunchCoreException("Problem while enacting " + pm + ": " + e.getMessage(), e.getCause());
		} catch (EnactmentException e) {
			throw new ProcessModelLaunchCoreException("Problem while enacting " + pm + ": " + e.getMessage(), e);
		} finally {
			Display.getDefault().syncExec(() -> {
				// Refresh workspace (to include any new file)
				for(IProject project : ResourcesPlugin.getWorkspace().getRoot().getProjects()){
				    try {
						project.refreshLocal(IResource.DEPTH_INFINITE, theRef.getMon().getProgressMonitor());
					} catch (CoreException e) {
						e.printStackTrace();
					}
				}
				
				if (theRef.getMon() != null)
					theRef.getMon().close();
			});
		}
		
		
		try {
			mmm.dump(".post", monitor);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		vis = new PreEnactmentVisualizer(manager.getMegaModel());
		dotresult = vis.build();
		try {
			Files.write(mmm.getPath().append("mgm.post.dot").toFile().toPath(),Arrays.asList(dotresult.split("\n")), Charset.forName("UTF-8"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		/* End */
		Display.getDefault().syncExec(() -> {
			if (theRef.getMon() != null)
				theRef.getMon().close();
			MessageDialog.openConfirm(Display.getDefault().getActiveShell(), "Process Enactment", "The enactment is finished!");
		});
		

	}

}
