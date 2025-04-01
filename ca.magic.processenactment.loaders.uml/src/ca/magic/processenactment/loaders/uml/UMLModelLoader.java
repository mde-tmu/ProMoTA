/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.uml;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.uml2.uml.NamedElement;
import org.eclipse.uml2.uml.UMLPackage;
import org.eclipse.uml2.uml.resource.UMLResource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;

/**
 * Model loader for loading UML models.
 */
public class UMLModelLoader implements IModelLoader {
	/**
	 * UML meta-model name.
	 */
	public static final String UML_METAMODEL_NAME = "UML";
	
	/**
	 * UML meta-model EPackage URI.
	 */
	public static final String UML_METAMODEL_URI = UMLPackage.eNS_URI;
	
	/**
	 * UML extension.
	 */
	public static final String UML_METAMODEL_VERSION = "5.0.0";
	
	/**
	 * UML file extension.
	 */
	public static final String UML_FILE_EXTENSION = UMLResource.FILE_EXTENSION;
	
	/**
	 * UML profiles (middle) extensions.
	 */
	public static final String UML_PROFILE_FILE_EXTENSION = "profile";
	
	/**
	 * UML meta-model.
	 */
	private MetaModel uml;
	
	/**
	 * Resource set.
	 */
	private ResourceSet rscset;

	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	@Override
	public String getName() {
		return UML_METAMODEL_NAME;
	}
	
	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	@Override
	public String getModelExtension() {
		return UML_FILE_EXTENSION;
	}

	/**
	 * Get the meta-model of the models this model loader can deal with.
	 * The meta-model create should not belong to any megamodel (so that it can be used by
	 * anyone).
	 * @return the meta-model
	 */
	@Override
	public MetaModel getCorrespondingMetaModel() {
		return uml;
	}
	
	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, UMLPackage.eNS_URI, UMLPackage.eINSTANCE);
		IModelLoader.registerExtension(resset, UMLResource.FILE_EXTENSION, UMLResource.Factory.INSTANCE);
		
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
			throw new ModelLoaderException(UMLModelLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		uml = IModelLoader.registerInMgM(manager, UML_METAMODEL_NAME, URI.createURI(UML_METAMODEL_URI), UML_METAMODEL_VERSION, ecoremm);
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
		
		String extension = parts[parts.length-1];
		return extension.equals(UML_FILE_EXTENSION);
	}

	/**
	 * Load the resource specified by the given URI
	 * @param uri URI of the resource
	 * @return the resource loaded (as an Ecore Resource)
	 * @throws ModelLoaderException
	 */
	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		return IModelLoader.load(rscset, uri);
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
		String fileName = uri.lastSegment();
		String parts[] = fileName.split("\\.");
		boolean isProfile = (parts.length > 2 && parts[parts.length-2].equals(UML_PROFILE_FILE_EXTENSION));
		String name = "";
		Resource r = load(uri);
		EObject eobj = null;
		
		if (r.getContents().size() > 0)
			eobj = r.getContents().get(0);
		
		if (eobj != null && eobj instanceof NamedElement) {
			name = ((NamedElement)eobj).getName();
		} else {
			if (isProfile) {
				String nameParts[] = Arrays.copyOfRange(parts, 0, parts.length-2);
				name = String.join(".", nameParts);
			} else
				name = fileName.substring(0, fileName.lastIndexOf('.'));
		}
		
		IModelLoader.checkExistence(manager, name, uri);
		
		Timestamp ts = null;
		try {
			ts = Timestamp.fromURI(uri);
		} catch (IOException io) {
			ts = Timestamp.now();
		}
		
		if (isProfile) {
			return manager.registerProfile(name, uri, manager.userProvidedOrigin(), manager.makeMetaData(null, ts), uml);
		} else {
			List<Profile> profiles = new ArrayList<>();
			if (eobj instanceof org.eclipse.uml2.uml.Model) {
				org.eclipse.uml2.uml.Model model = (org.eclipse.uml2.uml.Model)eobj;
				
				EList<org.eclipse.uml2.uml.Profile> profs = model.getAllAppliedProfiles();
				for (org.eclipse.uml2.uml.Profile p : profs) {
					Timestamp pts = null;
					try {
						pts = Timestamp.fromURI(uri);
					} catch (IOException io) {
						pts = Timestamp.now();
					}
					ca.magic.processenactment.MgM.Resource profileResource = manager.get(p.getName());
					Profile profile = null;
					if (profileResource == null)
						profile = manager.registerProfile(p.getName(), EcoreUtil.getURI(p), manager.userProvidedOrigin(), manager.makeMetaData(null, pts), uml);
					else
						profile = (Profile)profileResource;
					profiles.add(profile);
				}
			}
			
			return manager.registerUMLModel(name, uri, manager.userProvidedOrigin(), manager.makeMetaData(null, ts), uml, profiles);
		}
	}

}
