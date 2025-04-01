package ca.magic.processenactment.enacter.processmodel.javahandler;



import java.io.File;

import java.util.HashMap;

import java.util.Map;

import java.util.Arrays;
import java.net.URLClassLoader;
import java.net.URL;
import java.lang.reflect.Method;



import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.java.*;



import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.processmodel.handlers.AbstractTransformationProcessModelHandler;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.loaders.java.JavaLoader;


import javax.tools.JavaCompiler ;
import javax.tools.JavaCompiler.CompilationTask;
import javax.tools.ToolProvider;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;


public class JavaHandler extends AbstractTransformationProcessModelHandler{
	
	
	private JCompilationUnit jcompil = null;
	org.eclipse.emf.ecore.resource.Resource rsc = null ;
	
	public JavaHandler() {
		
		  super(true) ;
	}
	
	
	@Override
	public void execute(IProgressMonitor monitor) throws Exception {

		String path = rsc.getURI().toFileString();
		
		File fileToCompile = new File(path) ;
		
		
		// set the Java Home
		// Please change this to your JDK path
		System.setProperty("java.home", "C:\\Program Files\\Java\\jdk1.8.0_161");
		JavaCompiler compiler =ToolProvider.getSystemJavaCompiler();
		
		
		StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
		
		File parentDirectory = fileToCompile.getParentFile();
		
		fileManager.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(parentDirectory));
        Iterable<? extends JavaFileObject> compilationUnits = fileManager.getJavaFileObjectsFromFiles(Arrays.asList(fileToCompile));
        
        //set the class Path of your java programs
        //Change below code to match your java program as well as its dependencies
       
        fileManager.setLocation(
        	    StandardLocation.CLASS_PATH, 
        	    Arrays.asList( new File("./createNSDInf.createNSDInfo.java"),new File ( "./org.eclipse.epsilon.eol.dt_1.4.0.201611012202.jar" ) ,new File ( "./org.eclipse.epsilon.eol.engine_1.4.0.201611012202.jar" ) ,new File ( "./org.eclipse.epsilon.etl.engine_1.4.0.201611012202.jar" ), new File("./org.eclipse.uml2.uml_5.3.0.v20170605-1616.jar"), new File("./org.eclipse.epsilon.common_1.4.0.201611012202.jar"), new File("./org.eclipse.epsilon.emc.uml_1.4.0.201611012202.jar"),new File ("./org.eclipse.epsilon.emc.emf_1.4.0.201611012202.jar" ) ,  new File ( "./org.eclipse.epsilon.erl.engine_1.4.0.201611012202.jar" ), new File ( "./org.antlr.runtime_3.2.0.v201101311130.jar" ),new File ( "./org.eclipse.epsilon.common.dt_1.4.0.201611012202.jar" ),new File ( "./org.eclipse.core.runtime_3.12.0.v20160606-1342.jar" ),new File("./org.eclipse.emf.ecore_2.14.0.v20171203-1459.jar"), new File("./org.eclipse.emf.common_2.14.0.v20171203-1459.jar"), new File("./org.eclipse.uml2.common_2.1.0.v20170605-1616.jar"), new File("./org.eclipse.emf.ecore.xmi_2.14.0.v20171203-1459.jar"), new File("./org.eclipse.emf.mapping.ecore2xml_2.9.0.v20171212-0927.jar"), new File("./org.eclipse.uml2.types_2.0.0.v20170605-1616.jar")));

        String classPath = System.getProperty("java.class.path");
        
        CompilationTask task = compiler.getTask(null, fileManager, null, 
                Arrays.asList("-classpath", classPath),
                null, compilationUnits);

            task.call();
        
        fileManager.close();
        
        
        URLClassLoader classLoader = URLClassLoader.newInstance(new URL[] { parentDirectory.toURI().toURL() ,new File("./createNSDInf.createNSDInfo.java").toURI().toURL(), new File ( "./org.eclipse.epsilon.eol.dt_1.4.0.201611012202.jar" ).toURI().toURL(),new File ( "./org.eclipse.epsilon.eol.engine_1.4.0.201611012202.jar" ).toURI().toURL() ,new File ( "./org.eclipse.epsilon.etl.engine_1.4.0.201611012202.jar" ).toURI().toURL(), new File("./org.eclipse.uml2.uml_5.3.0.v20170605-1616.jar").toURI().toURL(), new File("./org.eclipse.epsilon.common_1.4.0.201611012202.jar").toURI().toURL(), new File("./org.eclipse.epsilon.emc.uml_1.4.0.201611012202.jar").toURI().toURL(),new File ("./org.eclipse.epsilon.emc.emf_1.4.0.201611012202.jar" ).toURI().toURL() ,  new File ( "./org.eclipse.epsilon.erl.engine_1.4.0.201611012202.jar" ).toURI().toURL(), new File ( "./org.antlr.runtime_3.2.0.v201101311130.jar" ).toURI().toURL(),new File ( "./org.eclipse.epsilon.common.dt_1.4.0.201611012202.jar" ).toURI().toURL(),new File ( "./org.eclipse.core.runtime_3.12.0.v20160606-1342.jar" ).toURI().toURL(),new File("./org.eclipse.emf.ecore_2.14.0.v20171203-1459.jar").toURI().toURL(), new File("./org.eclipse.emf.common_2.14.0.v20171203-1459.jar").toURI().toURL(), new File("./org.eclipse.uml2.common_2.1.0.v20170605-1616.jar").toURI().toURL(), new File("./org.eclipse.emf.ecore.xmi_2.14.0.v20171203-1459.jar").toURI().toURL(), new File("./org.eclipse.emf.mapping.ecore2xml_2.9.0.v20171212-0927.jar").toURI().toURL(), new File("./org.eclipse.uml2.types_2.0.0.v20170605-1616.jar").toURI().toURL()});
        Class<?> helloClass = classLoader.loadClass("createNSDInf.createNSDInfo");
		   
        
        Map<String,URI> modelUris = new HashMap<String, URI>() ;
        String[] modelU = new String[10] ;
        int i=0;
		for (InOut io : getInOuts()) {
			// please take in/outs into consideration
			   modelUris.put(io.modelReference, io.modelUri);
			   
			   modelU[i]=io.modelUri.toFileString();
			
			    i++; 
		}
		
        
		
        Method helloMethod = helloClass.getDeclaredMethod("main",new Class[] { String[].class });
        helloMethod.invoke(helloClass.newInstance(), new Object[] { modelU });
       
	}
	
	
	
	@Override
	public void initialize(MgMManager manager, Resource resource, Map<String,Object> parameters) throws Exception {
		
		super.initialize(manager, resource, parameters);
		
		
		if (resource instanceof Model) {
			Model m = (Model)resource;
			JavaLoader javaloader = (JavaLoader) ModelLoaderFactory.defaultFactory().getModelLoader(JavaLoader.class);
			rsc = javaloader.load(m.getUri());
			EObject eobj = rsc.getContents().get(0);
			
			if (eobj instanceof JCompilationUnit) {
				jcompil = (JCompilationUnit) eobj;
				
				
			}
		}
		
		if( jcompil == null) {
			
			throw new Exception("Invalid java file to handle.");
		}
		
		Map<String,URI> modelUris = new HashMap<String, URI>() ;
		for (InOut io : getInOuts()) {
			// please take in/outs into consideration
			   
			   modelUris.put(io.modelReference, io.modelUri);
			   			   
		}
		
		
	}
	
	
	
	

}
