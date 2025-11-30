package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;

public class MeshData {// TODO put somewhere in engine or toolbox maybe - very often used

	public static final int BYTES_PER_VERTEX = 12 + 4 + 4;

	private Vao vao;
	private Vbo vbo;

	private int vertexCount;//the active vertices in the vbo - not the total capacity of the vbo.

	private boolean loaded;

	public MeshData() {
		this.loaded = false;
	}

	public MeshData(Vao vao, Vbo vbo, int initialVertexCount) {
		this.vao = vao;
		this.vbo = vbo;
		this.vertexCount = initialVertexCount;
		this.loaded = true;
	}

	public void set(Vao vao, Vbo vbo, int vertexCount) {
		this.vao = vao;
		this.vbo = vbo;
		this.vertexCount = vertexCount;
		this.loaded = true;
	}

	public boolean isLoaded() {
		return loaded;
	}

	public void setVertexCount(int count) {
		this.vertexCount = count;
	}

	/**
	 * @return The capacity of the VBO in bytes.
	 */
	public long getVboCapacity() {
		return vbo.getByteSize();
	}
	
	/**
	 * @return The amount of the VBO that has active data in it (in bytes).
	 */
	public long getActiveByteSize() {
		return vertexCount * BYTES_PER_VERTEX;
	}

	public Vao getVao() {
		return vao;
	}

	public Vbo getMeshDataVbo() {
		return vbo;
	}

	/**
	 * @return The number of vertices contained in the VBO. When rendering this will
	 *         be used to determine how many vertices to render. Can be less than
	 *         the actual capacity of the VBO.
	 */
	public int getVertexCount() {
		return vertexCount;
	}

	public void cleanUp() {
		vao.delete(true);
	}
	
	public int getBytesPerVertex() {
		return BYTES_PER_VERTEX;
	}

}
