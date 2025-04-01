/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.OperationCanceledException;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.SubMonitor;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.widgets.Display;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.WeavingModel;
import ca.magic.processenactment.discoverer.DiscovererFactory;
import ca.magic.processenactment.discoverer.IDiscoverer;
import ca.magic.processenactment.discoverer.ILoggable;
import ca.magic.processenactment.discoverer.ILoggable.MessageType;
import ca.magic.processenactment.discoverer.IProcessModelDiscoverer;
import ca.magic.processenactment.discoverer.error.DiscoveryException;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.manager.activator.Activator;
import ca.magic.processenactment.manager.utils.FileUtils;
import ca.magic.processenactment.visualizers.MgM2Dot;
import ca.magic.processenactment.weave.IWeaver;

/**
 * Class representing a megamodel managed by the plug-in.
 * This is a convenient interface for executing any action on the megamodel (registering,
 * saving, moving, etc.) and serves as core engine for the UI.
 * 
 * Megamodels are saved in a special location identify by the "basePath" parameters.
 * In general, this base path looks like "/[workspaceroot]/.megamodels" and the megamodels
 * are saved under [basepath]/[megamodel mnemonic], a folder that hold various informations
 * (weaves, temporary models, schedules, and of course the .mgm megamodel file).
 * 
 * Megamodels that are being managed by the system are identified thanks to a <i>mnemonic</i>,
 * that is, an identifer.
 */
public class ManagedMegaModel {
	/**************************************************************************
	 * Static part: global management.
	 **************************************************************************/
	/**
	 * Name of a megamodel file.
	 */
	private static final String MEGAMODEL_FILE_NAME = "megamodel";
	
	/**
	 * Location for temporary files (typically, intermediate models).
	 */
	private static final String TEMPLOCATION = "tmp";
	
	/**
	 * Global list of managed megamodels with associated names.
	 */
	private static Map<String,ManagedMegaModel> ManagedMegaModels = new HashMap<>();

	/**
	 * Create a megamodel and add it to the plug-in's managed megamodels repository.
	 * @param mnemonic name of the megamodel
	 * @param basePath path where every megamodel related file are being stored (typically something like /[workspaceroot]/.megamodels/
	 * @param mlf the model loader factory
	 * @param overwrite if a megamodel of same mnemonic exists and this is set to true, it will be cleared then re-created. If this is false, it will fail.
	 * @param monitor progress monitor to notify the user
	 * @return the newly created managed megamodel
	 * @throws IOException something wrong happenned either because the megamodel already exist or because nothing could be save at the given path
	 * @throws ModelLoaderException problems regarding model loaders (typically, registering their models in the megamodel)
	 */
	public static ManagedMegaModel create(String mnemonic, IPath basePath, ModelLoaderFactory mlf, boolean overwrite, IProgressMonitor monitor) throws IOException, ModelLoaderException {
		IPath path = basePath.append(mnemonic);
		
		
		if (path.toFile().exists()) {
			if (overwrite)
				FileUtils.deleteTree(path.toFile());
			else
				throw new IOException("Megamodel " + mnemonic + " already exists.");
		}
		path.toFile().mkdir();
		
		MgMManager manager = new MgMManager();
		DiscovererFactory df = DiscovererFactory.newFactory(mlf);
		mlf.registerAllMetamodels(manager);
		ManagedMegaModel mmm = new ManagedMegaModel(mnemonic, path, manager, df);
		
		mmm.save(monitor);
		ManagedMegaModels.put(mnemonic, mmm);
		return mmm;
	}
	
	/**
	 * Load a managed megamodel from its mnemonic and the base path for megamodels.
	 * @param mnemonic name of the megamodel
	 * @param basePath base path for the megamodels
	 * @param mlf model loader factory to assign to the managed megamodel
	 * @param monitor progress monitor to notify the user
	 * @return the loaded megamodel
	 * @throws IOException the path is not accessible or the megamodel does not exist
	 * @throws ModelLoaderException model loaders failed
	 */
	public static ManagedMegaModel load(String mnemonic, IPath basePath, ModelLoaderFactory mlf, IProgressMonitor monitor) throws IOException, ModelLoaderException {
		SubMonitor mon = SubMonitor.convert(monitor, 1);
		IPath path = basePath.append(mnemonic);
		IPath actualPath = path.append(MEGAMODEL_FILE_NAME).addFileExtension(MgMManager.MGM_FILE_EXTENSION);
		MgMManager manager = MgMManager.fromFile(actualPath.toFile());
		mon.worked(1);
		DiscovererFactory factory = DiscovererFactory.bindFactory(manager, mlf);
		ManagedMegaModel mmm = new ManagedMegaModel(mnemonic, path, manager, factory);
		mon.done();
		ManagedMegaModels.put(mnemonic, mmm);
		return mmm;
	}
	
