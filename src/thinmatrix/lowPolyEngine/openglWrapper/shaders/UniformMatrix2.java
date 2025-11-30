package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Matrix2f;

import java.nio.FloatBuffer;

public class UniformMatrix2 extends Uniform{

	private static final FloatBuffer matrixBuffer = BufferUtils.createFloatBuffer(4);

	private boolean used = false;
	private final float[] currentMatrix = new float[4];

	public UniformMatrix2(String name) {
		super(name);
	}

	public void loadMatrix(Matrix2f matrix){
		if (sameAsCurrent(matrix))
			return;
		matrix.store(matrixBuffer);
		matrixBuffer.flip();
		GL20.glUniformMatrix2fv(super.getLocation(), false, matrixBuffer);
		this.used = true;
		this.currentMatrix[0] = matrix.m00;
		this.currentMatrix[1] = matrix.m01;
		this.currentMatrix[2] = matrix.m10;
		this.currentMatrix[3] = matrix.m11;
	}

	private boolean sameAsCurrent(Matrix2f matrix){
		return used && matrix.m00 == currentMatrix[0] && matrix.m01 == currentMatrix[1] && matrix.m10 == currentMatrix[2] && matrix.m11 == currentMatrix[3];
	}

}
