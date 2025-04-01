/**
 * TracingProcessor -- Processor for the tracing annotations
 * 
 * @author Guillaume Dupont
 * @version 1.0
 */
package ca.magic.misc.tracing.processor;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Filer;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.NoType;
import javax.lang.model.type.PrimitiveType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic.Kind;
import javax.tools.JavaFileObject;

import ca.magic.misc.tracing.TraceRecorder;
import ca.magic.misc.tracing.annotations.TraceBegin;
import ca.magic.misc.tracing.annotations.TraceEntry;
import ca.magic.misc.tracing.annotations.Traceable;

import javax.lang.model.SourceVersion;

/**
 * This class is the processor that will be called by APT when compiling the source.
 * It will process every Traceable annotation and generate new classes that can be used in the resulting code
 * (using the provided class loader utility, @see TracedClassLoader).
 */
public final class TracingProcessor extends AbstractProcessor {
	// Where to find the generated class and how to guess its name
	public static final String SUBPACKAGE_NAME = "traced";
	public static final String CLASS_PREFIX = "Traced";
	
	// Name of the trace recorder attribute
	private static final String TRACE_RECORD_ATTRIBUTE_NAME = "__traceRecorder";
	
	// Name of the caught exception in a generated catch block
	private static final String EXCEPTION_NAME = "e";
	
	// Pattern for matching a special parameter in the extras
	private static final Pattern ExtraParameter = Pattern.compile("^\\{\\{([^}]+)\\}\\}(\\..*)?$");
	
	/**
	 * Utility class to build the source code of java class.
	 */
	private class ClassBuilder {
		// Indentation
		private static final String INDENT_BASE = "    ";
		
		// Main builders
		private StringBuffer builder, pkgNameBuilder, classNameBuilder;
		
		// Current indent lvl
		int indentLvl = 0;
		
		/**
		 * Cstr.
		 */
		public ClassBuilder() {
		}
		
		/**
		 * Get the package of the generated class (usally: <package of input class>.traced)
		 * @return package of the generated class
		 */
		public String getPackage() {
			return pkgNameBuilder.toString();
		}
		
		/**
		 * Get the (simple) name of the generated class (usually: Traced<simple name of input class>)
		 * @return the name of the generated class
		 */
		public String getClassName() {
			return classNameBuilder.toString();
		}
		
		/**
		 * Get the full name of the generated class (including the package)
		 * @return
		 */
		public String getFullClassName() {
			return getPackage() + "." + getClassName();
		}
		
		/**
		 * Begin the build of the class.
		 * This will erase everything that was built before.
		 * @param elt class to base the new class on
		 */
		public void beginClass(TypeElement elt) {
			// Create the builders
			builder = new StringBuffer();
			classNameBuilder = new StringBuffer();
			pkgNameBuilder = new StringBuffer();
			
			// Introductory comment
			comment(
				"Automatically generated stub based on " + elt.getQualifiedName()
			);
			
			// Build the package name
			PackageElement pkg = elementUtils.getPackageOf(elt);
			pkgNameBuilder.append(pkg.getQualifiedName());
			if (!pkg.isUnnamed()) pkgNameBuilder.append('.');
			pkgNameBuilder.append(SUBPACKAGE_NAME);
			
			// Append the 'package' directive
			builder.append("package ");
			builder.append(pkgNameBuilder.toString());
			builder.append(";\n");
			newline();
			
			// Build the class name
			String className = elt.getSimpleName().toString();
			classNameBuilder.append(CLASS_PREFIX);
			classNameBuilder.append(className);
			
			// Append the class header
			builder.append("public class ");
			builder.append(classNameBuilder.toString());
			builder.append(" extends ");
			builder.append(elt.getQualifiedName());
			builder.append(" {\n");
			indentLvl++;
			
			// Declare the trace recorder attribute
			attribute(TraceRecorder.class.getName(), TRACE_RECORD_ATTRIBUTE_NAME);
			newline();
			
			// Append the constructors inferred from superclass
			for (Element e : elt.getEnclosedElements()) {
				if (e.getKind() == ElementKind.CONSTRUCTOR && !e.getModifiers().contains(Modifier.PRIVATE)) {
					beginConstructor(CLASS_PREFIX + className, true, (ExecutableElement)e);
					// For each constructor, we do not forget to instanciate the trace recorder
					instantiate(TRACE_RECORD_ATTRIBUTE_NAME, TraceRecorder.class.getName());
					endConstructor();
					newline();
				}
			}
			
			newline();
		}
		
