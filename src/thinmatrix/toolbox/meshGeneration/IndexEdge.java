package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.Triangle;

import java.util.Set;

public class IndexEdge {
	
	private final int point0;
	private final int point1;

	private final Vector2f[] vertices;
	
	public IndexEdge(int point0, int point1, Vector2f[] vertices) {
		this.vertices = vertices;
		this.point0 = point0;
		this.point1 = point1;
	}
	
	public void extend(float height, Set<Triangle> triangles) {
		Vector2f point2d0 = vertices[point0];
		Vector2f point2d1 = vertices[point1];
		Vector3f pos0 = new Vector3f(point2d0.x, height, point2d0.y);
		Vector3f pos1 = new Vector3f(point2d0.x, 0, point2d0.y);
		Vector3f pos2 = new Vector3f(point2d1.x, 0, point2d1.y);
		Vector3f pos3 = new Vector3f(point2d1.x, height, point2d1.y);
		Vector3f normal = Maths.calculateEdgeNormal(point2d0, point2d1);
		triangles.add(Triangle.newTriangle(pos0, pos1, pos3, normal));
		triangles.add(Triangle.newTriangle(pos3, pos1, pos2, normal));
	}
	
	public Vector2f getVertex0() {
		return vertices[point0];
	}
	
	public Vector2f getVertex1() {
		return vertices[point1];
	}
	
	@Override
	public int hashCode() {
		boolean point0Bigger = point0 > point1;
		int pointBig = point0Bigger ? point0 : point1;
		int pointSmall = point0Bigger ? point1 : point0;
		return pointSmall * 5000 + pointBig;
	}

	@Override
	public boolean equals(Object obj) {
		IndexEdge edge = (IndexEdge) obj;
		return obj.hashCode() == edge.hashCode();
	}
	

}