	/**
	 * Load every megamodel found in the given base path.
	 * @param basePath base path for megamodels
	 * @param mlf model loader factory
	 * @param monitor progress monitor for notifying the user
	 * @throws IOException something went wrong when reading the directory or its sub-directories
	 * @throws OperationCanceledException operation has been cancelled
	 * @throws ModelLoaderException something went wrong during model registration
	 */
	public static void loadAll(IPath basePath, ModelLoaderFactory mlf, IProgressMonitor monitor) throws IOException, OperationCanceledException, ModelLoaderException {
		File base = basePath.toFile();
		
		if (!base.isDirectory())
			throw new IOException("'" + basePath.toString() + "' is not a directory.");
		
		File[] entries = base.listFiles();
		SubMonitor mon = SubMonitor.convert(monitor, entries.length);
		
		for (File entry : entries) {
			if (entry.isDirectory()) {
				IPath entrypath = new Path(entry.getAbsolutePath());
				IPath megamodelpath = entrypath.append(MEGAMODEL_FILE_NAME).addFileExtension(MgMManager.MGM_FILE_EXTENSION);
				File megamodelfile = megamodelpath.toFile();
				if (megamodelfile.exists()) {
					String mnemonic = entrypath.lastSegment();
					load(mnemonic, basePath, mlf, mon.split(1));
				}
			}
			mon.worked(1);
		}
		mon.done();
	}
	
	/**
	 * Determines if the megamodel corresponding to the given name is managed by the plug-in.
	 * @param mnemonic name of the megamodel
	 * @return true if the megamodel with the given name is managed by the plug-in
	 */
	public static boolean isManaged(String mnemonic) {
		return ManagedMegaModels.containsKey(mnemonic);
	}
	
	/**
	 * List every megamodels being managed by the plug-in.
	 * @return a collection of the mnemonics corresponding to the megamodels being managed by the plug-in
	 */
	public static Collection<String> managedMegaModels() {
		return ManagedMegaModels.keySet();
	}
	
	/**
	 * Get the managed megamodel object corresponding to some mnemonic.
	 * @param mnemonic name of the megamodel
	 * @return the corresponding managed megamodel or null if it does not exist
	 */
	public static ManagedMegaModel getFromMnemonic(String mnemonic) {
		return ManagedMegaModels.get(mnemonic);
	}
	
	/**************************************************************************
	 * ManagedMegaModel class definition
	 **************************************************************************/
	/**
	 * Name/identifier of the megamodel. This is the name shown to the user whenever
	 * she uses it.
	 */
	private String mnemonic;
	
	/**
	 * Path to the megamodel directory, containing every resources (megamodel file, schedule,
	 * weaves, etc.).
	 * Typically: [workspace root]/.megamodels/[mnemonic]/
	 */
	private IPath path;
	
	/**
	 * Megamodel being managed by this object.
	 */
	private MgMManager manager;
	
	/**
	 * Discoverer factory for this managed megamodel.
	 */
	private DiscovererFactory factory;
	
	/**
	 * Cstr. Create a managed megamodel; this should not be used directly is intended to be
	 * called by one of the static function (create or load).
	 * @param mnemonic name of the megamodel
	 * @param path path to the megamodel
	 * @param manager megamodel being managed
	 * @param factory discoverer factory for this megamodel
	 */
	private ManagedMegaModel(String mnemonic, IPath path, MgMManager manager, DiscovererFactory factory) {
		this.mnemonic = mnemonic;
		this.path = path;
		this.manager = manager;
		this.factory = factory;
		
		// Configure a temporary files location for place holders (e.g.: intermediary models)
		this.manager.setPlaceHolderPath(path.append(TEMPLOCATION).makeAbsolute().toString());
		
		// Change the path here to where you will be storing your in/out model files
	    //this.manager.setPlaceHolderPath("/Users/machd/Downloads/NSDGen - In Dev/Models/IMSBasedExample");
	}
	