		/**
		 * End the class.
		 */
		public void endClass() {
			indentLvl--;
			builder.append("}\n\n\n");
		}
		
		/**
		 * Append a indentLvl*INDENT_BASE indentation at the beginning of the line.
		 */
		public void indent() {
			for (int i = 0; i < indentLvl; i++)
				builder.append(INDENT_BASE);
		}
		
		/**
		 * Append a new line.
		 */
		public void newline() {
			builder.append('\n');
		}
		
		/**
		 * Append a comment.
		 * The comment is of the a standard form:
		 *   commentBegin
		 *   (star) comment line 1
		 *   (star) comment line 2
		 *   ...
		 *   commentEnd
		 * @param comments lines forming the comment
		 */
		public void comment(String...comments) {
			if (comments != null && comments.length > 0) {
				indent();
				builder.append("/**\n");
				for (String c : comments) {
					indent();
					builder.append(" * ");
					builder.append(c);
					newline();
				}
				indent();
				builder.append(" */\n");
			}
		}
		
		/**
		 * Declare an attribute. Attributes defined this way are ALWAYS private.
		 * @param type type of the attribute
		 * @param name name of the attribute
		 */
		public void attribute(String type, String name) {
			indent();
			builder.append("private ");
			builder.append(type);
			builder.append(" ");
			builder.append(name);
			builder.append(";\n");
		}
		
		/**
		 * Begin a constructor based on another constructor.
		 * The generated constructor will have the same arguments, the same thrown type and the same reach.
		 * @param className new class name for the constructor
		 * @param callSuper should we call the superconstructor?
		 * @param base base constructor
		 */
		public void beginConstructor(String className, boolean callSuper, ExecutableElement base) {
			// Append reach
			indent();
			Set<javax.lang.model.element.Modifier> mods = base.getModifiers();
			if (mods.contains(Modifier.PROTECTED))
				builder.append("protected ");
			else if (mods.contains(Modifier.PUBLIC))
				builder.append("public ");
			
			// Append constructor name
			builder.append(className);
			
			// Append parameters
			builder.append("(");
			List<? extends VariableElement> varelts = base.getParameters();
			List<String> paramNames = new ArrayList<>();
			for (int i = 0; i < varelts.size(); i++) {
				builder.append(varelts.get(i).asType().toString());
				builder.append(" ");
				builder.append(varelts.get(i).toString());
				if (i < varelts.size() - 1) builder.append(", ");
				paramNames.add(varelts.get(i).toString());
			}
			builder.append(")");
			
			// Append thrown types
			List<? extends TypeMirror> thrown = base.getThrownTypes();
			if (!thrown.isEmpty()) {
				builder.append(" throws");
				for (TypeMirror tm : thrown) {
					builder.append(' ');
					builder.append(tm.toString());
					builder.append(',');
				}
				builder.deleteCharAt(builder.length() - 1);
			}
			
			// End of constructor header
			builder.append(" {\n");
			indentLvl++;
			
			// Call super constructor
			if (callSuper) {
				indent();
				builder.append("super(");
				builder.append(String.join(", ", paramNames));
				builder.append(");\n");
			}
		}
		
		/**
		 * End the current constructor
		 */
		public void endConstructor() {
			indentLvl--;
			indent();
			builder.append("}\n");
		}
		
		/**
		 * Create a standard name for a variable of the requested type
		 * @param tm the type
		 * @return the generated name
		 */
		private String makeName(TypeMirror tm) {
			String s = tm.toString().toLowerCase().replaceAll("\\.", "_");
			return "_" + s;
		}
		
		/**
		 * If the method passed as parameter has a return type, declare a variable to
		 * hold the return value of the method.
		 * This is used to avoid definition problem when using try/catch.
		 * @param elt the method for which to generate the declaration
		 */
		public void delayedDeclaration(ExecutableElement elt) {
			if (elt.getReturnType() != null && !(elt.getReturnType() instanceof NoType)) {
				indent();
				builder.append(elt.getReturnType().toString());
				builder.append(" ");
				builder.append(makeName(elt.getReturnType()));
				if (!(elt.getReturnType() instanceof PrimitiveType)) {
					builder.append(" = null");
				}
				builder.append(";\n");
			}
		}
		
