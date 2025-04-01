/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/

package ca.magic.processenactment.traceabilitySupport.loader;

import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;
import Trace.TracePackage;
import Trace.TraceLink;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.ENamedElement;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.uml2.uml.NamedElement;
import org.eclipse.uml2.uml.Class;




/**
 * Model loader for loading Trace models.
 */
public class TraceLoader implements IModelLoader {
	
	/**
	 * Trace meta-model name.
	 */
	public static final String Trace_METAMODEL_NAME = "LTrace";
	
	/**
	 * Trace meta-model EPackage URI.
	 */
	public static final String Trace_METAMODEL_URI = "http://www.magic.ca/ProcessEnactment/LTrace";

	
	/**
	 * Version of the meta-model.
	 */ 
	public final static String Trace_METAMODEL_VERSION = "0.1";
	
	/**
	 * Meta-model.
	 */
	private MetaModel metamodel;
	
	/**
	 * Resource set (for loading purposes).
	 */
	private ResourceSet rscset;
	
	private ResourceSet ressetG = new ResourceSetImpl();
	
	
	/**
	 * Map of all Trace links.
	 */
	
	private HashMap<EObject,HashMap<Intent, EObject>> globalMap = new HashMap<EObject,HashMap<Intent, EObject>>();
	
	
	private static HashMap<String, HashMap<String, String>>  toStringMap = new HashMap<String, HashMap<String, String>>() ;
	
	public static class Intent{
		String intent; 
		String subIntent;
		 Intent(String intent, String subIntent){
			 this.intent = intent;
			 this.subIntent = subIntent ;
		 }
		 
		public String getIntentContent(){
			return intent;
		}
		public String getSubIntentContent(){
			return subIntent;
		}
	}
	
	
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, TracePackage.eNS_URI, TracePackage.eINSTANCE);
		IModelLoader.registerExtension(resset, "ecore", new XMIResourceFactoryImpl());
		
		rscset = resset;
		
	}

	@Override
	public void registerMetamodel(MgMManager manager) throws ModelLoaderException {
			ca.magic.processenactment.MgM.Resource mm = manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		
		if (mm == null || !(mm instanceof MetaModel))
			throw new ModelLoaderException(TraceLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		metamodel = IModelLoader.registerInMgM(manager, Trace_METAMODEL_NAME, URI.createURI(Trace_METAMODEL_URI), Trace_METAMODEL_VERSION, ecoremm);
		

	
		

		
		  
	}

	@Override
	public boolean isConform(URI uri) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return Trace_METAMODEL_NAME;
	}

	@Override
	public String getModelExtension() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public MetaModel getCorrespondingMetaModel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		
		registerResource(ressetG);
		return IModelLoader.load(rscset, uri);
	}

	@Override
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	public void parseAllTraces(URI ...uris) throws ModelLoaderException{
		for(URI uri : uris){
			globalMap.putAll(parseTrace(uri));
		}
	}
	
	public HashMap<EObject, HashMap<Intent, EObject>> getTraceMap(){
		return globalMap;
	}
	
	public void createStringMap(URI ...uris) throws ModelLoaderException{
		
		parseAllTraces(uris);
		
	
		
		for(EObject obj : globalMap.keySet()){
		
			HashMap<String, String> valueMap = new HashMap<String, String>();

			
			for (Intent intent : globalMap.get(obj).keySet()){
				
				StringBuffer targetValue = new StringBuffer();
				for(EObject target :  globalMap.get(obj).values()){
					EClass eClass2 = ((EObject)target).eClass();
					EList<EStructuralFeature> local_fieldL2 = eClass2.getEStructuralFeatures();
					
					if(target instanceof ENamedElement){
						targetValue.append(":"+((ENamedElement)target).getName());
						
					} else if(target instanceof NamedElement){
						targetValue.append(":"+((NamedElement)target).getName());
					} else{
						targetValue.append(":"+target.eClass().getName());				
					}
					
					
					if(local_fieldL2 != null || !local_fieldL2.isEmpty()){
						for (EStructuralFeature local_field2 : local_fieldL2) {
							targetValue.append(":"+local_field2.getName());
						if(local_field2 instanceof EAttribute){
							targetValue.append(":"+((EAttribute)local_field2).getName());
						}
						
						}
					}
					
					 	
				}
				
				valueMap.put(intent.getIntentContent()+" : "+intent.getSubIntentContent()
				,targetValue.toString());
			}
			
			StringBuffer sourceValue = new StringBuffer();
			
			if(obj instanceof ENamedElement){
				sourceValue.append(":"+((ENamedElement)obj).getName());
				
			} else if(obj instanceof NamedElement){
				sourceValue.append(":"+((NamedElement)obj).getName());
				
			} else{
				sourceValue.append(":"+obj.eClass().getName());				
			}
			
			
			EClass eClass = ((EObject)obj).eClass();
			EList<EStructuralFeature> local_fieldL = eClass.getEStructuralFeatures();
			
			if(local_fieldL != null || !local_fieldL.isEmpty()){
				
				for (EStructuralFeature local_field : local_fieldL) {
					sourceValue.append(":"+local_field.getName());	
					
				if(local_field instanceof EAttribute){
					sourceValue.append(":"+((EAttribute)local_field).getName());
				}
				sourceValue.append(":"+((EObject)obj).eGet(local_field));
				}
				}
			
			toStringMap.put(sourceValue.toString(), valueMap);
		}
		
	}
	
	public static HashMap<String, HashMap<String, String>> getStringMap(){
		return toStringMap ;
	}
	
	
	
	public HashMap<EObject, HashMap<Intent, EObject>> parseTrace(URI LtraceURI) throws ModelLoaderException{
		
		HashMap<EObject, HashMap<Intent, EObject>> traceMap = new HashMap<EObject, HashMap<Intent, EObject>>() ;
		Resource r = load(LtraceURI);
		List<TraceLink> traceLinksList = new ArrayList<TraceLink>();
	    
		for(EObject eobj : r.getContents()){
			if(eobj instanceof TraceLink){
				traceLinksList.add((TraceLink)eobj);
			}
		}
		
		for(TraceLink tl : traceLinksList){
			HashMap<Intent, EObject> value = new HashMap<Intent, EObject>();
			value.put(new Intent(tl.getIntent(),tl.getSubIntent()), tl.getTargetElements().get(0));
			for(EObject source : tl.getSourceElements()){
				traceMap.put(source, value);
			}
		}
		
		
		return traceMap;
	}

}
