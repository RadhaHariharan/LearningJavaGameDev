package thinmatrix.toolbox.modelFormats.texturedObj;

import java.util.HashSet;
import java.util.Set;

public class TexturedModel {

	private Set<Triangle> triangles = new HashSet<>();
	
	public int getVertexCount() {
		return triangles.size() * 3;
	}
	
	public void addTriangle(Triangle triangle) {
		triangles.add(triangle);
	}
	
	public Set<Triangle> getTriangles(){
		return triangles;
	}

	public void print() {
		System.out.println("Model: ");
		for(Triangle triangle : triangles) {
			triangle.print();
		}
		System.out.println();
	}
	
	
	
}
