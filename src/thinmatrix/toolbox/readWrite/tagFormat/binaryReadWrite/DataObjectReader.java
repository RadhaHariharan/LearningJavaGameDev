package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveData;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveType;

import java.util.HashMap;
import java.util.Map;

public class DataObjectReader {
	
	private final Reader reader;
	
	public DataObjectReader(Reader reader) {
		this.reader = reader;
	}
	
	public DataObject readNextDataObject() throws Exception{
		reader.readByte();//identifier
		reader.readInt();//hashId
		return readObject();
	}

	private DataObject readObject() throws Exception{
		//TODO should probably create empty data object here, then add attributes to it, lazy init the maps.
		Map<HashId, PrimitiveData> dataAttributes = new HashMap<>();
		Map<HashId, DataObject> objectAttributes = new HashMap<>();
		Map<HashId, DataObject[]> arrayAttributes = new HashMap<>();

		while(true) {
			byte identifier = reader.readByte();
			if(identifier == Identifiers.END_INDENTIFIER) {
				return new DataObject(dataAttributes, objectAttributes, arrayAttributes);
			}
			HashId id = new HashId(reader.readInt());
			if(identifier == Identifiers.START_INDENTIFIER) {
				DataObject previous = objectAttributes.put(id, readObject());
				if(previous!=null){
					ErrorManager.createErrorLog("Hash Collision", new ProgramError("HASH COLLISION WHEN READING DATA OBJECT!"));
				}
			}else if(identifier == Identifiers.OBJ_ARRAY_INDENTIFIER){
				DataObject[] previous = arrayAttributes.put(id, readObjectArray());
				if(previous!=null){
					ErrorManager.createErrorLog("Hash Collision", new ProgramError("HASH COLLISION WHEN READING DATA OBJECT - ARRAY!"));
				}
			}else {
				PrimitiveData previous = dataAttributes.put(id, readPrimitive(identifier));
				if(previous!=null){
					ErrorManager.createErrorLog("Hash Collision", new ProgramError("HASH COLLISION WHEN READING DATA OBJECT - PRIMITIVE!"));
				}
			}
		}
	}

	private DataObject[] readObjectArray() throws Exception{
		int length = reader.readInt();
		DataObject[] array = new DataObject[length];
		for(int i=0;i<length;i++){
			array[i] = readNextDataObject();
		}
		return array;
	}

	private PrimitiveData readPrimitive(byte identifier) throws Exception{
		PrimitiveType type = PrimitiveType.values()[identifier];
		//TODO binaryLoaders.get(type).load(reader);
		PrimitiveData data = type.createNew();
		data.loadValue(reader);
		return data;
	}
	
	public void close() {
		reader.close();
	}

}
