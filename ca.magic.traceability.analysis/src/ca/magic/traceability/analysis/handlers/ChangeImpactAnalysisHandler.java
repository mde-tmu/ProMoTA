package ca.magic.traceability.analysis.handlers;


import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.jface.viewers.LabelProvider;
import org.eclipse.jface.window.Window;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.dialogs.ElementListSelectionDialog;
import org.eclipse.ui.dialogs.ElementTreeSelectionDialog;
import org.eclipse.ui.handlers.HandlerUtil;
import org.eclipse.ui.model.BaseWorkbenchContentProvider;
import org.eclipse.ui.model.WorkbenchLabelProvider;
import org.eclipse.uml2.uml.NamedElement;
import org.eclipse.uml2.uml.UMLPackage;
import org.eclipse.uml2.uml.resource.UMLResource;

import Trace.AcceleoTraceLink;
import Trace.TraceLink;
import Trace.TracePackage;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMIResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.traceabilitySupport.loader.TraceLoader;
import ca.magic.traceability.analysis.Visualization.GTraceVisualizer;
import ca.magic.traceability.analysis.Visualization.Visualization;
import ca.magic.processenactment.enacter.processmodel.atlhandler.ATLTransformationHandler;

public class ChangeImpactAnalysisHandler extends AbstractHandler{
	
	private ResourceSet ressetG = new ResourceSetImpl();
	private ResourceSet rscset;
	private List<Object> elementList = new ArrayList<>();
	private static Map <String, HashMap<String, String>> traceMap = TraceLoader.getStringMap();
	private ArrayList<TraceLink> traceLinks = new ArrayList();
	private ArrayList<AcceleoTraceLink> acceleoTraceLinks = new ArrayList();
	
