package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

import java.util.ArrayDeque;

public class MeshBuilder {//TODO package? Maybe even in LowPolyEngine?
	
	private ArrayDeque<Vertex> vertices = new ArrayDeque<>();
	
	public void addVertex(Vector3f position, Vector3f normal, Colour colour) {
		vertices.add(new Vertex(position, normal, colour));
	}
	
	public void addVertex(Vertex vertex) {
		vertices.add(vertex);
	}
	
	public int getVertexCount() {
		return vertices.size();
	}
	
	public int getByteSize() {
		return getVertexCount() * VertexByteArrayBuilder.BYTES_PER_VERTEX;
	}
	
	public final byte[] generateByteData() {
		VertexByteArrayBuilder builder = initByteArrayBuilder();
		for(Vertex vertex : vertices) {
			builder.storeVertex(vertex);
		}
		return builder.getByteArray();
	}
	
	protected VertexByteArrayBuilder initByteArrayBuilder() {
		return VertexByteArrayBuilder.createEmpty(vertices.size());
	}

	protected ArrayDeque<Vertex> getVertices(){
		return vertices;
	}
	
}
