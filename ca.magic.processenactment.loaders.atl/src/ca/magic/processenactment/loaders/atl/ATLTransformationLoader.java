/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.atl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IWorkspaceRoot;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.m2m.atl.common.ATL.ATLPackage;
import org.eclipse.m2m.atl.common.ATL.Module;
import org.eclipse.m2m.atl.common.OCL.OclModel;
import org.eclipse.m2m.atl.common.Problem.Problem;
import org.eclipse.m2m.atl.core.ATLCoreException;
import org.eclipse.m2m.atl.engine.parser.AtlParser;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMFactory;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ITransformationLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;
import ca.magic.processenactment.loaders.uml.UMLModelLoader;

/**
 * Transformation loader for dealing with ATL transformations.
 */
public class ATLTransformationLoader implements ITransformationLoader {
	/**
	 * Name of the ATL meta-model.
	 */
	public static final String ATL_METAMODEL_NAME = "ATL";
	
	/**
	 * URI of the ATL meta-model Ecore EPackage.
	 */
	public static final String ATL_METAMODEL_URI = ATLPackage.eNS_URI;
	
	/**
	 * Version of the meta-model.
	 */
	public static final String ATL_METAMODEL_VERSION = "3.7";
	
	/**
	 * File extension of ATL models.
	 */
	public static final String ATL_FILE_EXTENSION = "atl";
	
	/**
	 * Alias expected for a profile.
	 */
	public static final String PROFILE_REF = "profile";
	
	/**
	 * The ATL meta-model.
	 */
	private MetaModel atl;
	
	/**
	 * Resource set for this loader.
	 */
	@SuppressWarnings("unused")
	private ResourceSet rscset;
	
	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	@Override
	public String getName() {
		return ATL_METAMODEL_NAME;
	}
	
	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	@Override
	public String getModelExtension() {
		return ATL_FILE_EXTENSION;
	}

