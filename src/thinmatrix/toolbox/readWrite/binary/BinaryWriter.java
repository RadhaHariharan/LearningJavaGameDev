package thinmatrix.toolbox.readWrite.binary;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Writer;

import java.io.*;
import java.util.Collection;

public class BinaryWriter implements Writer {

	private final OutputStream outputStream;
	private final DataOutputStream writer;

	public BinaryWriter(File file) throws Exception {
		this(new FileOutputStream(file));
	}
	
	public BinaryWriter(OutputStream outputStream) throws Exception {
		this.writer = new DataOutputStream(outputStream);
		this.outputStream = outputStream;
	}
	
	@Override
	public void writeBytesData(byte[] data) throws IOException {
		writer.write(data);
	}
	
	@Override
	public void writeByteArray(byte[] data) throws IOException {
		writeInt(data.length);
		writeBytesData(data);
	}

	@Override
	public void writeInt(int value) throws IOException {
			writer.writeInt(value);
	}
	
	@Override
	public void writeBoolean(boolean bool) throws IOException{
		writer.writeBoolean(bool);
	}

	@Override
	public void writeFloat(float value) throws IOException {
		writer.writeFloat(value);
	}

	@Override
	public void writeByte(byte value) throws IOException {
		writer.writeByte(value);
	}

	@Override
	public void writeLong(long value) throws IOException {
			writer.writeLong(value);
	}
	
	@Override
	public void writeShort(short value) throws IOException {
		writer.writeShort(value);
	}

	@Override
	public void writeString(String value) throws IOException {	
		writer.writeUTF(value);
	}

	@Override
	public void writeVec3(Vector3f vector) throws IOException {
		writeFloat(vector.x);
		writeFloat(vector.y);
		writeFloat(vector.z);
	}
	
	@Override
	public void writeVec2(Vector2f vector) throws IOException {
		writeFloat(vector.x);
		writeFloat(vector.y);
	}

	public byte[] getDataAsBytes() {
		if(outputStream instanceof ByteArrayOutputStream) {
			return ((ByteArrayOutputStream)outputStream).toByteArray();
		}else {
			System.err.println("Trying to get byte array from BinaryWriter that isn't backed up with a byte array.");
			return null;
		}
	}
	
	public ByteArrayOutputStream getByteStream() {
		if(outputStream instanceof ByteArrayOutputStream) {
			return ((ByteArrayOutputStream)outputStream);
		}else {
			System.err.println("Trying to get ByteArrayOutputStream from BinaryWriter that isn't backed up with a byte array.");
			return null;
		}
	}
	
	@Override
	public void writeAsynchronousChunk(ByteArrayOutputStream stream) throws IOException {
		int size = stream.size();
		writeInt(size);
		stream.writeTo(writer);
		stream.close();
	}

	@Override
	public void close() throws IOException {
		writer.close();
	}

	/**Opens a binary writer backed by a simple byte array.
	 * @return The binary writer.
	 * @throws Exception If the writer cannot be opened.
	 */
	public static BinaryWriter openByteArrayWriter() throws Exception {
		return new BinaryWriter(new ByteArrayOutputStream());
	}

	@Override
	public void writeObject(Exportable exportable) throws Exception {
		exportable.getSerializer().export(this);
	}

	@Override
	public void writeObjectList(Collection<? extends Exportable> exportables) throws Exception {
		writeInt(exportables.size());
		for(Exportable exportable : exportables) {
			writeObject(exportable);
		}
	}

}