	private void loadModels(ExecutionEvent event) throws ExecutionException {
		IWorkbenchWindow window = HandlerUtil.getActiveWorkbenchWindowChecked(event);
		ElementTreeSelectionDialog dialog = new ElementTreeSelectionDialog(
			window.getShell(), 
		    new WorkbenchLabelProvider(), 
		    new BaseWorkbenchContentProvider()
		);
		dialog.setInput(ResourcesPlugin.getWorkspace().getRoot());
		dialog.setAllowMultiple(true);
		dialog.setTitle("Change Impact Traceability Analysis");
		
		
		// user pressed cancel
		if (dialog.open() != Window.OK) {
	        return;
		}
		
		if(dialog.getResult() != null){
		
			String fullPath = ResourcesPlugin.getWorkspace().getRoot().getLocation().toString();
			ArrayList<URI> traceUris = new ArrayList();
			for(int i =0; i< dialog.getResult().length; i++){
				traceUris.add(URI.createFileURI(fullPath+"/"+dialog.getResult()[i].toString().substring(2)));	
			}
			
			try {
				loadTraces(traceUris);
			} catch (ModelLoaderException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	private void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, TracePackage.eNS_URI, TracePackage.eINSTANCE);
		IModelLoader.registerExtension(resset, "ecore", new XMIResourceFactoryImpl());
		
		rscset = resset;
	}
	
	private void loadTraces(ArrayList<URI> traceUris) throws ModelLoaderException {
		registerResource(ressetG);
		traceLinks.clear();
		acceleoTraceLinks.clear();

		for (URI uri : traceUris) {
			Resource r = IModelLoader.load(rscset, uri);
			for (EObject eo : r.getContents()) {
				// We want to ignore TraceLinkSet values.
				if (eo instanceof TraceLink) {
					EObject sourceObject = ((TraceLink)eo).getSourceElements().get(0);
	//				EcoreUtil.resolveAll(sourceObject);
					
					EList<EObject> contents = sourceObject.eContents();
					URI source = EcoreUtil.getURI(sourceObject);
					
					traceLinks.add((TraceLink)eo);
				}
				
				if (eo instanceof AcceleoTraceLink) {
					String sourcePath = ((AcceleoTraceLink)eo).getSourceTag();
					acceleoTraceLinks.add((AcceleoTraceLink)eo);
					
				}
			}
		}
		
		System.out.println();
	}
	
	private TraceLink traceLinkFromUri(URI uri) {
		for (TraceLink tl : traceLinks) {
			if (EcoreUtil.getURI(tl.getSourceElements().get(0)).equals(uri)) {
				return tl;
			}
		}
		
		return null;
	}

	@Override
	public Object execute(ExecutionEvent event) throws ExecutionException {IWorkbenchWindow window = HandlerUtil.getActiveWorkbenchWindowChecked(event);
		loadModels(event);
		
		elementList = new ArrayList<>();
		ElementListSelectionDialog dialog =
			    new ElementListSelectionDialog(window.getShell(), new LabelProvider());
			dialog.setTitle("Change Impact Analysis");
		
		ArrayList<String> alreadyAdded = new ArrayList<>();
			
		Set<URI> imodels = 	ATLTransformationHandler.getInModels();
		
		for(URI input : imodels){
			IModelLoader.registerMetaModel(ressetG, UMLPackage.eNS_URI, UMLPackage.eINSTANCE);
			IModelLoader.registerExtension(ressetG, UMLResource.FILE_EXTENSION, UMLResource.Factory.INSTANCE);
			rscset = ressetG;
			Resource res = null;
			
			URI ecoreuri = URI.createFileURI("/Users/marko/eclipse-workspaces/iot-case-study/IoTCaseStudy/Metamodels-Jun26/contikiOS.ecore");
			Resource ecorePackageResource = rscset.getResource(ecoreuri, true);
			EPackage ecorePackage = (EPackage)ecorePackageResource.getContents().get(0);
			String nsuri = ecorePackage.getNsURI();
			System.out.println(nsuri);
			rscset.getResource(ecoreuri, true);
//			IModelLoader.registerMetaModel(rscset, nsuri, ecorePackage.getEFactoryInstance());
			IModelLoader.registerMetaModel(rscset, nsuri, ecorePackage);
			
			ecoreuri = URI.createFileURI("/Users/marko/eclipse-workspaces/iot-case-study/IoTCaseStudy/Metamodels-Jun26/PIM.ecore");
			ecorePackageResource = rscset.getResource(ecoreuri, true);
			ecorePackage = (EPackage)ecorePackageResource.getContents().get(0);
			nsuri = ecorePackage.getNsURI();
			System.out.println(nsuri);
			rscset.getResource(ecoreuri, true);
			IModelLoader.registerMetaModel(rscset, nsuri, ecorePackage);
			
			ecoreuri = URI.createFileURI("/Users/marko/eclipse-workspaces/iot-case-study/IoTCaseStudy/Metamodels-Jun26/tinyos_metamodel.ecore");
			ecorePackageResource = rscset.getResource(ecoreuri, true);
			ecorePackage = (EPackage)ecorePackageResource.getContents().get(0);
			nsuri = ecorePackage.getNsURI();
			System.out.println(nsuri);
			rscset.getResource(ecoreuri, true);
			IModelLoader.registerMetaModel(rscset, nsuri, ecorePackage);

			
			System.out.println(nsuri);
			res = rscset.getResource(input, true);
			System.out.println("Loaded " + input);
			EObject eo = null;
			if(res.getContents().size()>0){
			 eo = res.getContents().get(0);
			
			}
			
			if (eo != null && eo instanceof NamedElement) {
				
			}
			
			if (eo instanceof org.eclipse.uml2.uml.Model) {
				org.eclipse.uml2.uml.Model model = (org.eclipse.uml2.uml.Model)eo;
				
				if(model.getOwnedElements().size()>0){
					for(org.eclipse.uml2.uml.Element e : model.getOwnedElements() ){
						
						elementList.add(e);
						
					}
					
				}
			}
			if (res instanceof XMIResource) {
//				elementList.add(res);
				System.out.println("Loading");
				Iterator<EObject> i = res.getAllContents();
				while (i.hasNext()) {
					EObject o = i.next();
					System.out.println(o);
					String name = o.eClass().getName();
					
					boolean fresh = true;
					for (String n : alreadyAdded) {
						if (n.equals(name)) {
							fresh = false;
						}
					}
					
					if (fresh) {
						elementList.add(name);
						alreadyAdded.add(name);
					}
				}
			}
		}
		
		for (TraceLink tl : traceLinks) {
			URI sourceUri = EcoreUtil.getURI(tl.getSourceElements().get(0));
					
			if (sourceUri.toString().contains(".pim")) {
				elementList.add(sourceUri);
			}
		}
		
//		System.out.println("\n"
//				+ "Impacted: file:/WSNIoT/Models/My_save.pim#//@direct.0\n"
//				+ "Impacted: file:/WSNIoT/Models/Arduino.psm#/\n"
//				+ "Impacted: file:/WSNIoT/Models/SystemDiagram.psmm#/3\n"
//		);
		
		dumpTraceMap();
		
		dialog.setElements(elementList.toArray());
		
		if (dialog.open() != Window.OK) {
	        return false;
		}
		
		if(dialog.getResult().length>0){
			URI sourceUri = (URI) dialog.getResult()[0];
			ArrayList<URI> nextLinks = new ArrayList<>();
			nextLinks.add(sourceUri);
			
			while (nextLinks.size() > 0) {
				URI nextUri = nextLinks.remove(0);
				TraceLink nextLink = traceLinkFromUri(nextUri);
				
				System.out.println("Impacted: " + nextUri.toString().replace("/Users/marko/eclipse-workspaces/wsn-iot/", "/"));
				
				if (nextLink != null) {
					for (EObject target : nextLink.getTargetElements()) {
						URI targetUri = EcoreUtil.getURI(target);
						nextLinks.add(targetUri);
					}
				}
			}
			
			
//			if(dialog.getResult()[0] instanceof org.eclipse.uml2.uml.Element) {
//				// Impact at MM level
//				
//				for(String s : traceMap.keySet())
//				{
//					System.out.println("Element from Trace MAP..." +s);
//					System.out.println("Element from User Dialog..." +((org.eclipse.uml2.uml.Element)dialog.getResult()[0]).getAppliedStereotypes().get(0).getName());
//					if(s.contains(((org.eclipse.uml2.uml.Element)dialog.getResult()[0]).getAppliedStereotypes().get(0).getName())){
//						System.out.println("************************************************************ ");
//						System.out.println("************************************************************ ");
//						System.out.println("************************************************************ ");
//						System.out.println("Element is Impactful at the MM level and its Type is: "+((org.eclipse.uml2.uml.Element)dialog.getResult()[0]).getAppliedStereotypes().get(0).getName());
//						
//						if(s.contains(((org.eclipse.uml2.uml.Element)dialog.getResult()[0]).toString())){
//							System.out.println("************************************************************ ");
//							System.out.println("************************************************************ ");
//							System.out.println("************************************************************ ");
//							System.out.println("Element is Impactful at the Model level");
//							System.out.println("The impacted elements are........."+traceMap.get(s));
//							
//						} else{
//							System.out.println("************************************************************ ");
//							System.out.println("************************************************************ ");
//							System.out.println("************************************************************ ");
//							System.out.println("No impact at the Model level");
//						}
//						//break;
//					} else{
//						System.out.println("************************************************************ ");
//						System.out.println("************************************************************ ");
//						System.out.println("************************************************************ ");
//						System.out.println("No impact at the MM level");
//					}
//				}
//			}
		}
								
		return null;
	}
	
	private void dumpTraceMap() {
		GTraceVisualizer viz = new GTraceVisualizer(traceLinks, acceleoTraceLinks);
		viz.generateGraphviz();
	}
}
