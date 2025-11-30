package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Writer;
import thinmatrix.toolbox.readWrite.binary.BinaryWriter;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.PrimitiveType;

import java.io.IOException;
import java.util.Collection;

public class DataObjectWriter {

	private final Writer writer;

	public DataObjectWriter(Writer writer) {
		this.writer = writer;
	}

	public void writeHashedIdObject(HashedIdExportable object) throws Exception {
		HashedIdSerializer serializer = object.getHashedSerializer();
		writeObject(serializer.getHashId(), serializer);
	}

	public void writeObject(String id, HashedExportable object) throws Exception {
		HashId hashId = HashId.gen(id);
		writeObject(hashId, object.getSerializer());
	}

	public void writeObject(HashId id, HashedExportable object) throws Exception {
		writeObject(id, object.getSerializer());
	}

	public void writeObject(HashId id, HashedSerializer serializer) throws Exception {
		if (!serializer.hasExport())
			return;
		writer.writeByte(Identifiers.START_INDENTIFIER);
		writer.writeInt(id.hashCode());
		serializer.writeData(this);
		writer.writeByte(Identifiers.END_INDENTIFIER);
	}

	public void writeObjectArray(String id, HashedExportable[] objects) throws Exception {
		writer.writeByte(Identifiers.OBJ_ARRAY_INDENTIFIER);
		writer.writeInt(HashId.gen(id).hashCode());
		writer.writeInt(objects.length);
		for (HashedExportable object : objects) {
			writeObject(HashId.NULL, object);
		}
	}

	public void writeObjectArray(String id, Collection<? extends HashedExportable> objects) throws Exception {
		writer.writeByte(Identifiers.OBJ_ARRAY_INDENTIFIER);
		writer.writeInt(HashId.gen(id).hashCode());
		writer.writeInt(objects.size());
		for (HashedExportable object : objects) {
			writeObject(HashId.NULL, object);
		}
	}

	/**
	 * Allows the exporting of objects that still use the normal serializable system.
	 *
	 * @param id     The id of the object
	 * @param object The object to be exported
	 * @throws Exception If the object cannot be exported
	 */
	public void writeSerializable(String id, Exportable object) throws Exception {
		BinaryWriter byteArrayWriter = BinaryWriter.openByteArrayWriter();
		byteArrayWriter.writeObject(object);
		byteArrayWriter.close();
		writePrimitiveHeader(id, PrimitiveType.BYTE_ARRAY);
		writer.writeByteArray(byteArrayWriter.getDataAsBytes());
	}

	/**
	 * Writes an array of objects that still use the normal serializable system. The items are saved as a byte[]
	 * attribute. The byte[] is a stream of data, first containing an int indicating the size of the array, followed by
	 * the serialized objects.
	 *
	 * @param id      The id of the object
	 * @param objects The objects to be exported
	 * @throws Exception If the objects cannot be exported
	 */
	public void writeSerializableArray(String id, Collection<? extends Exportable> objects) throws Exception {
		BinaryWriter byteArrayWriter = BinaryWriter.openByteArrayWriter();
		byteArrayWriter.writeObjectList(objects);
		byteArrayWriter.close();
		writePrimitiveHeader(id, PrimitiveType.BYTE_ARRAY);
		writer.writeByteArray(byteArrayWriter.getDataAsBytes());
	}

	public void writeFloat(String id, float value) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.FLOAT);
		writer.writeFloat(value);
	}

	public void writeInt(String id, int value) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.INT);
		writer.writeInt(value);
	}

	public void writeIntArray(String id, int[] array) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.INT_ARRAY);
		writer.writeInt(array.length);
		for (int i : array) {
			writer.writeInt(i);
		}
	}

	public void writeLong(String id, long value) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.LONG);
		writer.writeLong(value);
	}

	public void writeBoolean(String id, boolean value) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.BOOLEAN);
		writer.writeBoolean(value);
	}

	public void writeString(String id, String value) throws Exception {
		writePrimitiveHeader(id, PrimitiveType.STRING);
		writer.writeString(value);
	}

	public void close() throws IOException {
		writer.close();
	}

	private void writePrimitiveHeader(String id, PrimitiveType type) throws Exception {
		writer.writeByte((byte) type.ordinal());
		writer.writeInt(HashId.gen(id).hashCode());
	}

}
