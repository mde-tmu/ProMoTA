/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders;

/**
 * Special type of error that can occur whenever loading a model.
 */
public class ModelLoaderException extends Exception {
	private static final long serialVersionUID = 1L;
	
	public ModelLoaderException(String m) {
		super(m);
	}
	
	public ModelLoaderException(java.lang.Class<? extends IModelLoader> modelLoader, String m) {
		this("[" + modelLoader.getSimpleName() + "] " + m);
	}
}
