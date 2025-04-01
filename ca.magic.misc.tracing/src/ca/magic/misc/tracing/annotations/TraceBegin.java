/**
 * TraceBegin -- the TraceBegin annotation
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
 * This class defines the TraceBegin annotation.
 * Every Traceable class must contains exactly one of this annotation, which indicates to the generator the method
 * that is the entry point of the trace recording (in general, the top-level method called by the user).
 * This annotation does not define any field.
 */
@Retention(SOURCE)
@Target(METHOD)
public @interface TraceBegin {
}
