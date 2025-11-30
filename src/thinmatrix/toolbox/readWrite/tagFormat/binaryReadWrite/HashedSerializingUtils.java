package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;

/**
 * Utils for saving and loading hashed objects from the normal serializing code.
 */
public class HashedSerializingUtils {

	public static void loadHashedStateObject(HashedStateSerializer serializer, Reader reader) throws Exception{
		DataObjectReader dataReader = new DataObjectReader(reader);
		DataObject dataObject = dataReader.readNextDataObject();
		serializer.loadStateFromThisData(dataObject);
	}

	public static void saveHashedStateObject(HashedExportable object, Writer writer) throws Exception{
		DataObjectWriter dataWriter = new DataObjectWriter(writer);
		dataWriter.writeObject(HashId.NULL, object);
	}

}
