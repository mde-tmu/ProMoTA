/**
 * TraceEntry -- the TraceEntry annotation
 * 
 * @author Guillaume Dupont
 * @version 1.0
 */
package ca.magic.misc.tracing.annotations;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.SOURCE;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * Defines the TraceEntry annotation.
 * This annotation tells the processor that the annotated method should be traced.
 * It defines three fields: the name of the trace element generated in the method, an array of extra arguments to be shown and
 * a boolean indicating if the extra arguments should be grouped (@see TraceRecorder.TraceElement.build).
 * 
 * Note: one can put only static strings inside the extras. However, the annotation processor allows the user to also put
 * special strings, under the form of "{{...}}", replacing the dots with either a parameter of the target method or a REACHABLE
 * attribute of the enclosing class. When generated, this special string will be replaced by the actual variable.
 * It is even possible to call members on that: "{{...}}.member()"
 * Also, you can put "this" in place of the dots.
 * 
 * HOWEVER, use the later functionality CAREFULLY, as the applicability of the function cannot be tested at generation time.
 * Using bad functions can lead to errors in the generated class, which is usally hard to trace.
 */
@Retention(SOURCE)
@Target(METHOD)
public @interface TraceEntry {
	public String name();
	public String[] extra() default {};
	public boolean group() default true;
}
