package ca.magic.processenactment.process;

public class IncompatibleOrdersException extends CompositionException {
	private static final long serialVersionUID = 1L;

	public IncompatibleOrdersException(int order) {
		super("Several ordered parameters share the same order: " + order);
	}
}
