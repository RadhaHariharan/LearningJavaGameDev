package thinmatrix.toolbox.readWrite.tagFormat;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.binary.BinaryReader;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveData;

import java.util.LinkedHashMap;
import java.util.Map;

public class DataObject {
	
	private final Map<HashId, PrimitiveData> dataAttributes;
	private final Map<HashId, DataObject> objectAttributes;
	private final Map<HashId, DataObject[]> arrayAttributes;
	
	public DataObject(Map<HashId, PrimitiveData> dataAttributes, Map<HashId, DataObject> objectAttributes, Map<HashId, DataObject[]> arrayAttributes) {
		this.dataAttributes = dataAttributes;
		this.objectAttributes = objectAttributes;
		this.arrayAttributes = arrayAttributes;
	}

	public DataObject(){
		this.dataAttributes = new LinkedHashMap<>();
		this.objectAttributes = new LinkedHashMap<>();
		this.arrayAttributes = new LinkedHashMap<>();
	}

	public void addPrimitive(HashId id, PrimitiveData data){
		this.dataAttributes.put(id, data);
	}

	public void addObject(HashId id, DataObject object){
		objectAttributes.put(id, object);
	}

	public DataObject getObject(String id) {
		HashId hash = HashId.gen(id);
		return objectAttributes.get(hash);
	}

	public DataObject getObject(HashId id) {
		return objectAttributes.get(id);
	}

	/**Gets the array of objects with the given id. If no array is found, then an empty array is returned.
	 * @param id The id of the array.
	 * @return The array of objects with the given id, or an empty array if no array is found.
	 */
	public DataObject[] getObjectArray(String id) {
		HashId hash = HashId.gen(id);
		DataObject[] array = arrayAttributes.get(hash);
		return array == null ? new DataObject[0] : array;
	}

	public BinaryReader getSerializableReader(String id){
		byte[] data = getPrimitive(id).getAsByteArray();
		if(data == null)
			return null;
		return new BinaryReader(data);
	}

	public float getFloat(String id) {
		try {
			return getPrimitive(id).getAsFloat();
		}catch (Exception e){
			throw new ProgramError("No float attribute with ID: "+id);
		}
	}

	public float getFloat(String id, float defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsFloat();
	}

	public int getInt(String id) {
		try {
			return getPrimitive(id).getAsInt();
		}catch(Exception e){
			throw new ProgramError("No int attribute with ID: "+id);
		}
	}

	public int getInt(String id, int defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsInt();
	}

	public long getLong(String id) {
		return getPrimitive(id).getAsLong();
	}

	public long getLong(String id, long defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsLong();
	}

	public short getShort(String id) {
		return getPrimitive(id).getAsShort();
	}

	public short getShort(String id, short defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsShort();
	}

	public boolean getBoolean(String id) {
		return getPrimitive(id).getAsBoolean();
	}

	public boolean getBoolean(String id, boolean defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsBoolean();
	}

	public Vector2f getVec2(String id) {
		return getPrimitive(id).getAsVec2();
	}

	public Vector2f getVec2(String id, Vector2f defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsVec2();
	}

	public Vector3f getVec3(String id) {
		return getPrimitive(id).getAsVec3();
	}

	public Vector3f getVec3(String id, Vector3f defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsVec3();
	}

	public String getString(String id) {
		return getPrimitive(id).getAsString();
	}

	public Colour getColour(String id) {
		try {
			return getPrimitive(id).getAsColour();
		}catch(Exception e){
			throw new ProgramError("No colour attribute with ID: "+id);
		}
	}

	public String getString(String id, String defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsString();
	}

	public int[] getIntArray(String id) {
		return getPrimitive(id).getAsIntArray();
	}

	public int[] getIntArray(String id, int[] defaultValue) {
		PrimitiveData data = getPrimitive(id);
		return data == null ? defaultValue : data.getAsIntArray();
	}

	public PrimitiveData getPrimitive(String id) {
		return dataAttributes.get(HashId.gen(id));
	}

}