	/**
	 * Save the megamodel, serializing its content to the path.
	 * @param monitor progress monitor
	 * @throws IOException problem while writing the file
	 */
	public void save(IProgressMonitor monitor) throws IOException {
		dump("", monitor);
		
		/////////! DEBUG ONLY !/////////
		// Export the megamodel as a .dot file to visualize it.
		MgM2Dot dot = new MgM2Dot(manager.getMegaModel());
		String dotresult = dot.build();
		Files.write(path.append("mgm.dot").toFile().toPath(),Arrays.asList(dotresult.split("\n")), Charset.forName("UTF-8"));
	}

	public void dump(String suffix, IProgressMonitor monitor) throws IOException {
		SubMonitor mon = SubMonitor.convert(monitor, 1);
		manager.serialize(actualPath(suffix).toFile());
		mon.worked(1);
		mon.done();
	}
	
	/**
	 * Delete this megamodel, cleaning its directory.
	 * @param monitor progress monitor
	 * @throws IOException problem while erasing the directory
	 */
	public void delete(IProgressMonitor monitor) throws IOException {
		SubMonitor mon = SubMonitor.convert(monitor, 1);
		FileUtils.deleteTree(path.toFile());
		ManagedMegaModels.remove(this.mnemonic);
		mon.worked(1);
		mon.done();
	}
	
	
	/**
	 * Move the megamodel to another path (typically when renaming it).
	 * @param path new path for the megamodel
	 * @param monitor progress monitor
	 * @throws IOException problem while deleting/saving the resources.
	 */
	public void move(IPath path, IProgressMonitor monitor) throws IOException {
		SubMonitor mon = SubMonitor.convert(monitor, 2);
		FileUtils.deleteTree(path.toFile());
		this.path = path;
		save(mon.split(1));
		mon.done();
	}
	
	/**
	 * Discover (register) a resource to the megamodel using the specified discoverer.
	 * @param discoId identifier of the discoverer (as specified in the "id" field of the extension)
	 * @param target ExecutionEvent representing what has been clicked
	 * @param monitor progress monitor
	 * @throws DiscoveryException problem in the discovery
	 * @throws IOException problem in the registering part (e.g.: writing the megamodel)
	 */
	public void discover(String discoId, ExecutionEvent target, IProgressMonitor monitor) throws DiscoveryException, IOException {
		IDiscoverer discoverer = factory.createDiscovererFromExtensionPoint(discoId);
		doDiscovery(discoverer, target, monitor);
	}
	
	/**
	 * Discover (register) a resource to the megamodel using the specified discoverer.
	 * @param discoClass discoverer class (extending IDiscoverer)
	 * @param target ExecutionEvent representing what has been clicked
	 * @param monitor progress monitor
	 * @throws DiscoveryException problem in the discovery
	 * @throws IOException problem in the registering part (e.g.: writing the megamodel)
	 */
	public void discover(java.lang.Class<? extends IDiscoverer> discoClass, ExecutionEvent target, IProgressMonitor monitor) throws DiscoveryException, IOException {
		IDiscoverer discoverer = factory.createDiscoverer(discoClass);
		doDiscovery(discoverer, target, monitor);
	}
	
