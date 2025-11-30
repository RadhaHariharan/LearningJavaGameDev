package thinmatrix.toolbox.version;

import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Serializer;
import thinmatrix.toolbox.readWrite.Writer;

public class Version implements Exportable{
	
	public final int majorVersion;
	public final int minorVersion;
	public final int update;
	public final char patch;
	
	public Version(int majorVersion, int minorVersion, int update) {
		this.majorVersion = majorVersion;
		this.minorVersion = minorVersion;
		this.update = update;
		this.patch = 'a';
	}
	
	public Version(int majorVersion, int minorVersion, int update, char patch) {
		this.majorVersion = majorVersion;
		this.minorVersion = minorVersion;
		this.update = update;
		this.patch = patch;
	}

	@Override
	public String toString() {
		return majorVersion + "."+minorVersion +"."+update+(patch == 'a' ? "" : patch);
	}
	
	/**
	 * @param other
	 * @return true if the current version is newer or equal to the other version.
	 */
	public boolean isNewerThan(Version other) {
		if(this.majorVersion != other.majorVersion)
			return this.majorVersion > other.majorVersion;
		if(this.minorVersion != other.minorVersion)
			return this.minorVersion > other.minorVersion;
		if(this.update != other.update)
			return this.update > other.update;
		return this.patch >= other.patch;
	}

	//*****************SERIALIZING***************
	
	@Override
	public Serializer getSerializer() {
		return new VersionSerializer(this);
	}
	
	public static class VersionSerializer implements Serializer{
		
		private final Version version;
		
		private VersionSerializer(Version version) {
			this.version = version;
		}

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeInt(version.majorVersion);
			writer.writeInt(version.minorVersion);
			writer.writeInt(version.update);
			writer.writeInt(version.patch);
		}
		
		public static Version load(Reader reader)throws Exception{
			int majorVersion = reader.readInt();
			int minorVersion = reader.readInt();
			int update = reader.readInt();
			char patch = (char) reader.readInt();
			return new Version(majorVersion, minorVersion, update, patch);
		}
		
	}
	
	

}
