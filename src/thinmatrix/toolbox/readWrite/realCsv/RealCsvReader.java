package thinmatrix.toolbox.readWrite.realCsv;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

public class RealCsvReader {
	
	private final BufferedReader reader;
	
	private RealCsvLine currentLine = null;
	
	private RealCsvReader(BufferedReader reader) {
		this.reader = reader;
	}
	
	public static RealCsvReader open(File file) throws Exception{
		BufferedReader reader = FileUtils.getReader(file);
		return new RealCsvReader(reader);
	}
	
	public static RealCsvReader open(File file, Charset charset) throws Exception{
		BufferedReader reader = FileUtils.getReader(file, charset);
		return new RealCsvReader(reader);
	}
	
	public static RealCsvReader open(MyFile file) throws Exception{
		BufferedReader reader = file.getReader();
		return new RealCsvReader(reader);
	}
	
	
	public String nextLine() {
		String newLine = null;
		try {
			newLine = reader.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		if(newLine == null)
			return null;
		this.currentLine = RealCsvLine.create(newLine);
		return newLine;
	}
	
	public String getNextValue() {
		return currentLine.next();
	}
	
	public void close() {
		try {
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int getNextInt(){
		return Integer.parseInt(getNextValue());
	}
	
	public long getNextLong(){
		return Long.parseLong(getNextValue());
	}
	
	public float getNextFloat(){
		return Float.parseFloat(getNextValue());
	}

	public boolean isEndOfLine() {
		return !currentLine.hasNext();
	}

	public boolean getNextBool(){
		return FileUtils.readBoolean(getNextValue());
	}
	
	public int[] getNextIntArray(){
		int count = getNextInt();
		int[] array = new int[count];
		for(int i=0;i<count;i++){
			array[i] = getNextInt();
		}
		return array;
	}
	
	public float[] getNextFloatArray(){
		int count = getNextInt();
		float[] array = new float[count];
		for(int i=0;i<count;i++){
			array[i] = getNextFloat();
		}
		return array;
	}

	public Vector3f getNextVector() {
		float x = getNextFloat();
		float y = getNextFloat();
		float z = getNextFloat();
		return new Vector3f(x, y, z);
	}

}
