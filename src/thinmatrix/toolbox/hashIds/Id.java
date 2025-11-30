package thinmatrix.toolbox.hashIds;

import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Serializer;

public class Id implements Exportable{

	public static final String DEFAULT_NAMESPACE = "game";
	public static final int BYTES_PER_ID = 8;
	
	public final String name;
	private final int modHash;
	private final int fullHash;
	
	public Id(int modHash, int fullHash) {
		this.name = null;
		this.modHash = modHash;
		this.fullHash = fullHash;
	}
	
	public Id(String name, int modHash, int fullHash) {
		this.name = name;
		this.modHash = modHash;
		this.fullHash = fullHash;
	}
	
	public String getLocalName() {
		return name.split(":")[1];
	}
	
	public byte[] toByteArray() {
		byte[] fullHashBytes = DataUtils.intToByteArray(fullHash);
		byte[] modHashBytes = DataUtils.intToByteArray(modHash);
		return DataUtils.combine(fullHashBytes, modHashBytes);
	}
	
	@Override
	public boolean equals(Object obj) {
		if(!(obj instanceof Id))
			return false;
		Id otherId = (Id)obj;
		return otherId.fullHash == this.fullHash && otherId.modHash == this.modHash;
	}

	@Override
	public int hashCode() {
		return fullHash;
	}

	@Override
	public String toString() {
		return name == null ? "Hash-"+ fullHash : name;
	}
	
	public static Id gen(String nameSpace, String localId) {
		String id = nameSpace + ":"+localId;
		return new Id(id, nameSpace.hashCode(), id.hashCode());
	}

	public static Id gen(String id) {
		String[] parts = id.split(":");
		String modName = DEFAULT_NAMESPACE;
		if(parts.length > 1) {
			modName = parts[0];
		}else {
			id = DEFAULT_NAMESPACE + ":" + id;
		}
		return new Id(id, modName.hashCode(), id.hashCode());
	}
	
	protected static Id genForAccess(String id) {
		String[] parts = id.split(":");
		String modName = DEFAULT_NAMESPACE;
		if(parts.length > 1) {
			modName = parts[0];
		}else {
			id = DEFAULT_NAMESPACE + ":" + id;
		}
		return new Id(modName.hashCode(), id.hashCode());
	}
	
	public static Id load(Reader reader) throws Exception{
		int fullHash = reader.readInt();
		int modHash = reader.readInt();
		return new Id(modHash, fullHash);
	}
	
	public static Id fromByteArray(byte[] data) {
		byte[] fullHash = DataUtils.subData(data, 0, 4);
		byte[] modHash = DataUtils.subData(data, 4, 4);
		return new Id(DataUtils.byteArrayToInt(modHash), DataUtils.byteArrayToInt(fullHash));
	}
	
	@Override
	public Serializer getSerializer() {
		return writer -> {
			writer.writeInt(fullHash);
			writer.writeInt(modHash);
		};
	}

}
