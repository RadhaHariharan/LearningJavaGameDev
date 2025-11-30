package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class QuadBuilder {

	private final Vector3f[] vertexPositions;
	private final Processor processor;
	
	private int index = 0;

	public QuadBuilder(int vertexCount, Processor processor) {
		this.vertexPositions = new Vector3f[vertexCount];
		this.processor = processor;
	}

	public void addVertex(float x, float y, float z) {
		addVertex(new Vector3f(x, y, z));
	}

	public void addVertex(Vector3f position) {
		vertexPositions[index++] = position;
	}
	
	public void processQuad(int vertIndex0, int vertIndex1, int vertIndex2, int vertIndex3, Vector3f norm, Colour col) {
		processor.processVertex(vertexPositions[vertIndex0], norm, col);
		processor.processVertex(vertexPositions[vertIndex1], norm, col);
		processor.processVertex(vertexPositions[vertIndex3], norm, col);
		processor.processVertex(vertexPositions[vertIndex3], norm, col);
		processor.processVertex(vertexPositions[vertIndex1], norm, col);
		processor.processVertex(vertexPositions[vertIndex2], norm, col);
	}

}
