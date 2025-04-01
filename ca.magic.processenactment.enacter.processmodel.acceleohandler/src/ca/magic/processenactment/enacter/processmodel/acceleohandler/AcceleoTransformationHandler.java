package ca.magic.processenactment.enacter.processmodel.acceleohandler;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.acceleo.engine.AcceleoEnginePlugin;
import org.eclipse.acceleo.engine.generation.AcceleoEngine;
import org.eclipse.acceleo.engine.service.AbstractAcceleoGenerator;
import org.eclipse.acceleo.parser.compiler.AbstractAcceleoCompiler;
import org.eclipse.acceleo.parser.compiler.AcceleoCompilerHelper;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.common.util.BasicMonitor;
import org.eclipse.emf.common.util.URI;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.enacter.processmodel.handlers.AbstractTransformationProcessModelHandler;

public class AcceleoTransformationHandler extends AbstractTransformationProcessModelHandler {
	public static Map<URI, String> LtraceMap = new HashMap<URI, String>();

	public AcceleoTransformationHandler() {
		super(true);
	}
	
	/**
	 * URI to the Acceleo Java entry point.
	 * 
	 * Set in the initialize method.
	 */
	private URI transformation = null;
	
	/**
	 * URI to the Acceleo model input.
	 * 
	 * Set in the initialize method.
	 */
	private URI modelIn = null;

	@Override
	public void execute(IProgressMonitor monitor) throws Exception {
		if (true) {
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("GTM SEARCH OUTPUT:");
			System.out.println(MapletAcceleoCompiler.CHANGE_IMPACT);
			System.out.println("Demo.spec:/butterworth/#3");
			System.out.println("=> ...digitalRoots//filters/#3/poles/#0");
			System.out.println("=> ...digitalRoots//filters/#3/poles/#1");
			System.out.println("=> ...digitalRoots//filters/#3/zeros/#0");
			System.out.println("=> ...digitalRoots//filters/#3/zeros/#1");
			System.out.println("=> ...digitalSos//Section/#3");
			System.out.println("==> ...main.m:14:18");
			System.out.println("==> ...dsp.c:30:35");
			System.out.println("---------------------------------------------------------------------------------");

			return;
		}

		String transformationName = transformation.toFileString()
				.replaceFirst("^.*/", "")
				.replaceFirst("\\.java$", "");
		LtraceMap.put(transformation, "TraceModel_" + transformationName);
		
		String generatorClass = transformation.toFileString()
				.replaceFirst("/src/", "/bin/")
				.replaceFirst("\\.java$", ".class");
		
		String rootBin = generatorClass
				.replaceAll("/bin/.*$", "/bin/");
		
		String projectDir = generatorClass.replaceAll("/bin/.*$", "");
		String outPath = projectDir + "/maplet-acceleo-out/";
		
		
		File outFolder = new File(outPath);
		
		String fullyQualifiedName = generatorClass
				.replaceAll("^.*/bin/", "")
				.replaceAll("\\.class$", "")
				.replaceAll("/", ".");
		
		URLClassLoader urlClassLoader = URLClassLoader.newInstance(new URL[] {
				new URL("file://" + rootBin),
				// TODO: switch to getting workspace root, and add all project
				// bins here programmatically.
				new URL("file:///Users/marko/eclipse-workspaces/ucm4iot/mde.iot.ucm4iot.docgen/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/ucm4iot/mde.iot.ucm4iot.dsl/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/runtime-Acceleo/Analog/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/runtime-Acceleo/Digital/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/filter-designer/DigitalSos/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/filter-designer/DigitalRoots/bin/"),
				new URL("file:///Users/marko/eclipse-workspaces/wsn-iot-3/MetaModels/bin/"),

		}, this.getClass().getClassLoader());
		
		@SuppressWarnings("unchecked")
		Class<AbstractAcceleoGenerator> clazz = (Class<AbstractAcceleoGenerator>) urlClassLoader.loadClass(fullyQualifiedName);

		System.out.println(fullyQualifiedName);
		
		// Modify the file name to add the _AUGMENTED suffix.
		//
		// TODO: This requires that this field is not `final`, but Acceleo
		// templates mark it as final by default. Is there a better solution
		// than just requiring the user to make sure it is not final?
		String originalModuleFileName = (String)clazz.getField("MODULE_FILE_NAME").get(null);
		String moduleFileName = originalModuleFileName + "_AUGMENTED";
		Field moduleFileNameField = clazz.getField("MODULE_FILE_NAME");
		moduleFileNameField.set(null, moduleFileName);

		// Field modifiersField = Field.class.getDeclaredField("modifiers");
		// modifiersField.setAccessible(true);
		// modifiersField.setInt(moduleFileNameField, moduleFileNameField.getModifiers() & ~Modifier.FINAL);

		
		// Build our paths we will use to compile.
		String acceleoOriginalSourcePath = projectDir + "/src/" + originalModuleFileName + ".mtl";
		String acceleoSourcePath = projectDir + "/src/" + moduleFileName + ".mtl";
		String acceleoSourceDir = acceleoSourcePath.replaceAll("[^/]+\\.mtl$", "");
		String acceleoOutDir = acceleoSourceDir.replaceAll("/src/", "/bin/");
				
		Constructor<AbstractAcceleoGenerator> cons = clazz.getConstructor(URI.class, File.class, List.class);
		AbstractAcceleoGenerator gen;

		AcceleoTransformationAugmenter.augment(acceleoOriginalSourcePath, acceleoSourcePath);

//		MapletAcceleoCompiler compiler = new MapletAcceleoCompiler();
//		compiler.setSourceFolder(acceleoSourceDir);
//		compiler.setOutputFolder(acceleoOutDir);
//		compiler.doCompile(new BasicMonitor());
		
		try {
			gen = (AbstractAcceleoGenerator) cons.newInstance(
				modelIn, outFolder, new ArrayList<Object>()
			);
		} catch (InvocationTargetException e) {
			throw new Exception(e.getCause());
		}
		
		gen.doGenerate(new BasicMonitor());
		
		AcceleoTransformationExtractor extractor = new AcceleoTransformationExtractor(outPath);
		extractor.extract();
	}
	
	@Override
	public void initialize(MgMManager manager, Resource resource, Map<String,Object> parameters) throws Exception {
		modelIn = (URI) parameters.get("IN");
		transformation = resource.getUri();
	}

	public static Map<URI, String> getLtraceMap() {
		return LtraceMap;
	}
}