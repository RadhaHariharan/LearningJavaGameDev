package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.transforms.Transform;

public class TransformAabb extends Aabb{
	
	private final Aabb originalAabb;
	
	public TransformAabb(Aabb originalAabb) {
		super(originalAabb.mins, originalAabb.maxs);
		this.originalAabb = originalAabb;
	}
	
	public void transform(Transform transform) {
		Vector3f[] boxVertices = originalAabb.generateVertices();
		transformVertices(transform.getModelMatrix(), boxVertices);
		super.recalculate(boxVertices);
	}
	
	public void reset() {
		super.mins.set(originalAabb.mins);
		super.maxs.set(originalAabb.mins);
	}
	
	private void transformVertices(Matrix4f modelMatrix, Vector3f[] baseVertices) {
		for(Vector3f vertex : baseVertices) {
			Maths.transform3dVector(modelMatrix, vertex);
		}
	}

}
