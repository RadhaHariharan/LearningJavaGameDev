package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

/**
 * Takes a line of vertices, copies and mirrors it horizontally, and fills in the triangles between the two lines.
 *
 */
public class VertexFiller {
	
	private final Vector2f[] vertices;

	private final Colour colour;
	private final Processor generator;

	private boolean mirrorZ;
	
	public VertexFiller(Vector2f[] vertices, Colour colour, Processor generator) {
		this.vertices = vertices;
		this.colour = colour;
		this.generator = generator;
	}
	
	public void generate(boolean mirrorZ) {
		this.mirrorZ = mirrorZ;
		for(int i=0;i<vertices.length-1;i++) {
			generateQuad(i);
		}
	}
	
	private void generateQuad(int i) {
		Vector3f[] positions = generateQuadVertexPositions(i);
		ModelUtils.processQuad(positions, ModelUtils.UP, colour, generator);
	}
	
	private Vector3f[] generateQuadVertexPositions(int index) {
		Vector3f[] positions = new Vector3f[4];
		positions[0] = generateVertex(vertices[index], mirrorZ);
		positions[1] = generateVertex(vertices[index+1], mirrorZ);
		positions[2] = generateVertex(vertices[index+1], !mirrorZ);
		positions[3] = generateVertex(vertices[index], !mirrorZ);	
		return positions;
	}
	
	private Vector3f generateVertex(Vector2f pos2d, boolean mirrorX) {
		float xPos = mirrorX ? 1 - pos2d.x : pos2d.x;
		float zPos = mirrorZ ? 1-pos2d.y : pos2d.y;
		return new Vector3f(xPos, 0, zPos);
	}

}
