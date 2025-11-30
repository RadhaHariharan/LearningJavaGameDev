package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public class TransformBox {

	private final Matrix4f transformMatrix;

	public TransformBox(Matrix4f transformMatrix){
		this.transformMatrix = transformMatrix;
	}

	public Matrix4f getTransformMatrix() {
		return transformMatrix;
	}

	public void transform(Matrix4f matrix){
		Matrix4f.mul(matrix, transformMatrix, transformMatrix);
	}

	public static TransformBox fromAabb(Aabb aabb){
		Matrix4f matrix = new Matrix4f();
		matrix.setIdentity();
		matrix.translate(aabb.calculateCenter());
		matrix.scale(new Vector3f(aabb.getWidth(), aabb.getHeight(), aabb.getDepth()));
		return new TransformBox(matrix);
	}


}
