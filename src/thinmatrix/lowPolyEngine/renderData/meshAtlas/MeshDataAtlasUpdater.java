package thinmatrix.lowPolyEngine.renderData.meshAtlas;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.lowPolyEngine.renderData.byteExtracting.ByteFormat;
import thinmatrix.lowPolyEngine.renderData.byteExtracting.MultiModelByteExtractor;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a resizing VAO that contains the mesh data for multiple smooth-poly models. Models can be added to the
 * atlas at any time, by queuing the models using {@link #queue(SmoothPolyModel)} and then calling
 * {@link #updateAtlas()}. It's best to update the atlas as few times as possible as this actually stores the data in
 * the VAO, so try to queue as many models as possible first so that they can be bulk added. The atlas will
 * automatically resize its VBOs to accommodate the new data when necessary.
 */
public class MeshDataAtlasUpdater {//could definitely extend (or use) a more generic mesh atlas class, that handles VAO byte storage + resizing without knowing about SmoothPoly models

	private static final float RESIZE_FACTOR = 1f;//when resizing, the new size will be the required size times this factor

	private final Vbo vertexDataVbo;
	private final Vbo indexBuffer;
	private final ByteFormat byteFormat;
	private final int bytesPerVertex;

	private int currentVertexCount = 0;
	private int currentIndexCount = 0;

	private int queuedVertexCount = 0;
	private int queuedIndexCount = 0;
	private final List<SmoothPolyModel> queuedModels = new ArrayList<>();

	private String debugName = "mesh atlas";

	public MeshDataAtlasUpdater(Vbo vertexDataVbo, Vbo indexBuffer, ByteFormat byteFormat) {
		this.vertexDataVbo = vertexDataVbo;
		this.indexBuffer = indexBuffer;
		this.byteFormat = byteFormat;
		this.bytesPerVertex = byteFormat.getBytesPerVertex();
	}

	public void setDebugName(String debugName) {
		this.debugName = debugName;
	}

	/**
	 * Queues a model to be stores in the atlas the next time {@link #updateAtlas()} is called. The atlas MUST be
	 * updated before trying to render the model.
	 *
	 * @param model The model to store in the atlas.
	 * @return The data of the stored mesh, indicating the position of the mesh in the atlas. This will be required when
	 * rendering this model.
	 */
	public MeshData queue(SmoothPolyModel model) {
		queuedModels.add(model);
		int startIndex = currentIndexCount + queuedIndexCount;
		int indexCount = model.getIndicesCount();
		queuedVertexCount += model.getVertexCount();
		queuedIndexCount += indexCount;
		return new MeshData(startIndex, indexCount);
	}

	/**
	 * Adds all the queued models to the atlas, converting them all to a byte buffer and appending them into the VAO
	 * with an OpenGL call. This can be expensive, so try to call this as few times as possible by queueing as many
	 * models as possible first. The queue is empty after this method is called.
	 */
	public void updateAtlas() {
		if (queuedModels.isEmpty())
			return;
		fitVertexVboToDataSize();
		fitIndexBufferToDataSize();
		MultiModelByteExtractor extractedData = MultiModelByteExtractor.extract(queuedModels, queuedVertexCount, queuedIndexCount, currentVertexCount, byteFormat);
		updateVertexDataVbo(extractedData.vertexData);
		updateIndexBuffer(extractedData.indices);
		clearQueue();
		System.out.println("Updated "+debugName+" size to " + Maths.format(currentVertexCount) + " vertices and " + Maths.format(currentIndexCount) + " indices.");
	}

	protected int getVertexCount() {
		return currentVertexCount;
	}

	protected int getIndicesCount() {
		return currentIndexCount;
	}

	private void clearQueue() {
		this.currentVertexCount += queuedVertexCount;
		this.currentIndexCount += queuedIndexCount;
		this.queuedVertexCount = 0;
		this.queuedIndexCount = 0;
		queuedModels.clear();
	}

	private void updateVertexDataVbo(byte[] vertexData) {
		ByteBuffer buffer = DataUtils.storeDataInDirectByteBuffer(vertexData);
		vertexDataVbo.bind();
		vertexDataVbo.storeData((long) currentVertexCount * bytesPerVertex, buffer);
		vertexDataVbo.unbind();
		DataUtils.releaseBuffer(buffer);
	}

	private void updateIndexBuffer(int[] indices) {
		IntBuffer buffer = DataUtils.storeDataInDirectByteBuffer(indices);
		indexBuffer.bind();
		indexBuffer.storeData((long) currentIndexCount * DataUtils.BYTES_IN_INT, buffer);
		indexBuffer.unbind();
		DataUtils.releaseBuffer(buffer);
	}

	private void fitVertexVboToDataSize() {
		int totalVertexCount = currentVertexCount + queuedVertexCount;
		if ((long) totalVertexCount * bytesPerVertex > vertexDataVbo.getByteSize()) {
			vertexDataVbo.resize((long) currentVertexCount * bytesPerVertex, (int) (totalVertexCount * RESIZE_FACTOR) * bytesPerVertex);
		}
	}

	private void fitIndexBufferToDataSize() {
		int totalIndexCount = currentIndexCount + queuedIndexCount;
		if ((long) totalIndexCount * DataUtils.BYTES_IN_INT > indexBuffer.getByteSize()) {
			indexBuffer.resize((long) currentIndexCount * DataUtils.BYTES_IN_INT, (int) (totalIndexCount * RESIZE_FACTOR) * DataUtils.BYTES_IN_INT);
		}
	}
}
