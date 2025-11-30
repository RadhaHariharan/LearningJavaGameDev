package thinmatrix.lowPolyEngine.openglWrapper.openglObjects;

import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryUtil;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

public class Vao {

	private final List<Vbo> relatedVbos = new ArrayList<>();
	private Vbo indexBuffer;
	private final List<Attribute> attributes = new ArrayList<>();

	public final int id;

	/**
	 * Creates a new VAO and binds it, ready for use.
	 * 
	 * @return The new VAO.
	 */
	public static Vao create() {
		int id = GL30.glGenVertexArrays();
		return new Vao(id);
	}

	private Vao(int id) {
		this.id = id;
		bind();
	}
	
	public Vbo getVbo(int num) {
		return relatedVbos.get(num);
	}

	public void bind() {
		GL30.glBindVertexArray(id);
	}

	public void unbind() {
		GL30.glBindVertexArray(0);
	}

	public void enableAttributes() {
		for (Attribute attribute : attributes) {
			attribute.enable(true);
		}
	}

	public void disableAttribs(int... attribs) {
		for (int i : attribs) {
			GL20.glDisableVertexAttribArray(i);
		}
	}

	public Vbo createDataFeed(int maxVertexCount, int usage, Attribute... newAttributes) {
		int bytesPerVertex = getVertexDataTotalBytes(newAttributes);
		Vbo vbo = Vbo.create(GL15.GL_ARRAY_BUFFER, usage);
		relatedVbos.add(vbo);
		vbo.allocateData(bytesPerVertex * maxVertexCount);
		linkAttributes(bytesPerVertex, newAttributes);
		vbo.unbind();
		return vbo;
	}

	public Vbo createInstanceDataFeed(int maxInstances, Attribute... newAttributes) {
		int bytesPerInstance = getVertexDataTotalBytes(newAttributes);
		Vbo vbo = Vbo.create(GL15.GL_ARRAY_BUFFER, GL20.GL_DYNAMIC_DRAW);// assumes usage here
		relatedVbos.add(vbo);
		vbo.allocateData(bytesPerInstance * maxInstances);
		linkAttributes(bytesPerInstance, newAttributes);
		indicateInstancedAttributes(newAttributes);
		vbo.unbind();
		return vbo;
	}

	public Vbo initDataFeed(FloatBuffer data, int usage, Attribute... newAttributes) {
		int bytesPerVertex = getVertexDataTotalBytes(newAttributes);
		Vbo vbo = Vbo.create(GL15.GL_ARRAY_BUFFER, usage);
		relatedVbos.add(vbo);
		vbo.allocateData(data.limit() * DataUtils.BYTES_IN_FLOAT);
		vbo.storeData(0, data);
		linkAttributes(bytesPerVertex, newAttributes);
		vbo.unbind();
		return vbo;
	}

	public Vbo initDataFeed(ByteBuffer data, int usage, Attribute... newAttributes) {
		int bytesPerVertex = getVertexDataTotalBytes(newAttributes);
		Vbo vbo = Vbo.create(GL15.GL_ARRAY_BUFFER, usage);
		relatedVbos.add(vbo);
		vbo.allocateData(data.limit());
		vbo.storeData(0, data);
		linkAttributes(bytesPerVertex, newAttributes);
		vbo.unbind();
		return vbo;
	}

	public void linkBoundVbo(Vbo vbo, Attribute... newAttributes) {
		int bytesPerVertex = getVertexDataTotalBytes(newAttributes);
		linkAttributes(bytesPerVertex, newAttributes);
		relatedVbos.add(vbo);
	}
	
	/**Binds and unbinds the VBO before and after linking.
	 * @param vbo
	 * @param newAttributes
	 */
	public void linkInstancingVbo(Vbo vbo, Attribute... newAttributes) {
		vbo.bind();
		int bytesPerVertex = getVertexDataTotalBytes(newAttributes);
		linkAttributes(bytesPerVertex, newAttributes);
		indicateInstancedAttributes(newAttributes);
		relatedVbos.add(vbo);
		vbo.unbind();
	}

	public Vbo createIndexBuffer(IntBuffer indices) {
		this.indexBuffer = Vbo.create(GL15.GL_ELEMENT_ARRAY_BUFFER, GL15.GL_STATIC_DRAW);
		indexBuffer.allocateData(indices.limit() * DataUtils.BYTES_IN_INT);
		indexBuffer.storeData(0, indices);
		return indexBuffer;
	}
	
	public Vbo createIndexBufferFeed(int maxIndexCount) {
		this.indexBuffer = Vbo.create(GL15.GL_ELEMENT_ARRAY_BUFFER, GL15.GL_STATIC_DRAW);
		indexBuffer.allocateData(maxIndexCount * DataUtils.BYTES_IN_INT);
		return indexBuffer;
	}
	
	public void createIndexBuffer(int[] indices) {
		//TODO check buffer creation is okay if done many times
		System.out.println(indices.length);
		IntBuffer buffer = MemoryUtil.memAllocInt(indices.length);
		buffer.put(indices);
		buffer.flip();
		createIndexBuffer(buffer);
		MemoryUtil.memFree(buffer);
	}

	public void delete(boolean deleteVbos) {
		GL30.glDeleteVertexArrays(id);
		if (deleteVbos) {
			for (Vbo vbo : relatedVbos) {
				vbo.delete();
			}
		}
	}

	private void indicateInstancedAttributes(Attribute... attributes) {
		for (Attribute attribute : attributes) {
			GL33.glVertexAttribDivisor(attribute.attributeNumber, 1);
		}
	}

	private void linkAttributes(int bytesPerVertex, Attribute... newAttributes) {
		int offset = 0;
		for (Attribute attribute : newAttributes) {
			attribute.link(offset, bytesPerVertex);
			offset += attribute.bytesPerVertex;
			attribute.enable(true);
			attributes.add(attribute);
		}
	}

	private int getVertexDataTotalBytes(Attribute... newAttributes) {
		int total = 0;
		for (Attribute attribute : newAttributes) {
			total += attribute.bytesPerVertex;
		}
		return total;
	}

}
