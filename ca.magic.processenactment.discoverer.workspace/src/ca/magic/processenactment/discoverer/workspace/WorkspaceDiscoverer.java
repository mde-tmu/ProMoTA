/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.workspace;

import java.util.Collection;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IFolder;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IResourceVisitor;
import org.eclipse.core.resources.IWorkspaceRoot;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.core.runtime.SubMonitor;
import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.discoverer.AbstractLoggableDiscoverer;
import ca.magic.processenactment.discoverer.error.CoreDiscoveryException;
import ca.magic.processenactment.discoverer.error.DiscoveryException;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;

/**
 * Read a IResource (file, folder, project or entire workspace) and try to register every
 * of its atomic components (namely, IFile) inside the megamodel, provided there is a loader
 * for it.
 */
public class WorkspaceDiscoverer extends AbstractLoggableDiscoverer implements IResourceVisitor {
	private boolean done = false;
	private SubMonitor submon;
	private MgMManager manager;
	
	/**
	 * Cstr.
	 */
	public WorkspaceDiscoverer() {
	}

	@Override
	public boolean done() {
		return done;
	}

	/**
	 * Discover the selected resources. This is done using the visitor design pattern provided by IResource.
	 * @param resources resources to discover
	 * @param monitor to notify the user of the advancement
	 * @throws DiscoveryException
	 */
	@Override
	public void discover(MgMManager manager, ExecutionEvent resources, IProgressMonitor monitor) throws DiscoveryException {
		done = false;
		this.manager = manager;
		
		submon = SubMonitor.convert(monitor, 1);
		
		Collection<IResource> res = WorkspaceMatcher.normalize(resources);
		try {
			for (IResource wr : res) wr.accept(this);
		} catch (CoreException e) {
			throw new CoreDiscoveryException(e);
		}
		
		submon.worked(1);
		
		done = true;
	}
	
	/**
	 * Base function of the visitor: visit a resource and react according to its type.
	 * @param resource resource currently being visited
	 * @return true iff the visitor should continue toward the children nodes (if there are any)
	 * @see org.eclipse.core.resources.IResourceVisitor
	 */
	@Override
	public boolean visit(IResource resource) throws CoreException {
		if (resource instanceof IWorkspaceRoot) {
			return visitWorkspaceRoot((IWorkspaceRoot) resource);
		} else if (resource instanceof IProject) {
			return visitProject((IProject) resource);
		} else if (resource instanceof IFolder) {
			return visitFolder((IFolder) resource);
		} else if (resource instanceof IFile) {
			return visitFile((IFile) resource);
		}
		
		return false;
	}
	
	/**
	 * Visit the workspace root. In this case, simply go through.
	 * @param root workspace root
	 * @return true
	 * @throws CoreException
	 */
	private boolean visitWorkspaceRoot(IWorkspaceRoot root) throws CoreException {
		return true;
	}
	
	/**
	 * Visit a project. In this case, simply go through.
	 * @param project the project
	 * @return true
	 * @throws CoreException
	 */
	protected boolean visitProject(IProject project) throws CoreException {
		return true;
	}
	
	/**
	 * Visit a folder. In this case, simply go through.
	 * @param folder the folder
	 * @return true
	 * @throws CoreException
	 */
	protected boolean visitFolder(IFolder folder) throws CoreException {
		return true;
	}
	
	/**
	 * Visit a file. In this case, try to guess a relevant model loader for that file;
	 * and if there is one, add it to the megamodel.
	 * @param file the file
	 * @return false (a file has no child)
	 * @throws CoreException
	 */
	protected boolean visitFile(IFile file) throws CoreException {
		//String fileName = file.getName();
		IPath path = file.getRawLocation();
		path = path.makeAbsolute();
		URI uri = URI.createFileURI(path.toString());
		
		// Guess the model loader
		IModelLoader loader = getModelLoaderFactory().guessModelLoader(uri);
		
		if (loader != null) {
			try {
				loader.doRegister(manager, uri);
			} catch (ModelLoaderException e) {
				throw new CoreException(new Status(IStatus.ERROR, Activator.PLUGIN_ID, e.getMessage(), e));
			}
		} else { // If no loader found, simply warn the user (in case it is not normal)
			logWarning("No loader found for file '" + file.toString() + "'; ignoring it.");
		}
		
		return false;
	}

}
