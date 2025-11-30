package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.memory.MemorySlot;

import java.nio.ByteBuffer;
import java.util.Map.Entry;

/**
 * Used to create batches of meshes in a single VBO. Manages the data of objects stored in an array VBO. Allows objects to add and
 * remove their data to and from a VBO. It does so in a way that tries to minimize gaps in the
 * VBO data, keeping the size of the VBO as small as possible.
 */
public class VboMemoryManager<T> {

	private static final float RESIZE_FACTOR = 1.25f;

	public final MeshData meshData;
	private final MemoryMapper<T> memoryMapper;
	
	private final ResizingArrayVbo vboStorage;

	public VboMemoryManager(MeshData meshData, MemoryMapper<T> memoryMapper) {
		this.meshData = meshData;
		this.memoryMapper = memoryMapper;
		this.vboStorage = new ResizingArrayVbo(meshData, RESIZE_FACTOR);//TODO take into constructor?
	}

	/**
	 * Initializes the memory manager and stores the initial data in the VBO.
	 * 
	 * @param meshData
	 * @param memoryMapper
	 * @param initialData
	 */
	public VboMemoryManager(MeshData meshData, MemoryMapper<T> memoryMapper, DataBundle<T> initialData) {
		this(meshData, memoryMapper);
		appendAll(initialData);
	}

	/**
	 * Appends all the data to the end of the VBO.
	 * 
	 * @param data
	 */
	public void appendAll(DataBundle<T> data) {
		if (data.getByteCount() == 0)
			return;
		int startIndex = memoryMapper.getCurrentByteSize();
		ByteBuffer buffer = DataUtils.createDirectByteBuffer(data.getByteCount());
		mapAll(data, buffer);
		vboStorage.storeData(startIndex, buffer);
		DataUtils.releaseBuffer(buffer);
	}

	public void store(T objectKey, byte[] vertexData) {
		remove(objectKey);
		if (vertexData.length == 0)
			return;
		MemorySlot slot = memoryMapper.store(objectKey, vertexData);
		vboStorage.storeData(slot.getStartIndex(), vertexData);
	}

	public void remove(T objectKey) {
		MemorySlot slot = memoryMapper.remove(objectKey);
		if (slot == null)
			return;
		vboStorage.removeData(slot.getStartIndex(), slot.getLength());
	}

	private void mapAll(DataBundle<T> data, ByteBuffer buffer) {
		for (Entry<T, byte[]> entry : data.getData().entrySet()) {
			memoryMapper.append(entry.getKey(), entry.getValue());
			buffer.put(entry.getValue());
		}
		buffer.flip();

	}

}
