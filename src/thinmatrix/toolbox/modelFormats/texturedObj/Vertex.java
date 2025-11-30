package thinmatrix.toolbox.modelFormats.texturedObj;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public class Vertex {

	public final Vector3f position;
	public final Vector2f textureCoords;
	
	public Vertex(Vector3f position, Vector2f textureCoords) {
		this.position = position;
		this.textureCoords = textureCoords;
	}
	
	public void print() {
		System.out.println("Position: "+position + ", texCoord: "+textureCoords);
	}
	
}
