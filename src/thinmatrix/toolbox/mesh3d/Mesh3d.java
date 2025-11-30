package thinmatrix.toolbox.mesh3d;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.Rotation;
import thinmatrix.toolbox.meshBuilding.Vertex;

public class Mesh3d extends IndexedMesh{
	
	/**
	 * Duplicates the last "count" vertices in the mesh, appending them to the end of the mesh's vertices.
	 * @param count - The number of vertices to be copied.
	 */
	public void repeatPreviousVertices(int count) {
		int startIndex = vertices.size()-count;
		for(int i=0;i<count;i++) {
			Vertex vertex = vertices.get(i+startIndex);
			addVertex(new Vector3f(vertex.position), vertex.normal, vertex.colour);
		}
	}
	
	public void transformSection(Vector3f translate, Rotation rotation) {
		for(int i=super.getSectionStartIndex();i<super.getSectionStartIndex()+super.getCurrentSectionVertexCount();i++) {
			Vertex vertex = super.vertices.get(i);
			vertex.position = new Vector3f(vertex.position);
			rotation.applyTileRotation(vertex.position);
			Vector3f.add(vertex.position, translate, vertex.position);
			vertex.normal = new Vector3f(vertex.normal);
			rotation.applyRotationToVec3(vertex.normal);
		}
	}
	
	public void rotateSection(Rotation rotation) {
		for(int i=0;i<getCurrentSectionVertexCount();i++) {
			Vertex vertex = super.vertices.get(getSectionStartIndex()+i);
			vertex.position = new Vector3f(vertex.position);
			rotation.applyTileRotation(vertex.position);
			vertex.normal = new Vector3f(vertex.normal);
			rotation.applyRotationToVec3(vertex.normal);
		}
	}
	
	public void copyAndRotateSection(Rotation rotation) {
		int count = super.getCurrentSectionVertexCount();
		repeatPreviousVertices(count);
		for(int i=0;i<count;i++) {
			Vertex vertex = vertices.get(count+i);
			rotation.applyTileRotation(vertex.position);
		}
	}
	
	/**Adds an extra mesh to this mesh, applying a transform to the extra mesh data.
	 * @param extraMeshData
	 * @param rotation
	 */
	public void append(Mesh3d extraMeshData, Rotation rotation) {
		startNewSection();
		for(Vertex vertex : extraMeshData.vertices) {
			Vector3f position = new Vector3f(vertex.position);
			rotation.applyTileRotation(position);
			Vector3f normal = new Vector3f(vertex.normal);
			rotation.applyRotationToVec3(normal);
			super.addVertex(position, normal, vertex.colour);
		}
		int indexOffset = super.getSectionStartIndex();
		for(Integer index : extraMeshData.indices) {
			super.indices.add(index + indexOffset);
		}
	}
	
	/**Adds an extra mesh to this mesh.
	 * @param extraMeshData
	 */
	public void append(Mesh3d extraMeshData) {
		startNewSection();
		super.vertices.addAll(extraMeshData.vertices);
		for(Vertex vertex : extraMeshData.vertices) {
			super.addVertex(new Vector3f(vertex.position), vertex.normal, vertex.colour);
		}
		int indexOffset = super.getSectionStartIndex();
		for(Integer index : extraMeshData.indices) {
			super.indices.add(index + indexOffset);
		}
	}

	/**
	 * Overwrites the height value (y position) of the last "count" vertices in the mesh.
	 * @param count - The number of vertices.
	 * @param height - The new height of the vertices
	 */
	public void setHeightOfPreviousVertices(int count, float height) {
		int startIndex = vertices.size()-count;
		for(int i=startIndex;i<vertices.size();i++) {
			Vertex vertex = vertices.get(i);
			vertex.position.y = height;
		}
	}
	
	/**
	 * Connects up a fan of triangles.
	 * 
	 * @param fanCenter
	 * @param fanPoints - defined anti-clockwise.
	 */
	public void fan(int fanCenter, int... fanPoints) {
		for (int i = 0; i < fanPoints.length - 1; i++) {
			generateTriangle(fanCenter, fanPoints[i], fanPoints[i + 1]);
		}
	}
	
	/**Connects vertices to form a triangle fan.
	 * @param fanCenterIndex - The index of the center vertex.
	 * @param fanPointStartIndex - The index of the start vertex of the outer vertices (defined anti-clockwise, and must be stored consecutively).
	 * @param numberOfCurveVertices - The number of outer vertices.
	 */
	public void fan(int fanCenterIndex, int fanPointStartIndex, int numberOfCurveVertices) {
		for (int i = 0; i < numberOfCurveVertices-1; i++) {
			generateTriangle(fanCenterIndex, fanPointStartIndex + i, fanPointStartIndex + i + 1);
		}
	}

