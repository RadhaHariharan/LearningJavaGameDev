package thinmatrix.toolbox.readWrite;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;

public class LineSplitter {
	
	private int pointer = 0;
	private String[] data;
	
	public LineSplitter(String string, String separator){
		data = string.split(separator);
	}
	
	public int getDataCount() {
		return data.length;
	}
	
	public String peek() {
		return data[pointer];
	}
	
	public String getNextString(){
		return data[pointer++];
	}
	
	public int getNextInt(){
		return Integer.parseInt(data[pointer++]);
	}
	
	public long getNextLong(){
		return Long.parseLong(data[pointer++]);
	}
	
	public float getNextFloat(){
		return Float.parseFloat(data[pointer++]);
	}
	
	public Vector3f getNextVec3(){
		float x = getNextFloat();
		float y = getNextFloat();
		float z = getNextFloat();
		return new Vector3f(x,y,z);
	}
	
	public Vector2f getNextVec2(){
		float x = getNextFloat();
		float y = getNextFloat();
		return new Vector2f(x,y);
	}
	
	public double getNextDouble(){
		return Double.parseDouble(data[pointer++]);
	}
	
	public boolean getNextBool(){
		return FileUtils.readBoolean(data[pointer++]);
	}
	
	public boolean hasMoreValues(){
		return pointer < data.length;
	}

}
