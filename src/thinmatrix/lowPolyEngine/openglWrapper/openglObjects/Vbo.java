package thinmatrix.lowPolyEngine.openglWrapper.openglObjects;

import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL21;
import org.lwjgl.opengl.GL31;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class Vbo {

	private final int vboId;
	private final int type;
	private final int usage;

	private long sizeInBytes;

	private Vbo(int vboId, int type, int usage) {
		this.vboId = vboId;
		this.type = type;
		this.usage = usage;
		this.bind();
	}

	public static Vbo create(int type, int usage) {
		int id = GL15.glGenBuffers();
		return new Vbo(id, type, usage);
	}

	public static Vbo createAndAllocate(int type, int usage, long sizeInBytes) {
		Vbo vbo = create(type, usage);
		vbo.allocateData(sizeInBytes);
		return vbo;
	}

	public long getByteSize() {
		return sizeInBytes;
	}

	public void bind() {
		GL15.glBindBuffer(type, vboId);
	}

	public void unbind() {
		GL15.glBindBuffer(type, 0);
	}

	/**
	 * @param copyDataSize   - The amount of data from the original VBO to be copied
	 *                       across to the next VBO. This is not necessarily the
	 *                       same as the size of the original VBO, as it might not
	 *                       have been completely filled with data.
	 * @param newSizeInBytes The desired size of the new VBO in bytes.
	 */
	public void resize(long copyDataSize, long newSizeInBytes) {
		if(copyDataSize == 0) {
			bind();
			allocateData(newSizeInBytes);
			return;
		}
		Vbo temporaryVbo = createTempVbo(copyDataSize);
		this.copyContentsTo(temporaryVbo, 0, 0, copyDataSize);
		allocateData(newSizeInBytes, GL31.GL_COPY_READ_BUFFER);
		temporaryVbo.copyContentsTo(this, 0, 0, copyDataSize);
		temporaryVbo.delete();
	}

	private Vbo createTempVbo(long dataSize) {
		Vbo tempVbo = Vbo.create(GL31.GL_COPY_WRITE_BUFFER, GL21.GL_STATIC_COPY);// TODO use gl_stream_copy?
		tempVbo.allocateData(dataSize);
		return tempVbo;
	}

	public void copyContentsTo(Vbo destination, long readStart, long writeStart, long dataSize) {
		GL15.glBindBuffer(GL31.GL_COPY_READ_BUFFER, this.vboId);
		GL15.glBindBuffer(GL31.GL_COPY_WRITE_BUFFER, destination.vboId);
		GL31.glCopyBufferSubData(GL31.GL_COPY_READ_BUFFER, GL31.GL_COPY_WRITE_BUFFER, readStart, writeStart, dataSize);
	}

	public void allocateData(long sizeInBytes) {
		allocateData(sizeInBytes, type);
	}

	public void orphan() {
		allocateData(sizeInBytes, type);
	}

	public void allocateData(long sizeInBytes, int target) {
		GL15.glBufferData(target, sizeInBytes, usage);
		this.sizeInBytes = sizeInBytes;
	}

	public void storeData(long startInBytes, IntBuffer data) {
		GL15.glBufferSubData(type, startInBytes, data);
	}

	public void storeData(long startInBytes, FloatBuffer data) {
		GL15.glBufferSubData(type, startInBytes, data);
	}

	public void storeData(long startInBytes, ByteBuffer data) {
		GL15.glBufferSubData(type, startInBytes, data);
	}

	public void allocateAndStoreData(ByteBuffer data) {
		GL15.glBufferData(type, data, usage);
		this.sizeInBytes = data.limit();
	}

	public void delete() {
		GL15.glDeleteBuffers(vboId);
	}

}