	/**
	 * @param centerIndex           - The index of the center vertex.
	 * @param numberOfCurveVertices - The number of curve vertices. These indices
	 *                              must be consecutive and start directly after the
	 *                              center index. They are assumed to be in anti-clockwise order.
	 */
	public void fan(int centerIndex, int numberOfCurveVertices) {
		for (int i = 1; i < numberOfCurveVertices; i++) {
			generateTriangle(centerIndex, centerIndex + i, centerIndex + i + 1);
		}
	}
	
	public void fanLoop(int centerIndex, int numberOfCurveVertices) {
		for (int i = 1; i < numberOfCurveVertices; i++) {
			generateTriangle(centerIndex, centerIndex + i, centerIndex + i + 1);
		}
		generateTriangle(centerIndex + 1, centerIndex, centerIndex+numberOfCurveVertices);
	}

	/**
	 * Creates a wall of quads between two rows of vertices. The rows must have the
	 * same number of vertices.
	 * 
	 * @param topRow    - Listed Left-to-right
	 * @param bottomRow - Listed Left-to-right
	 */
	public void fill(int[] topRow, int[] bottomRow) {
		if (topRow.length != bottomRow.length)
			throw new ProgramError("Row lengths need to be the same!");
		for (int i = 0; i < topRow.length - 1; i++) {
			generateQuad(topRow[i], bottomRow[i], topRow[i + 1], bottomRow[i + 1]);
		}
	}

	/**
	 * Fills in the quads between two rows of (equal numbered) vertices, left to
	 * right. The vertices must all be stored consecutively, starting with the top
	 * row (leftmost vertex), and ordered left to right (when looking at the front).
	 * 
	 * @param topRowStartIndex - index of the first top row vertex.
	 * @param verticesPerRow   - number of vertices per row.
	 */
	public void fill(int topRowStartIndex, int verticesPerRow) {
		int bottomRowStartIndex = topRowStartIndex + verticesPerRow;
		for (int i = 0; i < verticesPerRow - 1; i++) {
			generateQuad(topRowStartIndex + i, bottomRowStartIndex + i, bottomRowStartIndex + i + 1,
					topRowStartIndex + i + 1);
		}
	}
	
	public void fillLoop(int topRowStartIndex, int verticesPerRow) {
		int bottomRowStartIndex = topRowStartIndex + verticesPerRow;
		for (int i = 0; i < verticesPerRow - 1; i++) {
			generateQuad(topRowStartIndex + i, bottomRowStartIndex + i, bottomRowStartIndex + i + 1,
					topRowStartIndex + i + 1);
		}
		generateQuad(topRowStartIndex+verticesPerRow-1, bottomRowStartIndex +verticesPerRow-1, bottomRowStartIndex,
				topRowStartIndex);
	}
	
	/**
	 * Fills in the quads between two rows of (equal numbered) vertices, left to
	 * right. The vertices in each row must all be stored consecutively, starting leftmost vertex, and ordered left to right (when looking at the front).
	 * 
	 * @param topRowStartIndex - index of the first top row vertex.
	 * @param bottomRowStartIndex - index of the first bottom row vertex.
	 * @param verticesPerRow - number of vertices per row.
	 */
	public void fill(int topRowStartIndex, int bottomRowStartIndex, int verticesPerRow) {
		for (int i = 0; i < verticesPerRow - 1; i++) {
			generateQuad(topRowStartIndex + i, bottomRowStartIndex + i, bottomRowStartIndex + i + 1,
					topRowStartIndex + i + 1);
		}
	}

	/**
	 * Adds the 2D (x,z) vertices to the mesh, at the given height value, all with the same normal.
	 * 
	 * @param vertices
	 * @param yPos
	 * @param normal
	 */
	public void storeVerticesAtHeight(float yPos, Vector3f normal, Vector2f... vertices) {
		for (Vector2f vertex : vertices) {
			addVertex(vertex.x, yPos, vertex.y, normal);
		}
	}
	
	public void generateQuadWithFaceNormal(int p0, int p1, int p2, int p3) {
		super.generateQuad(p0, p1, p2, p3);
		Vector3f normal = Maths.calcNormalOfTriangle(getSectionVertex(p0).position, getSectionVertex(p1).position, getSectionVertex(p2).position);
		getSectionVertex(p0).normal = normal;
		getSectionVertex(p1).normal = normal;
		getSectionVertex(p2).normal = normal;
		getSectionVertex(p3).normal = normal;
	}
	

}
