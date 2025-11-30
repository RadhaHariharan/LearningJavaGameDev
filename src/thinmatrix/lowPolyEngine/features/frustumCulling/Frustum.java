package thinmatrix.lowPolyEngine.features.frustumCulling;

import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class Frustum {

	public static final int VERTEX_COUNT = 8;

	public final Plane[] planes;//facing in to the frustum
	public final Vector4f[] vertices;
	
	public Frustum(Plane[] planes, Vector4f[] frustumVertices){
		this.planes = planes;
		this.vertices = frustumVertices;
	}
	
	public static Frustum create(Vector4f[] vertices) {
		Plane[] planes = createPlanes(vertices);
		return new Frustum(planes, vertices);
	}
	
	private static Plane[] createPlanes(Vector4f[] vertices) {
		Plane[] planes = new Plane[5];
		planes[0] = Plane.getFromTriangle(new Vector3f(vertices[0]), new Vector3f(vertices[1]), new Vector3f(vertices[5]));//top
		planes[1] = Plane.getFromTriangle(new Vector3f(vertices[0]), new Vector3f(vertices[4]), new Vector3f(vertices[2]));//right
		planes[2] = Plane.getFromTriangle(new Vector3f(vertices[1]), new Vector3f(vertices[0]), new Vector3f(vertices[2]));//near
		planes[3] = Plane.getFromTriangle(new Vector3f(vertices[7]), new Vector3f(vertices[3]), new Vector3f(vertices[6]));//bottom
		planes[4] = Plane.getFromTriangle(new Vector3f(vertices[1]), new Vector3f(vertices[3]), new Vector3f(vertices[7]));//left
		return planes;
	}

}