		/**
		 * Call the superclass method of the method passed in parameter
		 * @param elt method to call the superclass version of
		 */
		public void callSuper(ExecutableElement elt) {
			indent();
			
			// Delayed instanTiation (for try/catch problems)
			// Assuming delayedDeclaration has been called previously
			if (elt.getReturnType() != null && !(elt.getReturnType() instanceof NoType)) {
				builder.append(makeName(elt.getReturnType()));
				builder.append(" = ");
			}
			
			// Append super call
			builder.append("super.");
			builder.append(elt.getSimpleName());
			
			// Append parameters
			builder.append("(");
			List<? extends VariableElement> varelts = elt.getParameters();
			for (int i = 0; i < varelts.size(); i++) {
				builder.append(varelts.get(i).toString());
				if (i < varelts.size() - 1) builder.append(", ");
			}
			builder.append(");\n");
		}
		
		/**
		 * Append a delayed return in case the method has a return type.
		 * (again, try/catch problem as well as register/close problem)
		 * @param elt the method
		 */
		public void callDelayedReturn(ExecutableElement elt) {
			if (elt.getReturnType() != null && !(elt.getReturnType() instanceof NoType)) {
				indent();
				builder.append("return ");
				builder.append(makeName(elt.getReturnType()));
				builder.append(";\n");
			}
		}
		
		/**
		 * Append a call to TraceRecorder's register function, thus registering a new trace element
		 * @param prefix
		 * @param name
		 * @param group
		 * @param extra
		 */
		public void callRegister(String prefix, String name, boolean group, String...extra) {
			// Build the parameter of the call
			List<String> parsedExtra = new ArrayList<>();
			parsedExtra.add("\"" + prefix + "\"");
			parsedExtra.add("\"" + name + "\"");
			parsedExtra.add(Boolean.toString(group));
			for (String e : extra) {
				Matcher m = ExtraParameter.matcher(e);
				String str = "";
				if (m.matches()) { // Parameter reference
					str = m.group(1);
					if (m.group(2) != null && !m.group(2).isEmpty())
						str += m.group(2);
				} else {
					str = "\"" + e + "\"";
				}
				parsedExtra.add(str);
			}
			String[] parsedExtraArray = new String[parsedExtra.size()];
			
			// Append the call
			indent();
			callMember(TRACE_RECORD_ATTRIBUTE_NAME, TraceRecorder.REGISTER_FUNCTION, parsedExtra.toArray(parsedExtraArray));
			builder.append(";\n");
		}
		
		/**
		 * Append a call to TraceRecorder's close method
		 */
		public void callClose() {
			indent();
			callMember(TRACE_RECORD_ATTRIBUTE_NAME, TraceRecorder.CLOSE_FUNCTION);
			builder.append(";\n");
		}
		
		/**
		 * Append a call to TraceRecorder's reset method
		 */
		public void callReset() {
			indent();
			callMember(TRACE_RECORD_ATTRIBUTE_NAME, TraceRecorder.RESET_FUNCTION);
			builder.append(";\n");
		}
		
		/**
		 * Do a generic call to a member method
		 * @param baseObject object on which to do the call
		 * @param method method of baseObject to call
		 * @param args arguments of the method
		 */
		public void callMember(String baseObject, String method, String...args) {
			builder.append(baseObject);
			builder.append(".");
			builder.append(method);
			builder.append("(");
			if (args != null && args.length > 0)
				builder.append(String.join(", ", args));
			builder.append(")");
		}
		
		/**
		 * Append an instantiation.
		 * @param variable variable to instantiate
		 * @param type type of the variable
		 * @param args arguments to be passed to the constructor
		 */
		public void instantiate(String variable, String type, String...args) {
			indent();
			builder.append(variable);
			builder.append(" = new ");
			builder.append(type);
			builder.append("(");
			String.join(", ", args);
			builder.append(");\n");
		}
		
