package ca.magic.processenactment.loaders.java;



import java.io.IOException;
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
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.java.JavaPackage;
import org.eclipse.emf.java.util.JavaPackageResourceFactoryImpl;
import org.eclipse.emf.java.util.JavaResourceFactoryImpl;
import org.eclipse.emf.java.*;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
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





public class JavaLoader  implements ITransformationLoader {
	
	
	
	
public static final String JAVA_METAMODEL_NAME = "JAVA" ;
	
	public static final String JAVA_METAMODEL_URI = JavaPackage.eNS_URI ;
	
	public static final String JAVA_METAMODEL_VERSION = "2.6.0"; 
	
	public static final String JAVA_FILE_EXTENSION = "java" ; 
	
	public static final String PROFILE_REF = "profile";
	
	private MetaModel java ; 
	
	
	private ResourceSet rscset;
	
	@Override
	public String getName() {
		return JAVA_METAMODEL_NAME;
	}
	 
	
	@Override
	public String getModelExtension() {
		return JAVA_FILE_EXTENSION;
	}

	
	@Override
	public MetaModel getCorrespondingMetaModel() {
		return java;
	}
	
	
	private static final Pattern CommentPattern = Pattern.compile("\\s*//\\s*@(nsURI|path)\\s+([^=]+)=(.+)");
	
	
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, JavaPackage.eNS_URI, JavaPackage.eINSTANCE);
	    IModelLoader.registerExtension(resset,JAVA_FILE_EXTENSION,new JavaResourceFactoryImpl());
	    IModelLoader.registerExtension(resset,"packages",new JavaPackageResourceFactoryImpl());
		rscset = resset;
		

	}
	
	
	
	@Override
	public void registerMetamodel(MgMManager manager) throws ModelLoaderException {
		ca.magic.processenactment.MgM.Resource mm = manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		
		if (mm == null || !(mm instanceof MetaModel))
			throw new ModelLoaderException(JavaLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		java = IModelLoader.registerInMgM(manager, JAVA_METAMODEL_NAME, URI.createURI(JAVA_METAMODEL_URI), JAVA_METAMODEL_VERSION, ecoremm);
	}
	
	
	
	@Override
	public boolean isConform(URI uri) {
		String fileName = uri.lastSegment();
		String parts[] = fileName.split("\\.");
		
		if (parts.length < 2)
			return false;
		
		return parts[parts.length-1].equals(JAVA_FILE_EXTENSION);
	}
	
	
	

	
	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		
		
		return IModelLoader.load(rscset, uri);
	}
	
	
	
	
	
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
	
	
	
	private void addMetaModel(MgMManager manager, Transformation trans, String ref, String mmref, Direction dir, Map<String,MetaModel> metamodels, MetaModel umlMetaModel) throws ModelLoaderException {
		if (mmref.equalsIgnoreCase(PROFILE_REF))
			return;
		
		MetaModel mm = metamodels.get(mmref);
		
		if (mm == null)
			throw new ModelLoaderException(this.getClass(), "Meta-model reference '" + mmref + "' be cannot mapped to any metamodel.");
		
		if (mm instanceof Profile) {
			List<Profile> profiles = new ArrayList<>();
			profiles.add((Profile)mm);
			manager.registerInOutUML(trans, ref, mmref, dir, umlMetaModel, profiles);
		} else
		
			manager.registerInOut(trans, ref, mmref, dir, mm);
	}
	
	
	
	
	
	@Override
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI nuri) throws ModelLoaderException {
		
		URI uri = IModelLoader.normalize(nuri) ; 
		
		
		    Resource r = load(uri) ; 
		
		EObject javaObject = r.getContents().get(0) ;
		
		
		     JCompilationUnit javaClass = null ;
		     String name = "" ;
		     
		        if(javaObject instanceof JCompilationUnit){
		        	
		        	    javaClass = (JCompilationUnit) javaObject ;
		        	    name = javaClass.getName() ;
		        }
		        
		        
		   if(javaClass ==null || name ==null) {
			   
			   throw new ModelLoaderException(JavaLoader.class, "Illformed java specification.");
		   }
		   
		   
		   
		   
		   
		   
		   
		   
		   
		
		  System.out.println("Java resource : " +javaClass);
		
		IModelLoader.checkExistence(manager, name, uri);
		
		
		// Generate meta-data
				Timestamp ts = null;
				try {
					ts = Timestamp.fromURI(uri);
				} catch (IOException io) {
					ts = Timestamp.now();
				}
				MetaData md = manager.makeMetaData(null, ts);
		
		
		
		Transformation trans = manager.registerTransformation(name, uri, manager.userProvidedOrigin(), md, java);
		  
		
		if (!trans.getInouts().isEmpty()) {
			trans = (Transformation)manager.cloneResource(trans, null, md, true);
			trans.getInouts().clear();
		}
		
		Map<String,URI> commentmm = new HashMap<>();
		String comments = javaClass.getComment();
		
		    String[] commentParts = comments.split("--") ;
		
		
		System.out.println("Comments : " +comments);
		System.out.println("Comments Parts : " +commentParts);
		
		     
		for(String cmm : commentParts ) {
		
			Matcher m = CommentPattern.matcher(cmm);

			if (m.find()) {
				String mmtype = m.group(1);
				String mmname = m.group(2).trim();
				String mmuri = m.group(3).trim();

				if ("nsURI".equals(mmtype)) {
					commentmm.put(mmname, URI.createURI(mmuri));
					
				} else if ("path".equals(mmtype)) {
					
					
					IWorkspaceRoot root = ResourcesPlugin.getWorkspace().getRoot();
					IResource res = root.findMember(mmuri);
					if (res == null)
						throw new ModelLoaderException(JavaLoader.class, "Member resource '" + mmuri + "' not found.");
					URI mmuriobj = URI.createFileURI(res.getRawLocation().toString());
					commentmm.put(mmname, mmuriobj);
					
				}
			}
		}
			
			Set<String> keyset = new HashSet<>();
			keyset.addAll(commentmm.keySet());
	 		
			
			Map<String,MetaModel> metamodels = new HashMap<>();
			MetaModel umlMetaModel = (MetaModel)manager.get(UMLModelLoader.UML_METAMODEL_NAME);
			
			for (String key : keyset) {
				MetaModel mm = null;
				
				
				// Second solution : what has been specified in the comments (/w @nsURI)
				URI cmmuri = commentmm.get(key);
				if (mm == null && cmmuri != null)
					mm = tryRetrieving(manager, cmmuri);
				
				// Last resort : using the name of the metamodel as key in the megamodel (you never know)
				if (mm == null) {
					ca.magic.processenactment.MgM.Resource resourc = manager.get(key);
					if (resourc != null && resourc instanceof MetaModel)
						mm = (MetaModel)resourc;
				}
				
				// If really nothing can be done, we'll just skip this one, hoping it is not actually used later in the transformation...
				if (mm != null)
					metamodels.put(key, mm);
				
				
				addMetaModel(manager, trans, key, key, Direction.IN, metamodels, umlMetaModel);
			}
		
			
		
		return trans;
		
	}
	
	

}
