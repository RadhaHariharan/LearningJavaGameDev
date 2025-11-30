package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

import org.lwjgl.BufferUtils;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.nio.ByteBuffer;

/**
 * Backed by a VBO, allows the easy storage or removal of byte data to/from a specific index in the VBO memory, resizing the backing VBO if necessary.
 *
 */
public class ResizingArrayVbo {
	
	private static final int REUSABLE_BUFFER_SIZE = 40000;
	private static final ByteBuffer REUSABLE_BUFFER = BufferUtils.createByteBuffer(REUSABLE_BUFFER_SIZE);
	
	private final float resizeFactor;
	private final MeshData meshVbo;
	
	protected ResizingArrayVbo(MeshData meshVbo, float resizeFactor) {
		this.meshVbo = meshVbo;
		this.resizeFactor = resizeFactor;
	}
	
	protected void storeData(int startIndex, byte[] data) {
		ByteBuffer buffer = storeDataInBuffer(data);
		storeData(startIndex, buffer);
		if(buffer != REUSABLE_BUFFER) {
			DataUtils.releaseBuffer(buffer);
		}
	}
	
	/**
	 * @param startIndex - the index of the byte in the VBO memory to start storing the data.
	 * @param data - a direct buffer.
	 */
	protected void storeData(int startIndex, ByteBuffer data) {
		int requiredSize = startIndex + data.limit();
		if(meshVbo.getVboCapacity() < requiredSize) {
			resizeVbo(requiredSize);
		}
		storeToVbo(startIndex, data);
		checkEndPointer(startIndex + data.limit());
	}
	
	protected void removeData(int startIndex, int length) {
		if(startIndex + length == meshVbo.getActiveByteSize()) {
			meshVbo.setVertexCount(startIndex / meshVbo.getBytesPerVertex());
			//TODO could resize smaller when small enough
		}else {
			storeNullDataInVbo(startIndex, length);
		}
	}

	private void storeNullDataInVbo(int startIndex, int length) {
		ByteBuffer nullData = storeDataInBuffer(new byte[length]);
		storeData(startIndex, nullData);
	}

	private ByteBuffer storeDataInBuffer(byte[] data) {
		ByteBuffer buffer = getAppropriateBuffer(data.length);
		return storeDataInBuffer(buffer, data);
	}
	
	private ByteBuffer getAppropriateBuffer(int dataSizeBytes) {
		ByteBuffer bufferToUse = REUSABLE_BUFFER;
		if(dataSizeBytes > REUSABLE_BUFFER.capacity()) {
			bufferToUse = DataUtils.createDirectByteBuffer(dataSizeBytes);
		}
		return bufferToUse;
	}
	
	private ByteBuffer storeDataInBuffer(ByteBuffer buffer, byte[] data) {
		buffer.clear();
		buffer.put(data);
		buffer.flip();
		return buffer;
	}
	
	private void storeToVbo(int startIndex, ByteBuffer data) {
		Vbo vbo = meshVbo.getMeshDataVbo();
		vbo.bind();
		vbo.storeData(startIndex, data);
		vbo.unbind();
	}
	
	private void resizeVbo(int requiredSize) {
		long currentlyUsedData = meshVbo.getActiveByteSize();
		long newSize = (long) (requiredSize * resizeFactor);
		meshVbo.getMeshDataVbo().resize(currentlyUsedData, newSize);
	}
	
	private void checkEndPointer(int byteSize) {
		if(byteSize <= meshVbo.getActiveByteSize())
			return;
		meshVbo.setVertexCount(byteSize / meshVbo.getBytesPerVertex());
	}
	

}
