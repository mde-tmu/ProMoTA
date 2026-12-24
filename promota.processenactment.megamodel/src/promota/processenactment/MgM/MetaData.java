/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Meta Data</b></em>'.
 * 
 * <p>The MetaData class gather interesting metadata to store along with a resource.</p>
 * 
 * <p>This is essentially a (key,value) type of class.</p>
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.MetaData#getVersion <em>Version</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.MetaData#getTimestamp <em>Timestamp</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.MetaData#getResource <em>Resource</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getMetaData()
 * @model
 * @generated
 */
public interface MetaData extends EObject {
	/**
	 * Returns the value of the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Version</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version</em>' attribute.
	 * @see #setVersion(String)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getMetaData_Version()
	 * @model
	 * @generated
	 */
	String getVersion();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.MetaData#getVersion <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version</em>' attribute.
	 * @see #getVersion()
	 * @generated
	 */
	void setVersion(String value);

	/**
	 * Returns the value of the '<em><b>Timestamp</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Timestamp</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timestamp</em>' attribute.
	 * @see #setTimestamp(Timestamp)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getMetaData_Timestamp()
	 * @model dataType="ca.magic.processenactment.MgM.Timestamp"
	 * @generated
	 */
	Timestamp getTimestamp();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.MetaData#getTimestamp <em>Timestamp</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timestamp</em>' attribute.
	 * @see #getTimestamp()
	 * @generated
	 */
	void setTimestamp(Timestamp value);
	
	/**
	 * Returns the value of the '<em><b>Resource</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Resource#getMetadata <em>Metadata</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Resource</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resource</em>' container reference.
	 * @see #setResource(Resource)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getMetaData_Resource()
	 * @see ca.magic.processenactment.MgM.Resource#getMetadata
	 * @model opposite="metadata" transient="false"
	 * @generated
	 */
	Resource getResource();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.MetaData#getResource <em>Resource</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resource</em>' container reference.
	 * @see #getResource()
	 * @generated
	 */
	void setResource(Resource value);

	/**
	 * @generated NOT
	 */
	public static void copy(final MetaData source, MetaData dest) {
		dest.setVersion(source.getVersion());
		dest.setTimestamp(source.getTimestamp());
	}
	
	/**
	 * @generated NOT
	 */
	String toDebugString();
	
	/**
	 * @generated NOT
	 */
	public static boolean equal(MetaData md1, MetaData md2) {
		if (md1 == null || md2 == null)
			return (md1 == md2);
		
		if (!Timestamp.equal(md1.getTimestamp(), md2.getTimestamp()))
			return false;
		
		String v1 = md1.getVersion(), v2 = md2.getVersion();
		if (v1 == null || v2 == null) {
			return v1 == v2;
		} else {
			return v1.equals(v2);
		}
	}
	
	/**
	 * @generated NOT
	 */
	public static boolean isStrictlyAfter(MetaData md1, MetaData md2) {
		Timestamp ts1 = (md1 == null ? null : md1.getTimestamp());
		Timestamp ts2 = (md2 == null ? null : md2.getTimestamp());
		
		if (ts1 == null)
			return false;
		
		if (ts2 == null)
			return true; // because ts1 != null
		
		return ts1.compareTo(ts2) > 0; //ie: ts1 > ts2
	}

} // MetaData