	/**
	 * Do the discovery.
	 * @param discoverer discoverer object that will be used to register the resource
	 * @param target target ExecutionEvent
	 * @param monitor progress monitor
	 * @throws DiscoveryException problem in the discovery
	 * @throws IOException problem in the registering part (e.g.: writing the megamodel)
	 */
	private void doDiscovery(IDiscoverer discoverer, ExecutionEvent target, IProgressMonitor monitor) throws DiscoveryException, IOException {
		if (discoverer instanceof ILoggable) {
			// If the discoverer is loggable, register a simple logging callback
			ILoggable lg = (ILoggable)discoverer;
			lg.addLoggingCallback(new ILoggable.ILoggingCallback() {
				@Override
				public void log(MessageType type, String msg) {
					String actualMsg = "(" + discoverer.getClass() + ") " + msg;
					switch (type) {
						case Information:
							Activator.logger().logInfo(actualMsg);
							break;
						case Warning:
							Activator.logger().logWarning(actualMsg);
							break;
						case Error:
							Activator.logger().logError(actualMsg);
							break;
					}
				}
			});
		}
		
		// Do the discovery
		// 1. Backup the megamodel
		backup();
		
		try {
			// 2. Try to discover
			discoverer.discover(manager, target, monitor);
		} catch (DiscoveryException e) {
			// 3.1 If that does not work, recover
			revertBackup();
			throw new DiscoveryException("An exception occured during discovery", e);
		}
		
		// 3.2 If that does work, erase the backup
		deleteBackup();
		
		// 4. Additional treatment
		if (discoverer instanceof IProcessModelDiscoverer) {
			// A process model discoverer also yields a weave, which must be registered
			IProcessModelDiscoverer pmdisco = (IProcessModelDiscoverer)discoverer;
			IWeaver w = pmdisco.getWeave();
			WeavingModel weave = w.autoRegisterAndSave(path.append(w.getClass().getCanonicalName()).toFile());
			pmdisco.getResource().setWeave(weave);
		}
		
		// Save the megamodel
		save(monitor);
		if (monitor != null)
			monitor.done();
		
		// Notify the user the discovery is done
		Display.getDefault().syncExec(() -> {
			MessageDialog.openConfirm(Display.getDefault().getActiveShell(), "Registering", "Registering complete!");
		});
	}
	
	/**
	 * Backup path.
	 */
	private IPath backup = null;
	
	/**
	 * Backup the megamodel (before a sensitive operation, typically a discovery).
	 * @throws IOException
	 */
	private void backup() throws IOException {
		backup = path.append(MEGAMODEL_FILE_NAME).addFileExtension("bkup").addFileExtension(MgMManager.MGM_FILE_EXTENSION);
		Files.copy(actualPath().toFile().toPath(), backup.toFile().toPath());
	}
	
	/**
	 * Revert the megamodel to the last backup (in case something went wrong)
	 * @throws IOException
	 */
	private void revertBackup() throws IOException {
		if (backup == null)
			throw new IOException("No backup created!");
		Files.copy(backup.toFile().toPath(), actualPath().toFile().toPath(), StandardCopyOption.REPLACE_EXISTING);
		deleteBackup();
		reload();
	}
	
	/**
	 * Delete the backup.
	 * @throws IOException
	 */
	private void deleteBackup() throws IOException {
		if (backup == null)
			throw new IOException("No backup created!");
		Files.delete(backup.toFile().toPath());
		backup = null;
	}
	
	/**
	 * Reload the megamodel.
	 * @throws IOException
	 */
	private void reload() throws IOException {
		this.manager = MgMManager.fromFile(actualPath().toFile());
		this.manager.setPlaceHolderPath(path.append(TEMPLOCATION).makeAbsolute().toString());
	}
	
	/**
	 * Get the name of the megamodel.
	 * @return the megamodel's mnemonic
	 */
	public String getMnemonic() {
		return mnemonic;
	}
	
	/**
	 * Get the megamodel managed by this object.
	 * @return the megamodel (as a MgMManager)
	 */
	public MgMManager getManager() {
		return manager;
	}
	
	/**
	 * Get the actual path of the megamodel file.
	 * @return path to the megamodel file
	 */
	private IPath actualPath() {
		return actualPath("");
	}
	
	private IPath actualPath(String suffix) {
		return path.append(MEGAMODEL_FILE_NAME + suffix).addFileExtension(MgMManager.MGM_FILE_EXTENSION);
	}
	
	/**
	 * Get the path used by this object for storing temporary files.
	 * @return the path
	 */
	public IPath getTempPath() {
		return path.append("tmp");
	}
	
	/**
	 * Get the path used by this object for storing temporary files.
	 * @return the path
	 */
	public IPath getPath() {
		return path;
	}
	
	/**
	 * Create a path representing a file in the megamodel's path.
	 * The path will have the form [megamodel path]/[subdirectory]/[file name].[extension]
	 * Note: the path may or may not point to an existing resource.
	 * @param subdirectory sub directory in which to put the file
	 * @param filename name of the file
	 * @param fileextension extension of the file
	 * @return the create path
	 */
	public String getMemberResourcePath(String subdirectory, String filename, String fileextension) {
		return path.append(subdirectory).append(filename).addFileExtension(fileextension).toString();
	}
}
