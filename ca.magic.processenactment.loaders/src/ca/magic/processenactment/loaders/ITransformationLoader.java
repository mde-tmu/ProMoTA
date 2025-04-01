/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders;

import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMFactory;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Transformation;

/**
 * Specialization of the IModelLoader interface that represent a transformation loader.
 */
public interface ITransformationLoader extends IModelLoader {
	/**
	 * Create a transformation WITHOUT REGISTERING IT INSIDE THE MANAGER.
	 * If the transformation already exists, simply return that instead.
	 * @param manager megamodel in which to verify the transformation is there
	 * @param name name of the transformation
	 * @param uri URI of the transformation
	 * @param md metadata of the transformation (can be null)
	 * @param conformsTo meta-model the transformation conforms to
	 * @return the newly created (or already existing) transformation
	 */
	public static Transformation createTransformation(MgMManager manager, String name, URI uri, MetaData md, MetaModel conformsTo) {
		Transformation t = manager.get(name, uri, md, Transformation.class);
		if (t == null) {
			t = MgMFactory.eINSTANCE.createTransformation();
			t.setName(name);
			t.setUri(uri);
			t.setMetadata(md);
			t.setConformsTo(conformsTo);
			t.setOrigin(MgMFactory.eINSTANCE.createUserProvided());
			t.setExists(true);
		}
		return t;
	}
}
