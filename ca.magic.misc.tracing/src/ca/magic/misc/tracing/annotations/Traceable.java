/**
 * Traceable -- the Traceable annotation
 * 
 * @author Guillaume Dupont
 * @version 1.0
 */
package ca.magic.misc.tracing.annotations;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * This class define the Traceable annotation.
 * This annotation is targeting a class and indicate that a traced version of the class must be generated.
 * It defines only one optional attribute, prefix, which will serve as prefix when registering trace elements.
 */
@Retention(RUNTIME)
@Target(TYPE)
public @interface Traceable {
	String prefix() default "";
}
