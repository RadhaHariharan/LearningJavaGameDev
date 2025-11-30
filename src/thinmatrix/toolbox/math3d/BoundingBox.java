package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public class BoundingBox {

	private final Vector3f[] vertices;
	public final TransformBox transformBox;//could remove - for rendering the box

	public BoundingBox(Vector3f[] vertices, TransformBox transformBox){
		if(vertices.length != 8){
			throw new IllegalArgumentException("Bounding box must have 8 vertices!");
		}
		this.vertices = vertices;
		this.transformBox = transformBox;
	}

	public Vector3f[] getVertices() {
		return vertices;
	}

	public void transform(Matrix4f transform){
		for(Vector3f vertex : vertices){
			Maths.transform3dVector(transform, vertex);
		}
		transformBox.transform(transform);
	}

	public static BoundingBox fromAabb(Aabb aabb){
		TransformBox transformBox = TransformBox.fromAabb(aabb);
		return new BoundingBox(aabb.generateVertices(), transformBox);
	}

}
