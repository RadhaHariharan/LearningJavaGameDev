package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

import java.util.ArrayList;
import java.util.List;

public class ArrayMeshBuilder3d implements MeshBuilder3d{
	
	private final MeshBuilder mesh;
	
	private Colour currentColour = new Colour();
	private List<Vertex> vertices = new ArrayList<>();
	
	private int indexOffset = 0;
	
	public ArrayMeshBuilder3d(MeshBuilder mesh) {
		this.mesh = mesh;
	}

	@Override
	public void addVertex(float x, float y, float z, Vector3f normal, Colour colour) {
		vertices.add(new Vertex(new Vector3f(x, y, z), normal, colour));
	}

	@Override
	public void addVertex(Vector3f position, Vector3f normal, Colour colour) {
		vertices.add(new Vertex(position, normal, colour));
	}

	@Override
	public void setCurrentColour(Colour colour) {
		this.currentColour = colour;
	}

	@Override
	public void addVertex(Vector3f position, Vector3f normal) {
		addVertex(position, normal, currentColour);
	}

	@Override
	public void addVertex(float x, float y, float z, Vector3f normal) {
		addVertex(x, y, z, normal, currentColour);
	}

	@Override
	public void generateQuad(int p0, int p1, int p2, int p3) {
		generateTriangle(p0, p1, p2);
		generateTriangle(p0, p2, p3);
	}

	@Override
	public void generateTriangle(int p0, int p1, int p2) {
		mesh.addVertex(vertices.get(p0+indexOffset));
		mesh.addVertex(vertices.get(p1+indexOffset));
		mesh.addVertex(vertices.get(p2+indexOffset));
	}

	@Override
	public void startNewSection() {
		indexOffset = vertices.size();
	}

	@Override
	public int getCurrentSectionVertexCount() {
		return vertices.size()-indexOffset;
	}

	@Override
	public void repeatPreviousVertices(int count) {
		int startIndex = vertices.size()-count;
		for(int i=0;i<count;i++) {
			Vertex vertex = vertices.get(i+startIndex);
			addVertex(new Vector3f(vertex.position), vertex.normal, vertex.colour);
		}
	}

	@Override
	public void setHeightOfPreviousVertices(int count, float height) {
		int startIndex = vertices.size()-count;
		for(int i=startIndex;i<vertices.size();i++) {
			Vertex vertex = vertices.get(i);
			vertex.position.y = height;
		}
	}

}