		/**
		 * Append the header of a (overriding) method
		 * @param elt method to override
		 */
		public void beginMethod(ExecutableElement elt) {
			// Override indentation
			indent();
			builder.append("@Override\n");
			
			// Append every modifiers of the original method
			indent();
			for (javax.lang.model.element.Modifier m : elt.getModifiers()) {
				builder.append(m.toString());
				builder.append(" ");
			}
			
			// Append return type
			builder.append(elt.getReturnType().toString());
			builder.append(" ");
			
			// Append method name
			builder.append(elt.getSimpleName());
			
			// Append parameters
			builder.append("(");
			List<? extends VariableElement> varelts = elt.getParameters();
			for (int i = 0; i < varelts.size(); i++) {
				builder.append(varelts.get(i).asType().toString());
				builder.append(" ");
				builder.append(varelts.get(i).toString());
				if (i < varelts.size() - 1)
					builder.append(", ");
			}
			builder.append(")");
			
			// Append thrown types
			List<? extends TypeMirror> thrown = elt.getThrownTypes();
			if (!thrown.isEmpty()) {
				builder.append(" throws");
				for (TypeMirror tm : thrown) {
					builder.append(' ');
					builder.append(tm.toString());
					builder.append(',');
				}
				builder.deleteCharAt(builder.length() - 1);
			}
			
			// End of method header
			builder.append(" {\n");
			indentLvl++;
		}
		
		/**
		 * Append the end of a method.
		 */
		public void endMethod() {
			indentLvl--;
			indent();
			builder.append("}\n");
		}
		
		/**
		 * Append the beginning of a try block.
		 */
		public void beginTry() {
			indent();
			builder.append("try {\n");
			indentLvl++;
		}
		
		/**
		 * Append a catch block.
		 * @param thrown type thrown to catch
		 */
		public void catchThing(TypeMirror thrown) {
			indentLvl--;
			indent();
			builder.append("} catch(");
			builder.append(thrown.toString());
			builder.append(" ");
			builder.append(EXCEPTION_NAME);
			builder.append(") {\n");
			indentLvl++;
		}
		
		/**
		 * Append the end of a try/catch block.
		 */
		public void endTry() {
			indentLvl--;
			indent();
			builder.append("}\n");
		}
		
		/**
		 * Append a throw instruction.
		 * The exception that will be thrown is an anonymous class extending 'thrown' and containing
		 * the trace that raised the exception. (It is kind of a wrapper that uses the TraceRecorder).
		 * @param thrown type to throw
		 */
		public void throwThing(TypeMirror thrown) {
			indent();
			builder.append("throw new ");
			builder.append(thrown.toString());
			builder.append("() {\n");
			indentLvl++;
			indent();
			builder.append("private static final long serialVersionUID = 1L;\n");
			indent();
			builder.append("public String getMessage() {\n");
			indentLvl++;
			indent();
			builder.append("return ");
			callMember(TRACE_RECORD_ATTRIBUTE_NAME, TraceRecorder.BUILD_TRACE_FUNCTION, EXCEPTION_NAME);
			builder.append(";\n");
			indentLvl--;
			indent();
			builder.append("}\n");
			indentLvl--;
			indent();
			builder.append("};\n");
		}
		
		/**
		 * Retrieve the current class built code.
		 * @return
		 */
		public String getString() {
			return builder.toString();
		}
	}
	
	// Utilities for the processing
	@SuppressWarnings("unused")
	private Types typeUtils;
	private Elements elementUtils;
	private Filer filer;
	private Messager messager;
	
	/**
	 * Initialize the processor.
	 */
	@Override
	public synchronized void init(ProcessingEnvironment processingEnv) {
		super.init(processingEnv);
		typeUtils = processingEnv.getTypeUtils();
	    elementUtils = processingEnv.getElementUtils();
	    filer = processingEnv.getFiler();
	    messager = processingEnv.getMessager();
	}

