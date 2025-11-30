package thinmatrix.toolbox.mesh3d;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.meshBuilding.Vertex;
import thinmatrix.toolbox.meshGeneration.ModelUtils;

import java.util.ArrayList;
import java.util.List;

public class IndexedMesh {
	
	public final List<Vertex> vertices = new ArrayList<>();
	public final List<Integer> indices = new ArrayList<>();
	
	private Colour currentColour = new Colour();
	private int indexOffset = 0;

	public final void addVertex(float x, float y, float z, Vector3f normal, Colour colour) {
		addVertex(new Vector3f(x, y, z), normal, colour);
	}

	public void addVertex(Vector3f position, Vector3f normal, Colour colour) {
		vertices.add(new Vertex(position, normal, colour));
	}

	public void setCurrentColour(Colour colour) {
		this.currentColour = colour;
	}
	
	/**
	 * @param indexInSection - The index of the desired vertex within the current section.
	 * @return The vertex with the given index (within the current section).
	 */
	public Vertex getSectionVertex(int indexInSection) {
		return vertices.get(indexOffset + indexInSection);
	}
	
	public int getIndexCount() {
		return indices.size();
	}

	public final void addVertex(Vector3f position, Vector3f normal) {
		addVertex(position, normal, currentColour);
	}

	public final void addVertex(float x, float y, float z, Vector3f normal) {
		addVertex(x, y, z, normal, currentColour);
	}
	
	/**Adds a vertex with the current colour, and an UP normal. Usually used when the vertex normal is to be later calculated based on the face this vertex is part of.
	 * @param x
	 * @param y
	 * @param z
	 */
	public final void addVertex(float x, float y, float z) {
		addVertex(x, y, z, ModelUtils.UP, currentColour);
	}

	public void generateQuad(int p0, int p1, int p2, int p3) {
		generateTriangle(p0, p1, p2);
		generateTriangle(p0, p2, p3);
	}

	public void generateTriangle(int p0, int p1, int p2) {
		indices.add(p0 + indexOffset);
		indices.add(p1 + indexOffset);
		indices.add(p2 + indexOffset);
	}
	
	public int getSectionStartIndex() {
		return indexOffset;
	}

	public void startNewSection(Colour colour) {
		this.currentColour = colour;
		indexOffset = vertices.size();
	}
	
	public void startNewSection() {
		indexOffset = vertices.size();
	}

	public int getCurrentSectionVertexCount() {
		return vertices.size()-indexOffset;
	}

}
