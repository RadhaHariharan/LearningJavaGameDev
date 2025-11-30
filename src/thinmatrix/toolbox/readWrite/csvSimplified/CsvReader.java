package thinmatrix.toolbox.readWrite.csvSimplified;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;
import thinmatrix.toolbox.readWrite.LineSplitter;
import thinmatrix.toolbox.readWrite.Reader;

import java.io.*;

public class CsvReader implements Reader{

	private final String separator;
	private final BufferedReader reader;
	
	private LineSplitter splitter;
	
	public static CsvReader open(File file) throws FileNotFoundException{
		BufferedReader reader = FileUtils.getReader(file);
		return new CsvReader(reader, FileUtils.SEPARATOR);
	}
	
	public static CsvReader open(MyFile file) throws Exception{
		BufferedReader reader = file.getReader();
		return new CsvReader(reader, FileUtils.SEPARATOR);
	}
	
	public static CsvReader open(String data) throws Exception{
		BufferedReader reader = new BufferedReader(new StringReader(data));
		return new CsvReader(reader, FileUtils.SEPARATOR);
	}
	
	public CsvReader(BufferedReader reader, String separator)  {
		this.reader = reader;
		this.separator = separator;
	}

	public String nextLine() {
		String line = null;
		try {
			line = reader.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		if(line == null){
			return null;
		}
		this.splitter = new LineSplitter(line, separator);
		return line;
	}
	
	public String peek() {
		return splitter.peek();
	}
//	
//	public String getNextLabelString() {
//		getNextString();
//		return getNextString();
//	}
//	
//	public float getNextLabelFloat() {
//		getNextString();
//		return getNextFloat();
//	}
//	
//	public boolean getNextLabelBool() {
//		getNextString();
//		return getNextBool();
//	}
//	
//	public int getNextLabelInt() {
//		getNextString();
//		return getNextInt();
//	}
//	
//	public int[] getNextLabelIntArray(){
//		getNextString();
//		return getNextIntArray();
//	}
//	
//	public float[] getNextLabelFloatArray(){
//		getNextString();
//		return getNextFloatArray();
//	}
	
	public int[] readIntArray(){
		int count = readInt();
		int[] array = new int[count];
		for(int i=0;i<count;i++){
			array[i] = readInt();
		}
		return array;
	}
	
	public float[] readFloatArray(){
		int count = readInt();
		float[] array = new float[count];
		for(int i=0;i<count;i++){
			array[i] = readFloat();
		}
		return array;
	}

	@Override
	public String readString() {
		return splitter.getNextString();
	}

	@Override
	public int readInt() {
		return splitter.getNextInt();
	}

	@Override
	public long readLong() {
		return splitter.getNextLong();
	}

	@Override
	public float readFloat() {
		return splitter.getNextFloat();
	}

	public boolean isEndOfLine() {
		return !splitter.hasMoreValues();
	}

	@Override
	public boolean readBoolean() {
		return splitter.getNextBool();
	}

	@Override
	public Vector3f readVec3() {
		float x = splitter.getNextFloat();
		float y = splitter.getNextFloat();
		float z = splitter.getNextFloat();
		return new Vector3f(x, y, z);
	}
	
	@Override
	public Vector2f readVec2() {
		float x = splitter.getNextFloat();
		float y = splitter.getNextFloat();
		return new Vector2f(x, y);
	}

	public byte[] readBytes(int size) {
		byte[] array = new byte[size];
		for (int i = 0; i < array.length; i++) {
			array[i] = readByte();
		}
		return array;
	}

	public void close() {
		try {
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void skipBytes(int byteCount){
		readBytes(byteCount);
	}

	@Override
	public void skipByteArray(){
		readByteArray();
	}

	@Override
	public byte[] readByteArray(){
		int size = readInt();
		return readBytes(size);
	}

	@Override
	public short readShort() {
		return (short) readInt();
	}

	@Override
	public byte readByte() {
		return (byte) readInt();
	}

}
