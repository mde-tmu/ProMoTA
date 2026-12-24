/**
 * TracedClassLoader -- Utility to safely load the traced version of a class (later referred as "trace-load")
 * 
 * @author Guillaume Dupont
 * @version 1.0
 */
package ca.magic.misc.tracing;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import ca.magic.misc.tracing.annotations.Traceable;
import ca.magic.misc.tracing.processor.TracingProcessor;

/**
 * This class is just namespace for the main function.
 */
public class TracedClassLoader {
	/**
	 * Safely load the traced version of the class given in parameter using the given params for the constructor.
	 * This code will try to catch every single exception possible when loading the class and give the user a comprehensive
	 * feedback on how and why the exception was raised.
	 * 
	 * @param clazz class we want the traced version to be instantiated
	 * @param params parameters to pass to the constructor. This also serves for finding the relevant constructor to call
	 * @return an instance of the traced version of class "clazz"
	 */
	public static <T> T trace(java.lang.Class<T> clazz, Object...params) {
		// Verify that the class can actually have a traced version (which is only possible if it has the @Traceable annotation)
		if (clazz.getAnnotation(Traceable.class) == null) {
			throw new RuntimeException(
				"The class '" + clazz.getName() + "' you are trying to trace-load is not annotated with the @" + Traceable.class.getSimpleName() + " annotation."
			);
		}
		
		// Build the name of the class (ie: <package of clazz>.traced.Traced<name of clazz>
		String pkg = clazz.getPackage().getName();
		pkg = pkg + (pkg.isEmpty() ? "" : ".") + TracingProcessor.SUBPACKAGE_NAME;
		String cls = clazz.getSimpleName();
		cls = TracingProcessor.CLASS_PREFIX + cls;
		
		// Try to load the class with the computed name and using the default class loader
		java.lang.Class<?> tracedClazz = null;
		try {
			tracedClazz = TracedClassLoader.class.getClassLoader().loadClass(pkg + "." + cls);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(
				"It seems the default Java class loader cannot find the traced version of class '" + clazz.getName() + "'.\n" +
				"Please make sure you run APT (the annotation processor) before compiling so that this class is correctly generated.\n" +
				"(The generated class should be named '" + pkg + "." + cls + "'; if using Eclipse, it is found inside '<project root>/.apt_generated')."
			);
		}
		
		// Verify that the loaded class is actually a direct subclass of clazz
		// This is intended to limit effects of code alteration and also prevent cast exceptions later
		if (!tracedClazz.getSuperclass().equals(clazz)) {
			throw new RuntimeException(
				"Something went wrong while trying to trace-load class '" + clazz.getName() + "':\n" +
				"It appears the traced version of this class is incorrect and does not directly extend it. " +
				"The class file may have been compromized; it is too dangerous to load it carelessly.\n" +
				"Please re-generate it using APT or, if you *REALLY* know what you are doing, try loading it manually."
			);
		}
		
		// Cast the loaded class
		@SuppressWarnings("unchecked")
		java.lang.Class<? extends T> correctlyTypedTracedClazz = (java.lang.Class<? extends T>)tracedClazz;
		
		// Build three arrays from the params: one that contains the types of each param and one that contains the type as string (for diagnosis purposes)
		java.lang.Class<?> paramsTypes[] = new java.lang.Class[params.length];
		String paramsTypesString[] = new String[paramsTypes.length];
		for (int i = 0; i < params.length; i++) {
			paramsTypes[i] = params[i].getClass();
			paramsTypesString[i] = paramsTypes[i].getName();
		}
		
		// Try to retrieve the constructor
		Constructor<? extends T> cstr = null;
		try {
			cstr = correctlyTypedTracedClazz.getConstructor(paramsTypes);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(
				"The constructor you requested (i.e.: Cstr(" + String.join(",", paramsTypesString) + ")) cannot be found.\n" +
				"This either mean you are trying to call for a constructor that does not exist in the original class, or that the traced version of this class does not contain the correct construcotrs.\n" +
				"If the actual problem is latter, simply re-generate the traced class using APT."
			);
		} catch (SecurityException e) {
			throw new RuntimeException(
				"The security manager cannot grant access to the class and/or the constructor you requested: " + e.getMessage()
			);
		}
		
		// Try to instantiate the class
		T result = null;
		try {
			result = cstr.newInstance(params);
		} catch (InstantiationException e) {
			throw new RuntimeException(
				"The class you are trying to instanciate is abstract.\n" +
				"Due to the way the class is generated and the annotation are validated, this means that the source code of the traced version of the class has been altered.\n" +
				"Please re-generate the class using APT."
			);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(
				"The constructor you requested (i.e.: Cstr(" + String.join(",", paramsTypesString) + ")) is unreachable.\n" +
				"Note that the constructors of the traced version of the class have the SAME REACH as the one in the original; however, as the generated class is NOT IN THE SAME PACKAGE, the package reach will deny you from accessing the constructor."
			);
		} catch (IllegalArgumentException e) {
			throw new RuntimeException(
				"The parameters you passed to the constructor are incorrect."
			);
		} catch (InvocationTargetException e) {
			throw new RuntimeException(
				"An exception was raised during the instanciation of the traced version of class '" + clazz.getName() + "' using constructor Cstr(" + String.join(",", paramsTypesString) + "):\n" +
				"(" + e.getTargetException().getClass().getSimpleName() + ") " + e.getTargetException().getMessage()
			);
		} catch (ExceptionInInitializerError e) {
			throw new RuntimeException(
				"An exception was raised during the initialization of the traced version of class '" + clazz.getName() + "' using constructor Cstr(" + String.join(",", paramsTypesString) + "):\n" +
				"(" + e.getException().getClass().getSimpleName() + ") " + e.getException().getMessage()
			);
		}
		
		// THE END
		return result;
	}
}
