/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM;

import java.io.IOException;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Date;

import org.eclipse.emf.common.util.URI;

public final class Timestamp implements Comparable<Timestamp>, Serializable {
	private static final long serialVersionUID = -6136524517176845497L;

	public static Timestamp zero() {
		return new Timestamp(new Date(0));
	}
	
	public static Timestamp now() {
		return new Timestamp(new Date());
	}
	
	public static Timestamp fromFile(Path p) throws IOException {
		BasicFileAttributes attr = Files.readAttributes(p, BasicFileAttributes.class);
		long t = attr.lastModifiedTime().toMillis();
		if (t == 0)
			return now();
		else
			return new Timestamp(new Date(t));
	}
	
	public static Timestamp fromURI(URI u) throws IOException {
		if (u.toFileString() == null)
			return zero();
		
		if (u.scheme() != null && !u.scheme().equals("file"))
			return zero();

		Path p = Paths.get(u.toFileString());
		return fromFile(p);
	}
	
	private final static int RADIX = 10;
	public static String serialize(Timestamp t) {
		return Long.toString(t.getTime(), RADIX);
	}
	
	public static Timestamp unserialize(String s) {
		long ts = Long.parseLong(s, RADIX);
		return new Timestamp(new Date(ts));
	}
	
	private Date date;
	
	private Timestamp() {
		date = new Date();
	}
	
	private Timestamp(final Date d) {
		this.date = d;
	}

	@Override
	public int compareTo(Timestamp o) {
		return this.date.compareTo(date);
	}
	
	public String toString() {
		return "{" + (isZero() ? "" : this.date.toString()) + "}";
	}
	
	public long getTime() {
		return this.date.getTime();
	}
	
	public Date toDate() {
		return (Date)this.date.clone();
	}
	
	public boolean isZero() {
		return this.date.getTime() == 0;
	}
	
	public static boolean equal(Timestamp t1, Timestamp t2) {
		if (t1 == null || t2 == null)
			return (t1 == t2);
		return t1.compareTo(t2) == 0;
	}
}
