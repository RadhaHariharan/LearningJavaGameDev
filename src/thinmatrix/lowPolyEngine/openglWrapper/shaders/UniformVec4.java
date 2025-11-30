package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class UniformVec4 extends Uniform {

	public UniformVec4(String name) {
		super(name);
	}

	public void loadVec4(Vector4f vector) {
		loadVec4(vector.x, vector.y, vector.z, vector.w);
	}

	public void loadVec4(float x, float y, float z, float w) {
		GL20.glUniform4f(super.getLocation(), x, y, z, w);
	}
	
	public void loadVec4(Vector3f vector, float w) {
		GL20.glUniform4f(super.getLocation(), vector.x, vector.y, vector.z, w);
	}
	
	public void loadVec4(Vector2f vec0, Vector2f vec1) {
		GL20.glUniform4f(super.getLocation(), vec0.x, vec0.y, vec1.x, vec1.y);
	}

	public static UniformVec4[] createArray(int count, String name){
		UniformVec4[] array = new UniformVec4[count];
		for(int i = 0; i<count; i++){
			array[i] = new UniformVec4(name + "[" + i + "]");
		}
		return array;
	}

}
