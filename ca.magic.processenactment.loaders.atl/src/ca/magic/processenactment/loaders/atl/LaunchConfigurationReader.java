/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.atl;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.Status;
import org.eclipse.debug.core.DebugPlugin;
import org.eclipse.debug.core.ILaunchConfiguration;
import org.eclipse.debug.core.ILaunchConfigurationType;
import org.eclipse.debug.core.ILaunchManager;
import org.eclipse.emf.common.util.URI;
import org.eclipse.m2m.atl.common.ATLLaunchConstants;

/**
 * Utility class for reading ATL launch configuration.
 */
public interface LaunchConfigurationReader {
	/**
	 * IDs of the launch configuration type regarding ATL.
	 */
	public static final String[] ATL_LAUNCH_CONFIGURATION_IDS = new String[] {
		"org.eclipse.m2m.atl.adt.launching.atlTransformation"
	};
	
	/**
	 * External resource special ATL URI scheme.
	 */
	public static final String EXTERNAL_SCHEME = "ext:";
	
	/**
	 * URI defined resource special ATL URI scheme.
	 */
	public static final String URI_SCHEME = "uri:";
	
	/**
	 * Platform resource special ATL URI scheme.
	 */
	public static final String PLATFORM_SCHEME = "platform:";
	
	/**
	 * Convert paths to URI.
	 * @param paths a dictionary of (alias, model path) with ATL special URIs that must be converted
	 * @return a dictionary of (alias, URI)
	 * @throws MalformedURLException
	 * @throws IOException
	 */
	static public Map<String,URI> convertPaths(Map<String,String> paths) throws MalformedURLException, IOException {
		Map<String,URI> result = new HashMap<>();
		for (String ref : paths.keySet()) {
			String path = paths.get(ref);
			URI uri = null;
			if (path.startsWith(EXTERNAL_SCHEME)) {
				uri = URI.createFileURI(path.substring(EXTERNAL_SCHEME.length()));
			} else if (path.startsWith(URI_SCHEME)) {
				uri = URI.createURI(path.substring(URI_SCHEME.length()));
			} else if (path.startsWith(PLATFORM_SCHEME)) {
				uri = URI.createURI(FileLocator.resolve(new URL(path)).toString());
			} else {
				uri = URI.createURI(path);
			}
			result.put(ref, uri);
		}
		return result;
	}
	
	/**
	 * Get every launch configuration with the given ID
	 * @param typeId id of the launch configuration
	 * @return list of launch configurations
	 * @throws CoreException
	 */
	static public List<ILaunchConfiguration> launchConfForId(String typeId) throws CoreException {
		ILaunchManager manager = DebugPlugin.getDefault().getLaunchManager();
		ILaunchConfigurationType conftype = manager.getLaunchConfigurationType(typeId);
		ILaunchConfiguration[] confs = manager.getLaunchConfigurations(conftype);
		List<ILaunchConfiguration> conflist = Arrays.asList(confs);
		return conflist;
	}
	
	/**
	 * Read ATL launch configurations associated with the given module
	 * @param uri ATL module for which to retrieve configurations
	 * @return a (alias => URI) dictionary that is the configuration of this transformation
	 * @throws CoreException
	 */
	static public Map<String,URI> readLaunchConfiguration(URI uri) throws CoreException {
		ILaunchConfiguration configuration = null;
		outer: for (String type : ATL_LAUNCH_CONFIGURATION_IDS) {
			for (ILaunchConfiguration conf : launchConfForId(type)) {
				String fileName = conf.getAttribute(ATLLaunchConstants.ATL_FILE_NAME, ATLLaunchConstants.NULL_PARAMETER);
				if (!fileName.equals(ATLLaunchConstants.NULL_PARAMETER)) {
					IPath filePath = new Path(fileName);
					URI fileUri = URI.createFileURI(filePath.makeAbsolute().toString());
					if (fileUri.equals(uri)) {
						configuration = conf;
						break outer;
					}
				}
			}
		}
		
		if (configuration == null)
			return Collections.emptyMap();
		
		// paths : { (Meta-)Model reference -> path }
		@SuppressWarnings("unchecked")
		Map<String,String> paths = configuration.getAttribute(ATLLaunchConstants.PATH, Collections.EMPTY_MAP);
		Map<String,URI> uris = null;
		try {
			uris = convertPaths(paths);
		} catch (IOException e) {
			throw new CoreException(new Status(
				Status.ERROR, "ca.magic.processenactment.loaders.atl", "Unable to retrieve models path from ATL launch configuration.", e
			));
		}
		
		return uris;
	}
}