	/**
	 * Process annotations.
	 */
	@Override
	public boolean process(Set<? extends TypeElement> typeElts, RoundEnvironment roundEvt) {
		// Retrieve every class with the correct annotation (Traceable)
		for (Element annotatedElement : roundEvt.getElementsAnnotatedWith(Traceable.class)) {
			// Verify the target of the annotation is valid
			if (!isValidClass(annotatedElement))
				continue;
			
			// Cast to type element and get annotation object
			TypeElement clazz = (TypeElement)annotatedElement;
			Traceable traceable = annotatedElement.getAnnotation(Traceable.class);
			
			// Retrieve accessible field (for extra validation)
			Set<String> accFields = new HashSet<>();
			for (Element e : clazz.getEnclosedElements()) {
				if (e.getKind() == ElementKind.FIELD && (e.getModifiers().contains(Modifier.PUBLIC) || e.getModifiers().contains(Modifier.PROTECTED)))
					accFields.add(e.toString());
			}
			accFields.add("this");
			
			// Initiate class building
			ClassBuilder builder = new ClassBuilder();
			builder.beginClass(clazz);
			
			// Flag indicating if there is a TraceBegin, if there is at least one TraceEntry and if there are errors
			// We use a flag for errors to stack every errors at once (we do not want to stop at the first error, preventing
			// the user from acknowledging the others)
			boolean tbpresent = false, atleastonete = false, globalerror = false;
			
			for (Element elt : clazz.getEnclosedElements()) {
				// Get every annotated elements and (try to) get annotation TraceEntry and TraceBegin
				TraceEntry te = elt.getAnnotation(TraceEntry.class);
				TraceBegin tb = elt.getAnnotation(TraceBegin.class);
				boolean error = false;
				
				// If neither of the annotation were present, just skip the iteration
				if (te == null && tb == null)
					continue;
				
				// Verify that the TraceEntry annotation is valid
				if (te != null && !(isValidTarget("@" + TraceEntry.class.getSimpleName(), elt) && isValidExtra(te, elt, accFields)))
					error = true;
				
				// Verify that the TraceBegin annotation is valid
				if (tb != null && !isValidTarget("@" + TraceBegin.class.getSimpleName(), elt))
					error = true;
				
				// Also, verify that there is only one TraceBegin annotation
				if (tb != null && tbpresent) {
					messager.printMessage(Kind.ERROR, "There can only be one @TraceBegin annotation per class.", clazz);
					error = true;
				}
				
				// If there are errors, we skip the iteration
				if (error) {
					globalerror = true;
					continue;
				}
				
				// Get the element as a method
				ExecutableElement method = (ExecutableElement)elt;
				
				// Determine if the method throws something (that must be caught with a try/catch structure)
				boolean throwsSomething = !method.getThrownTypes().isEmpty();
				
				// Begin writing the method
				builder.beginMethod(method);
				builder.delayedDeclaration(method); // Declare something to hold the result of the method (if needed)
				
				if (tb != null) {
					// If TraceBegin, we must call reset and also initiate the try/catch block
					builder.callReset();
					if (throwsSomething) builder.beginTry();
					tbpresent = true;
				}
				
				if (te != null) {
					// If TraceEntry, we must register the trace element
					builder.callRegister(traceable.prefix(), te.name(), te.group(), te.extra());
					atleastonete = true;
				}
				
				// In any case, call the method of the super class
				builder.callSuper(method);
				
				if (te != null) {
					// Close the current trace element
					builder.callClose();
				}
				
				if (tb != null && throwsSomething) {
					// If the method throws something, catch every of its thrown type and end the try block
					List<? extends TypeMirror> thrown = method.getThrownTypes();
					for (TypeMirror tm : thrown) {
						builder.catchThing(tm);
						builder.throwThing(tm);
					}
					builder.endTry();
				}
				
				// End of the method
				builder.callDelayedReturn(method); // Append a return statement if needed
				builder.endMethod();
				builder.newline();
			}
			
			if (!tbpresent) {
				// There MUST be a TraceBegin
				messager.printMessage(Kind.ERROR, "A class annotated with @Traceable must have a @TraceBegin annotation on exactly one of its method.", clazz);
				globalerror = true;
			}
			
			if (globalerror) // Error makes us skip the class generation
				continue;
			
			if (!atleastonete) {
				// It is better to have a TraceEntry inside a Traceable (if not, we do not trace anything)
				messager.printMessage(Kind.WARNING, "A class annotated with @Traceable should contain at least one method annotated with @TraceEntry.", clazz);
			}
			
			// Finalize the class
			builder.endClass();
			
			// Actually write the class to the correct location
			try {
				JavaFileObject jfo = filer.createSourceFile(builder.getFullClassName());
				Writer writer = jfo.openWriter();
				writer.append(builder.getString());
				writer.close();
			} catch (IOException e) {
				messager.printMessage(Kind.ERROR, "Cannot generate code for this class: " + e.getMessage());
			}
		}
		
		return true;
	}
	
