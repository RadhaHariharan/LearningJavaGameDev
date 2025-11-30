package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Vector3f;

public class Triangle {
	
	private final Vertex p0, p1, p2;
	
	public Triangle(Vertex p0, Vertex p1, Vertex p2){
		this.p0 = p0;
		this.p1 = p1;
		this.p2 = p2;
	}

	public Vertex getP0() {
		return p0;
	}

	public Vertex getP1() {
		return p1;
	}

	public Vertex getP2() {
		return p2;
	}
	
	@Override
	public String toString() {
		return "Triangle [p0=" + p0 + ", p1=" + p1 + ", p2=" + p2 + "]";
	}

	public static Triangle newTriangle(Vector3f p0, Vector3f p1, Vector3f p2, Vector3f normal) {
		Vertex v0 = new Vertex(p0, normal);
		Vertex v1 = new Vertex(p1, normal);
		Vertex v2 = new Vertex(p2, normal);
		return new Triangle(v0, v1, v2);
	}

}
