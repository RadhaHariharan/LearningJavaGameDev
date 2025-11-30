package thinmatrix.toolbox.readWrite.cbaFiles;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class CbaWriter implements AutoCloseable {
	
	private final PrintWriter writer;
	
	private int tabDepth = 0;
	
	private CbaWriter(PrintWriter writer) {
		this.writer = writer;
	}

	@Override
	public void close() throws Exception {
		writer.close();
	}

	public void writeObjectStart(){
		writeObjectStart(null);
	}
	
	public void writeObjectStart(String name) {
		writeTabs();
		if(name!=null) {
			writer.print(name + " = ");
		}
		writer.println("{");
		tabDepth++;
	}
	
	public void writeObjectArrayStart(String name) {
		writeTabs();
		if(name!=null) {
			writer.print(name + " = ");
		}
		writer.println("[");
		tabDepth++;
	}
	
	public void writeObjectEnd() {
		tabDepth--;
		writeTabs();
		writer.println("}");
	}
	
	public void writeObjectArrayEnd() {
		tabDepth--;
		writeTabs();
		writer.println("]");
	}
	
	public void writeFloat(String name, float value) {
		writeString(name, Float.toString(value));
	}
	
	public void writeInt(String name, int value) {
		writeString(name, Integer.toString(value));
	}

	public void writeBoolean(String name, boolean value) {
		writeString(name, Boolean.toString(value));
	}
	
	public void writeColour(String name, Colour colour) {
		writeVec3(name, colour.getVector());
	}
	
	public void writeVec3(String name, Vector3f vector) {
		String vectorString = vector.x + ";"+vector.y+";"+vector.z;
		writeString(name, vectorString);
	}
	
	public void writeFloatArray(String name, float[] array) {
		StringBuilder arrayString = new StringBuilder();
		for(int i=0;i<array.length;i++) {
			if(i != 0) {
				arrayString.append(";");
			}
			arrayString.append(array[i]);
		}
		writeString(name, arrayString.toString());
	}
	
	public void writeFloatList(String name, List<Float> array) {
		StringBuilder arrayString = new StringBuilder();
		for(int i=0;i<array.size();i++) {
			if(i != 0) {
				arrayString.append(";");
			}
			arrayString.append(array.get(i));
		}
		writeString(name, arrayString.toString());
	}
	
	public void writeIntList(String name, List<Integer> array) {
		StringBuilder arrayString = new StringBuilder();
		for(int i=0;i<array.size();i++) {
			if(i != 0) {
				arrayString.append(";");
			}
			arrayString.append(array.get(i));
		}
		writeString(name, arrayString.toString());
	}
	
	public void writeIntArray(String name, int[] array) {
		StringBuilder arrayString = new StringBuilder();
		for(int i=0;i<array.length;i++) {
			if(i != 0) {
				arrayString.append(";");
			}
			arrayString.append(array[i]);
		}
		writeString(name, arrayString.toString());
	}
	
	public void writeString(String name, String value) {
		writeTabs();
		writer.print(name + " = " + value);
		writer.println();
	}
	
	public static CbaWriter open(File cbaFile) throws Exception{
		PrintWriter writer = new PrintWriter(new FileWriter(cbaFile));
		return new CbaWriter(writer);
	}

	private void writeTabs() {
		for(int i=0;i<tabDepth;i++) {
			writer.print("\t");
		}
	}
	
}
