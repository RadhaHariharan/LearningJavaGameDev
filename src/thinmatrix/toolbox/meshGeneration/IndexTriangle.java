package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Triangle;
import thinmatrix.toolbox.math3d.Vertex;

public class IndexTriangle {

	private final Vector2f[] allVertices;
	private final int[] indices;
	
	public IndexTriangle(int i0, int i1, int i2, Vector2f[] allVertices) {
		this.allVertices = allVertices;
		this.indices = new int[] {i0, i1, i2};
	}
	
	public IndexEdge getIndexEdge(int index) {
		int secondIndex = index == 2 ? 0 : index + 1;
		return new IndexEdge(indices[index], indices[secondIndex], allVertices);
	}
	
	public Triangle getTriangle(float height) {
		Vertex v0 = getVertex(indices[0], height);
		Vertex v1 = getVertex(indices[1], height);
		Vertex v2 = getVertex(indices[2], height);
		return new Triangle(v0, v1,v2);
	}
	
	private Vertex getVertex(int index, float height) {
		return new Vertex(new Vector3f(allVertices[index].x, height, allVertices[index].y), new Vector3f(0,1,0));
	}
	
}
