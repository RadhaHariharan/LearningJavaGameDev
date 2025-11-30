package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class Vertex {

	public Vector3f position;
	public Vector3f normal;
	public Colour colour;

	public Vertex(Vector3f position, Vector3f normal, Colour colour) {
		this.position = position;
		this.normal = normal;
		this.colour = colour;
	}

}