	/**
	 * Test if the element targeted by Traceable is correct.
	 * Traceable can target any element as long as:
	 *    - It is a class
	 *    - It is not abstract
	 *    - It is reachable (ie: not private)
	 *    - It is extendable (ie: not final)
	 * @param elt the element to test
	 * @return true if the target is valid
	 */
	private boolean isValidClass(Element elt) {
		Set<javax.lang.model.element.Modifier> mods = elt.getModifiers();
		boolean valid = true;
		
		if (elt.getKind() != ElementKind.CLASS) {
			messager.printMessage(Kind.ERROR, "Annotation @Traceable can only target classes.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.ABSTRACT)) {
			messager.printMessage(Kind.ERROR, "Annotation @Traceable cannot target abstract classes.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.FINAL)) {
			messager.printMessage(Kind.ERROR, "Annotation @Traceable cannot target final classes.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.PRIVATE)) {
			messager.printMessage(Kind.ERROR, "Annotation @Traceable cannot target private classes.", elt);
			valid = false;
		}
		
		return valid;
	}
	
	/**
	 * Test if the element targeted by the annotation TraceBegin or TraceEntry is valid.
	 * Such an element is valid if:
	 *    - it is a method
	 *    - it is reachable and extendable (that is, not abstract, nor final, nor private, nor static)
	 * @param annotationName the name of the annotation being tested
	 * @param elt the element to test
	 * @return true fi the target is valid
	 */
	private boolean isValidTarget(String annotationName, Element elt) {
		Set<javax.lang.model.element.Modifier> mods = elt.getModifiers();
		boolean valid = true;
		
		if (elt.getKind() != ElementKind.METHOD) {
			messager.printMessage(Kind.ERROR, "Annotation " + annotationName + " can only target methods.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.ABSTRACT)) {
			messager.printMessage(Kind.ERROR, "Method targeted by annotation " + annotationName + " cannot be abstract.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.PRIVATE)) {
			messager.printMessage(Kind.ERROR, "Method targeted by annotation " + annotationName + " must be at least protected.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.FINAL)) {
			messager.printMessage(Kind.ERROR, "Method targeted by annotation " + annotationName + " cannot be final.", elt);
			valid = false;
		}
		
		if (mods.contains(Modifier.STATIC)) {
			messager.printMessage(Kind.ERROR, "Method targeted by annotation " + annotationName + " cannot be static.", elt);
			valid = false;
		}
		
		return valid;
	}
	
	/**
	 * Test if the extra array is valid.
	 * The function actually tests if the special {{...}} thing contains relevant items (that is, reachable attributes
	 * or method parameter)
	 * @param te trace entry element
	 * @param elt target method
	 * @param accessibleFields accessible fields of the enclosing class, including 'this'
	 * @return true if the extras are valid
	 */
	private boolean isValidExtra(TraceEntry te, Element elt, Collection<String> accessibleFields) {
		if (elt instanceof ExecutableElement) {
			ExecutableElement exelt = (ExecutableElement)elt;
			
			Set<String> strve = new HashSet<>();
			for (VariableElement v : exelt.getParameters()) strve.add(v.toString());
			strve.addAll(accessibleFields);
			
			boolean valid = true;
			for (String extra : te.extra()) {
				Matcher m = ExtraParameter.matcher(extra);
				if (m.matches()) {
					String variable = m.group(1);
					if (!strve.contains(variable)) {
						messager.printMessage(Kind.ERROR, "'extra' is making a reference to an undeclared or/and unreachable parameter or field: " + variable, elt);
						valid = false;
					}
				}
			}
			return valid;
		} else {
			messager.printMessage(Kind.ERROR, "Annotation @" + TraceEntry.class.getSimpleName() + " can only target methods.", elt);
			return false;
		}
	}
	
	@Override
	public SourceVersion getSupportedSourceVersion() {
		return SourceVersion.latestSupported();
	}
	
	@Override
	public Set<String> getSupportedAnnotationTypes() {
		Set<String> set = new HashSet<>();
		set.add(Traceable.class.getCanonicalName());
		set.add(TraceEntry.class.getCanonicalName());
		set.add(TraceBegin.class.getCanonicalName());
		return set;
	}

}
