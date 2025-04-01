/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.utils;

import java.io.File;
import java.io.IOException;

/**
 * Some helper functions for dealing with files.
 */
public interface FileUtils {
	/**
	 * Delete a whole file tree (files and directories, recursively).
	 * @param base base path to delete
	 * @throws IOException if anything happen during the deleting of a resource
	 */
	public static void deleteTree(File base) throws IOException {
		if (base.isDirectory()) {
			for (File entry : base.listFiles())
				deleteTree(entry);
		}
		
		base.delete();
	}
}
