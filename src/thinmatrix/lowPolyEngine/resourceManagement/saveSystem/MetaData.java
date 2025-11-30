package thinmatrix.lowPolyEngine.resourceManagement.saveSystem;

import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.Writer;
import thinmatrix.toolbox.readWrite.binary.BinaryReader;
import thinmatrix.toolbox.readWrite.binary.BinaryWriter;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveData;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveLoader;
import thinmatrix.toolbox.version.Version;
import thinmatrix.toolbox.version.Version.VersionSerializer;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MetaData {
	
	private int version;
	public final Version initialGameVersion;
	private String saveName;
	private Date lastPlayed;
	private final Map<Id, PrimitiveData> extraData;
	//other standard info
	
	private MetaData(int version, String name, Date lastPlayed, Version initialGameVersion, Map<Id, PrimitiveData> extraData) {
		this.version = version;
		this.saveName = name;
		this.lastPlayed = lastPlayed;
		this.initialGameVersion = initialGameVersion;
		this.extraData = extraData;
	}
	
	private MetaData(int version, String name, Version initialGameVersion) {
		this.version = version;
		this.saveName = name;
		this.initialGameVersion = initialGameVersion;
		this.lastPlayed = new Date();
		this.extraData = new HashMap<>();
	}
	
	public String getName() {
		return saveName;
	}
	
	public void setName(String name) {
		this.saveName = name;
	}
	
	public int getVersion() {
		return version;
	}
	
	public Date getLastPlayed() {
		return lastPlayed;
	}

	public void storeExtraData(Id id, PrimitiveData data) {
		extraData.put(id, data);
	}

	public PrimitiveData getExtraData(Id id) {
		PrimitiveData data = extraData.get(id);
		if (data == null)
			throw new IllegalArgumentException("No extra data in Meta data with ID: " + id);
		return data;
	}

	protected void updateInfo(int version) {
		this.version = version;
		this.lastPlayed = new Date();
	}

	protected byte[] toByteData() throws Exception {
		BinaryWriter writer = new BinaryWriter(new ByteArrayOutputStream());
		writer.writeInt(version);
		writer.writeString(saveName);
		writer.writeLong(lastPlayed.getTime());
		writer.writeObject(initialGameVersion);
		writeExtraData(writer);
		writer.close();
		return writer.getDataAsBytes();
	}
	
	protected static MetaData deserialize(byte[] data) throws Exception {
		BinaryReader reader = new BinaryReader(data);
		int version = reader.readInt();
		String name = reader.readString();
		Date lastPlayed = new Date(reader.readLong());
		Version gameVersion = VersionSerializer.load(reader);
		Map<Id, PrimitiveData> extraData = readExtraData(reader);
		reader.close();
		return new MetaData(version, name, lastPlayed, gameVersion, extraData);
	}

	private void writeExtraData(Writer writer) throws Exception{
		writer.writeInt(extraData.size());
		for (Entry<Id, PrimitiveData> entry : extraData.entrySet()) {
			writer.writeObject(entry.getKey());
			writer.writeObject(entry.getValue());
		}
	}

	private static Map<Id, PrimitiveData> readExtraData(BinaryReader reader) throws Exception{
		int size = reader.readInt();
		Map<Id, PrimitiveData> extraData = new HashMap<>();
		for (int i = 0; i < size; i++) {
			Id id = Id.load(reader);
			PrimitiveData data = PrimitiveLoader.load(reader);
			extraData.put(id, data);
		}
		return extraData;
	}

	protected static MetaData init(int version, String name, Version gameVersion) {
		return new MetaData(version, name, gameVersion);
	}

}
