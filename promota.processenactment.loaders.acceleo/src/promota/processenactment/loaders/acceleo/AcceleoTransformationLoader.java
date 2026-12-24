/**
 * Acceleo support for MAPLE-T.
 * @author Marko Mijalkovic
 */
package ca.magic.processenactment.loaders.acceleo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.acceleo.internal.parser.compiler.AcceleoParser;
import org.eclipse.acceleo.model.mtl.MtlPackage;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMILoadImpl;
import org.eclipse.m2m.atl.common.OCL.OclModel;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ITransformationLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;
import ca.magic.processenactment.loaders.ecore.EcoreModelLoader;

@SuppressWarnings("restriction")
public class AcceleoTransformationLoader implements ITransformationLoader {
	public static final String ACCELEO_METAMODEL_NAME = "Acceleo";
	public static final String ACCELEO_FILE_EXTENSION = "mtl";
	public static final String ACCELEO_METAMODEL_URI = MtlPackage.eNS_URI;
	// Version 3.0 is taken from the value of eNS_URI.
	public static final String ACCELEO_METAMODEL_VERSION = "3.0";
	
	/**
	 * Alias expected for a profile.
	 */
	public static final String PROFILE_REF = "profile";
	
	/**
	 * The Acceleo MetaModel.
	 */
	private MetaModel mtl;
	
	@Override
	public String getName() {
		return "Acceleo";
	}

	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, ACCELEO_METAMODEL_URI, MtlPackage.eINSTANCE);

		// TODO resset is unused.
	}

	@Override
	public void registerMetamodel(MgMManager manager) throws ModelLoaderException {
		// Temporarily disable, for a paper.
//		if (true) {
//			return;			
//		}
		
		ca.magic.processenactment.MgM.Resource mm = manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		
		if (mm == null || !(mm instanceof MetaModel))
			throw new ModelLoaderException(AcceleoTransformationLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		mtl = IModelLoader.registerInMgM(manager, ACCELEO_METAMODEL_NAME, URI.createURI(ACCELEO_METAMODEL_URI), ACCELEO_METAMODEL_VERSION, ecoremm);
	}

	@Override
	public boolean isConform(URI uri) {
		String fileName = uri.lastSegment();
		String parts[] = fileName.split("\\.");
		
		if (parts.length < 2)
			return false;
		
		// Check for java acceleo entry files.
		return parts[parts.length-1].equals(".java");
	}

	@Override
	public String getModelExtension() {
		return ACCELEO_FILE_EXTENSION;
	}

	@Override
	public MetaModel getCorrespondingMetaModel() {
		return mtl;
	}

	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		// This is not needed for the loader.
		// TODO: Check whether the load function can just be removed altogether from the interface.
		throw new ModelLoaderException("AcceleoTransformationLoader.load(..) is unimplemented");
	}

	@Override
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException { 
		String tName = uri.lastSegment().replace(".java$", "");
		Transformation trans = manager.registerTransformation(tName, uri, manager.userProvidedOrigin(), null, mtl);

		Path path = Paths.get(uri.toFileString().replace(".java", ".mtl"));

		String contents;
		try {
			contents = Files.readString(path);	
		} catch (IOException e) {
			throw new ModelLoaderException("Couldn't read " + path);
		}

		String[] lines = contents.split("\n");
		String mmname = null;
		for (String line : lines) {
			Pattern pattern = Pattern.compile("\\[\\s*module\\s+\\w+\\s*\\(\\s*'(.*)'\\s*\\)\\s*\\]");
			Matcher matcher = pattern.matcher(line);
			if (matcher.find()) {
				mmname = matcher.group(1);
				break;
			}
		}

		if (mmname == null) {
			throw new ModelLoaderException("Couldn't find [module ...] in acceleo file");
		}
		
		MetaModel mm = tryRetrieving(manager, URI.createURI(mmname));
		
		// Try to resolve NSURIs by comparing to NSURIs of existing models.
		if (mm == null && mmname.startsWith("http")) {
			for (ca.magic.processenactment.MgM.Resource r : manager.getMegaModel().getResources()) {
				if (r instanceof MetaModel) {
					MetaModel rmm = (MetaModel)r;
					URI rmmuri = rmm.getUri();
					
					if (!rmmuri.isFile()) {
						continue;
					}
					
					ResourceSet resourceSet = new ResourceSetImpl();
					resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("ecore", new EcoreResourceFactoryImpl());
					Resource res = resourceSet.getResource(rmmuri, true);
					// TODO: What if the model isn't ecore?
					String nsuri = ((EPackage)res.getContents().get(0)).getNsURI();
					
					if (nsuri.equals(mmname)) {
						mm = rmm;
						break;
					}
				}
			}
		}

		manager.registerInOut(trans, "IN", "analog", Direction.IN, mm);

		return trans;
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
}