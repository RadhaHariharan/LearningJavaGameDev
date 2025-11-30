package thinmatrix.toolbox.readWrite.csvSimplified;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Writer;

import java.io.*;
import java.util.Collection;

public class CsvWriter implements Writer {

	private final String separator;
	private final PrintWriter writer;
	
	private boolean first = true;

	public static CsvWriter open(File file) throws Exception{
		PrintWriter writer = new PrintWriter(new FileWriter(file));
		return new CsvWriter(writer, FileUtils.SEPARATOR);
	}
	
	public CsvWriter(PrintWriter writer, String separator){
		this.separator = separator;
		this.writer = writer;
	}

	@Override
	public void writeString(String value) {
		if (!first) {
			writer.print(separator);
		}
		first = false;
		writer.print(value);
	}

	@Override
	public void writeInt(int i) {
		writeString(Integer.toString(i));
	}

	@Override
	public void writeFloat(float f) {
		writeString(Float.toString(f));
	}

	@Override
	public void writeBoolean(boolean bool) {
		writeInt(FileUtils.booleanToInt(bool));
	}
	
	@Override
	public void writeVec3(Vector3f vector) {
		writeFloat(vector.x);
		writeFloat(vector.y);
		writeFloat(vector.z);
	}
	
	@Override
	public void writeVec2(Vector2f vector) {
		writeFloat(vector.x);
		writeFloat(vector.y);
	}

	@Override
	public void close() {
		writer.close();
	}

	@Override
	public void writeByte(byte value) throws IOException {
		writeInt(value);
	}

	@Override
	public void writeLong(long value) throws IOException {
		writeString(Long.toString(value));
	}

	@Override
	public void writeShort(short value) throws IOException {
		writeString(Short.toString(value));
	}

	@Override
	public void writeAsynchronousChunk(ByteArrayOutputStream stream) throws IOException {

	}

	@Override
	public void writeBytesData(byte[] data) throws IOException {	
		for(byte b : data) {
			writeByte(b);
		}
	}

	@Override
	public void writeByteArray(byte[] data) throws IOException {
		writeInt(data.length);
		writeBytesData(data);
	}

	public void nextLine() {
		writer.println();
		first = true;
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
