package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public interface MeshBuilder3d {
	
	/**
	 * After calling this, user provided indices will index the vertices added from this point on. Vertices from previous sections can no longer be referenced.
	 */
	public void startNewSection();
	
	public void repeatPreviousVertices(int count);
	
	public void setHeightOfPreviousVertices(int count, float height);
	
	public int getCurrentSectionVertexCount();
	
	public void addVertex(float x, float y, float z, Vector3f normal, Colour colour);
	
	public void addVertex(Vector3f position, Vector3f normal, Colour colour);
	
	public void setCurrentColour(Colour colour);
	
	/**
	 * Adds a vertex using the current colour.
	 * @param position
	 * @param normal
	 */
	public void addVertex(Vector3f position, Vector3f normal);
	
	/**
	 * Adds a vertex using the current colour.
	 * @param x
	 * @param y
	 * @param z
	 * @param normal
	 */
	public void addVertex(float x, float y, float z, Vector3f normal);
	
	public void generateQuad(int p0, int p1, int p2, int p3);
	
	public void generateTriangle(int p0, int p1, int p2);

}
