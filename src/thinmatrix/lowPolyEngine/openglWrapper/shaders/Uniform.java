package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.opengl.GL20;

public abstract class Uniform {
	
	private static final int NOT_FOUND = -1;
	
	final String name;
	private int location;

	private boolean locationSet = false;

	protected Uniform(String name){
		this.name = name;
	}
	
	protected boolean storeUniformLocation(int programID){
		location = GL20.glGetUniformLocation(programID, name);
		this.locationSet = true;
		return location != NOT_FOUND;
	}
	
	protected int getLocation(){
		if(!locationSet){
			System.err.println("Tried to get location of uniform " + name + " before storing it!");
		}
		return location;
	}

}
