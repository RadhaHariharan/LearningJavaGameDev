package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Vector3f;

public class Vertex {
	
	private final Vector3f position;
	private final Vector3f normal;
	
	public Vertex(Vector3f position, Vector3f normal){
		this.position = position;
		this.normal = normal;
	}

	public Vector3f getPosition() {
		return position;
	}

	public Vector3f getNormal() {
		return normal;
	}

	@Override
	public String toString() {
		return "Vertex [position=" + position + "]";
	}

}
