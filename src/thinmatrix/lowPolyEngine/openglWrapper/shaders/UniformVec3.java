package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector3f;

public class UniformVec3 extends Uniform {
	
	private float currentX;
	private float currentY;
	private float currentZ;
	private boolean used = false;

	public UniformVec3(String name) {
		super(name);
	}

	public void loadVec3(Vector3f vector) {
		loadVec3(vector.x, vector.y, vector.z);
	}

	public void loadVec3(float x, float y, float z) {
		if (used && x == currentX && y == currentY && z == currentZ) {
			return;
		}
		this.used = true;
		this.currentX = x;
		this.currentY = y;
		this.currentZ = z;
		GL20.glUniform3f(super.getLocation(), x, y, z);
	}

	public static UniformVec3[] createArray(int count, String name){
		UniformVec3[] array = new UniformVec3[count];
		for(int i = 0; i<count; i++){
			array[i] = new UniformVec3(name + "[" + i + "]");
		}
		return array;
	}

}
