package ca.magic.processenactment.process.handler;

import ca.magic.processenactment.enacter.processmodel.handlers.AbstractTransformationProcessModelHandler;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.process.ModelValue;
import ca.magic.processenactment.process.Parameter;
import ca.magic.processenactment.process.Process;
import ca.magic.processenactment.process.Value;
import ca.magic.processenactment.process.loader.ProcessLoader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;

import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.ecore.EObject;

public class ProcessHandler extends AbstractTransformationProcessModelHandler {
	private Process processRsc = null;
	private ProcessBuilder processBuilder = null;

	public ProcessHandler() {
		super(true);
	}

	@Override
	public void execute(IProgressMonitor monitor) throws Exception {
		java.lang.Process process = processBuilder.start();
		int exitCode = process.waitFor();
		
		if (exitCode != 0) {
			String cmdString = "Executed command:" + String.join(" ", processRsc.compose());
			String logString = readStream(process.getInputStream());
			String errString = readStream(process.getErrorStream());
			throw new Exception("Error while executing process '" + processRsc.getName() + "': \n" + cmdString + "\n" + logString + "\n" + errString);
		}
	}
	
	@Override
	public void initialize(MgMManager manager, Resource resource, Map<String,Object> parameters) throws Exception {
		super.initialize(manager, resource, parameters);
		
		// Initialize the resource
		if (resource instanceof Model) {
			Model m = (Model)resource;
			ProcessLoader pl = (ProcessLoader) ModelLoaderFactory.defaultFactory().getModelLoader(ProcessLoader.class);
			org.eclipse.emf.ecore.resource.Resource rsc = pl.load(m.getUri());
			EObject eobj = rsc.getContents().get(0);
			
			if (eobj instanceof Process) {
				processRsc = (Process) eobj;
			}
		}
		
		if (processRsc == null)
			throw new Exception("Invalid process to handle.");
		
		// Set up in/outs
		for (InOut io : getInOuts()) {
			for (Parameter param : processRsc.getParameters()) {
				Value val = param.getValue();
				if (val instanceof ModelValue) {
					ModelValue model = (ModelValue)val;
					if (model.getModelReference().equals(io.modelReference))
						model.setModel(io.modelUri);
				}
			}
		}
		
		// Create the builder
		processBuilder = null;
		processBuilder = new ProcessBuilder(processRsc.compose());
		processBuilder.directory(ResourcesPlugin.getWorkspace().getRoot().getRawLocation().toFile());
	}
	
	private static String readStream(InputStream stream) throws IOException {
		StringBuilder string = new StringBuilder();
		BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
		String line = null;
		while ((line = reader.readLine()) != null) {
			string.append("  ");
			string.append(line);
			string.append("\n");
		}
		return string.toString();
	}

}