	/**
	 * Get the meta-model of the models this model loader can deal with.
	 * The meta-model create should not belong to any megamodel (so that it can be used by
	 * anyone).
	 * @return the meta-model
	 */
	@Override
	public MetaModel getCorrespondingMetaModel() {
		return atl;
	}
	
	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, ATLPackage.eNS_URI, ATLPackage.eINSTANCE);
		//IModelLoader.registerExtension(resset, ATLResource.FILE_EXTENSION, ATLResource.Factory.INSTANCE);
		
		rscset = resset;
	}
	
	/**
	 * Register the meta-model that corresponds to this model loader (e.g.: Ecore,
	 * UML, ATL, etc.).
	 * @param manager the manager in which to do the registering.
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerMetamodel(MgMManager manager) throws ModelLoaderException {
		ca.magic.processenactment.MgM.Resource mm = manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		
		if (mm == null || !(mm instanceof MetaModel))
			throw new ModelLoaderException(ATLTransformationLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		atl = IModelLoader.registerInMgM(manager, ATL_METAMODEL_NAME, URI.createURI(ATL_METAMODEL_URI), ATL_METAMODEL_VERSION, ecoremm);
	}

	/**
	 * Test if the given resource (represented by an URI) can be loaded by this model loader.
	 * Note that this should only be a superficial check; any errors regarding content should
	 * be revealed in the doRegister() method.
	 * @param uri the resource to test
	 * @return true if the URI is conform
	 */
	@Override
	public boolean isConform(URI uri) {
		String fileName = uri.lastSegment();
		String parts[] = fileName.split("\\.");
		
		if (parts.length < 2)
			return false;
		
		return parts[parts.length-1].equals(ATL_FILE_EXTENSION);
	}
	
	/**
	 * Try to retrieve a meta-model from the manager using its URI or register it with\
	 * the informations given.
	 * @param manager megamodel
	 * @param uri URI of the meta-model
	 * @return the already existing meta-model or newly registered one
	 * @throws ModelLoaderException
	 */
	private static MetaModel tryRetrieving(MgMManager manager, URI uri) throws ModelLoaderException {
		MetaModel mm = null;
		ca.magic.processenactment.MgM.Resource r = manager.getByURI(uri);
		
		if (r == null) {
			IModelLoader ml = ModelLoaderFactory.defaultFactory().guessModelLoader(uri);
			if (ml != null)
				r = ml.doRegister(manager, uri);
		}
		
		if (r != null && r instanceof MetaModel) {
			mm = (MetaModel)r;
		}
		
		return mm;
	}
	
	/**
	 * Pattern for special comments that defines path/URI to a resource.
	 */
	private static final Pattern CommentPattern = Pattern.compile("\\s*--\\s*@(nsURI|path)\\s+([^=]+)=(.+)");
	
	/**
	 * Append a in/out configuration to the transformation.
	 * @param manager megamodel for working
	 * @param trans transformation
	 * @param model model (as an ATL OclModel) that is the in/out
	 * @param dir direction
	 * @param metamodels meta-models as an (alias => MetaModel) dictionary
	 * @param umlMetaModel additional UML meta-model (in case of profile'd model)
	 * @throws ModelLoaderException
	 */
	private void addMetaModel(MgMManager manager, Transformation trans, OclModel model, Direction dir, Map<String,MetaModel> metamodels, MetaModel umlMetaModel) throws ModelLoaderException {
		String mmref = model.getMetamodel().getName();
		if (mmref.equalsIgnoreCase(PROFILE_REF))
			return;
		
		MetaModel mm = metamodels.get(mmref);
		
		if (mm == null)
			throw new ModelLoaderException(this.getClass(), "Meta-model reference '" + mmref + "' be cannot mapped to any metamodel.");
		
		if (mm instanceof Profile) {
			List<Profile> profiles = new ArrayList<>();
			profiles.add((Profile)mm);
			manager.registerInOutUML(trans, model.getName(), mmref, dir, umlMetaModel, profiles);
		} else
		
			manager.registerInOut(trans, model.getName(), mmref, dir, mm);
	}

	/**
	 * Load the resource specified by the given URI
	 * @param uri URI of the resource
	 * @return the resource loaded (as an Ecore Resource)
	 * @throws ModelLoaderException
	 */
	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		return loadModule(uri).eResource();
	}
	
	/**
	 * Register a resource inside a megamodel.
	 * @param manager megamodel in which to register the resource.
	 * @param uri URI of the resource to register
	 * @return the megamodel resource created by registering
	 * @throws ModelLoaderException
	 */
	@Override
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException {
		Module atlmodule = loadModule(uri);
		
		IModelLoader.checkExistence(manager, atlmodule.getName(), uri);
		
		Timestamp ts = null;
		try {
			ts = Timestamp.fromURI(uri);
		} catch (IOException e) {
			ts = Timestamp.now();
		}
		MetaData md = MgMFactory.eINSTANCE.createMetaData();
		md.setVersion("");
		md.setTimestamp(ts);
		
		
		Transformation trans = manager.registerTransformation(atlmodule.getName(), uri, manager.userProvidedOrigin(), md, atl);
		
	
		
		if (!trans.getInouts().isEmpty()) {
			trans = (Transformation)manager.cloneResource(trans, null, md, true);
			
			trans.getInouts().clear();
			
		}
		
		/* Getting metamodels */
		// Get metamodels from comments (less value)
		Map<String,URI> commentmm = new HashMap<>();
		List<String> comments = atlmodule.getCommentsBefore();
		comments.addAll(atlmodule.getCommentsAfter());
		
		
		for (String c : comments) {
			Matcher m = CommentPattern.matcher(c);
			if (m.matches()) {
				String mmtype = m.group(1);
				String mmname = m.group(2).trim();
				String mmuri = m.group(3).trim();

				if ("nsURI".equals(mmtype)) {
					commentmm.put(mmname, URI.createURI(mmuri));
				} else if ("path".equals(mmtype)) {
					IWorkspaceRoot root = ResourcesPlugin.getWorkspace().getRoot();
					IResource res = root.findMember(mmuri);
					if (res == null)
						throw new ModelLoaderException(ATLTransformationLoader.class, "Member resource '" + mmuri + "' not found.");
					URI mmuriobj = URI.createFileURI(res.getRawLocation().toString());
					commentmm.put(mmname, mmuriobj);
				}
			}
		}
		
		// Get metamodels from launch configuration (more value)
		Map<String,URI> launchconfmm = null;
		try {
			launchconfmm = LaunchConfigurationReader.readLaunchConfiguration(uri);
		} catch (CoreException e) {
			throw new ModelLoaderException(this.getClass(), "Problem while reading ATL launch configurations: " + e.getMessage());
		}
		
		/* Load models */
		Set<String> keyset = new HashSet<>();
		keyset.addAll(launchconfmm.keySet());
		keyset.addAll(commentmm.keySet());
		
		
		Map<String,MetaModel> metamodels = new HashMap<>();
		for (String key : keyset) {
			MetaModel mm = null;
			
			// First solution : what has been put in the launch configuration
			URI lcmmuri = launchconfmm.get(key);
			if (lcmmuri != null)
				mm = tryRetrieving(manager, lcmmuri);
			
			// Second solution : what has been specified in the comments (/w @nsURI)
			URI cmmuri = commentmm.get(key);
			if (mm == null && cmmuri != null)
				mm = tryRetrieving(manager, cmmuri);
			
			// Last resort : using the name of the metamodel as key in the megamodel (you never know)
			if (mm == null) {
				ca.magic.processenactment.MgM.Resource r = manager.get(key);
				if (r != null && r instanceof MetaModel)
					mm = (MetaModel)r;
			}
			
			// If really nothing can be done, we'll just skip this one, hoping it is not actually used later in the transformation...
			if (mm != null)
				metamodels.put(key, mm);
		}
		
		MetaModel umlMetaModel = (MetaModel)manager.get(UMLModelLoader.UML_METAMODEL_NAME);
		
		/* Filling in attributes */
		for (OclModel in : atlmodule.getInModels()) {
			addMetaModel(manager, trans, in, Direction.IN, metamodels, umlMetaModel);
		}
		
		for (OclModel out : atlmodule.getOutModels()) {
			addMetaModel(manager, trans, out, Direction.OUT, metamodels, umlMetaModel);
		}
		
		return trans;
	}
	
	/**
	 * Load an ATL module from its URI.
	 * @param uri URI of the ATL module
	 * @return ATL Module object holding the content of the transformation
	 * @throws ModelLoaderException
	 */
	public static Module loadModule(URI uri) throws ModelLoaderException {
		/* Retrieving transformation file */
		String path = uri.toFileString();
		if (path == null)
			throw new ModelLoaderException(
				ATLTransformationLoader.class,
				"URI " + uri.toString() + " does not refer to a file."
			);
		
		/* Parsing ATL module */
		Module atlmodule = null;
		File file = new File(path);
		
		try {
			InputStream is = new FileInputStream(file);
			AtlParser parser = AtlParser.getDefault();
			EObject eos[] = parser.parseWithProblems(is);
			

			for (EObject eo : eos) {
				if (eo instanceof Module)
					atlmodule = (Module)eo;
				else if (eo instanceof Problem) {
					Problem p = (Problem)eo;
					throw new ModelLoaderException(
						ATLTransformationLoader.class,
						"Problem (" + p.getSeverity() + ") while parsing transformation " + path + ": " +
					    "at " + p.getLocation() + ": " +
						p.getDescription()
					);
				}
			}
		} catch (FileNotFoundException e) {
			throw new ModelLoaderException(
				ATLTransformationLoader.class,
				"Error while reading transformation " + path + ": " + e.getMessage()
			);
		} catch (ATLCoreException e) {
			throw new ModelLoaderException(
				ATLTransformationLoader.class,
				"Error while parsing transformation " + path + ": " + e.getMessage()
			);
		}
		
		if (atlmodule == null) {
			throw new ModelLoaderException(
				ATLTransformationLoader.class,
				"Module parsed from transformation " + path + " is null"
			);
		}
		
		
		return atlmodule;
	}

}
