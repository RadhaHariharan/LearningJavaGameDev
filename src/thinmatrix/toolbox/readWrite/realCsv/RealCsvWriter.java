package thinmatrix.toolbox.readWrite.realCsv;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class RealCsvWriter {
	
	private PrintWriter writer;
	private boolean first = true;

	public static RealCsvWriter open(File file) throws Exception{
		PrintWriter writer = new PrintWriter(new FileWriter(file));
		return new RealCsvWriter(writer);
	}
	
	public RealCsvWriter(PrintWriter writer){
		this.writer = writer;
	}

	public void writeValue(String value) {
		if (!first)
			writer.print(",");
		first = false;
		boolean surround = value.contains(",");
		if(surround)
			writer.print("\"");
		writer.print(value);
		if(surround)
			writer.print("\"");
	}

	public void writeInt(int i) {
		writeValue(Integer.toString(i));
	}

	public void writeFloat(float f) {
		writeValue(Float.toString(f));
	}

	public void writeBoolean(boolean bool) {
		writeInt(FileUtils.booleanToInt(bool));
	}
	
	public void writeVector(Vector3f vector) {
		writeFloat(vector.x);
		writeFloat(vector.y);
		writeFloat(vector.z);
	}
	
	public void writeVector(Vector2f vector) {
		writeFloat(vector.x);
		writeFloat(vector.y);
	}

	public void nextLine() {
		writer.println();
		first = true;
	}

	public void close() {
		writer.close();
	}
	
}
