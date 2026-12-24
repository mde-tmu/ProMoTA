package ca.magic.traceability.analysis.handlers;


import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;

import java.util.Arrays;


import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.emf.common.util.URI;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.dialogs.ElementTreeSelectionDialog;
import org.eclipse.ui.handlers.HandlerUtil;
import org.eclipse.ui.model.BaseWorkbenchContentProvider;
import org.eclipse.ui.model.WorkbenchLabelProvider;

import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.traceabilitySupport.loader.TraceLoader;
import ca.magic.traceability.analysis.Visualization.Visualization;

import org.eclipse.jface.window.Window;

/**
 * Our sample handler extends AbstractHandler, an IHandler base class.
 * @see org.eclipse.core.commands.IHandler
 * @see org.eclipse.core.commands.AbstractHandler
 */
public class IntentTraceabilityAnalysisHandler extends AbstractHandler {

	@Override
	public Object execute(ExecutionEvent event) throws ExecutionException {
		IWorkbenchWindow window = HandlerUtil.getActiveWorkbenchWindowChecked(event);
		ElementTreeSelectionDialog dialog = new ElementTreeSelectionDialog(
				window.getShell(), 
			    new WorkbenchLabelProvider(), 
			    new BaseWorkbenchContentProvider()
			);
			dialog.setInput(ResourcesPlugin.getWorkspace().getRoot());
			dialog.setAllowMultiple(true);
			dialog.setTitle("Intent Based Traceability Analysis");
			
			
			// user pressed cancel
			if (dialog.open() != Window.OK) {
			        return false;
			}
			
			
			if(dialog.getResult() != null){
			
			String fullPath = ResourcesPlugin.getWorkspace().getRoot().getLocation().toString();
			URI[] traceUris = new URI[200] ;
			for(int i =0; i< dialog.getResult().length; i++){
				traceUris[i] = URI.createFileURI(fullPath+"/"+dialog.getResult()[i].toString().substring(2));
					
			}
				
				try{
				TraceLoader TL = new TraceLoader();
				
				for(int i=0; i<traceUris.length; i++){
					if(traceUris[i] != null){
						TL.createStringMap(traceUris[i]);
					}
					
	
				}
				
				Visualization dot = new Visualization();
				String dotresult = dot.build();
				IPath wproot = ResourcesPlugin.getWorkspace().getRoot().getLocation().makeAbsolute();
				System.out.println("DOTRESULT ----------> : " +dotresult);
				try {
					Files.write(wproot.append("VisIntents.dot").toFile().toPath(),Arrays.asList(dotresult.split("\n")), Charset.forName("UTF-8"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
				} catch(ModelLoaderException e){
					
				}
				
			}
							
	
		return null;
	}
	
}
