package thinmatrix.lowPolyEngine.renderData.instancing;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.nio.ByteBuffer;
import java.util.Collection;

/**The VAO data for a batch of instances that will be instance rendered.
 * @param <T> The type of entity that will be rendered.
 */
public abstract class InstancedDataVao<T extends RenderInstance> {
	//TODO This class should be InstanceDataUpdater. Have an InstancingVao class that has an InstanceDataUpdater and a MeshAtlasUpdater.
	//this class would handle updating of instance vbo, including resizing.

	// TODO resizing

	public final Vao vao;
	public final int vertexCount;

	private final Vbo instanceDataVbo;
	private final ByteBuffer buffer;
	private final ByteArrayBuilder byteData;
	private int instanceCount;

	protected InstancedDataVao(Vao vao, int vertexCount, Vbo instanceData, int maxByteSize) {
		this.vao = vao;
		this.vertexCount = vertexCount;
		this.instanceDataVbo = instanceData;
		this.buffer = DataUtils.createDirectByteBuffer(maxByteSize);
		this.byteData = ByteArrayBuilder.createEmpty(maxByteSize);// TODO necessary to have 2 buffer types?
	}

	public void updateInstanceData(Collection<T> entities) {
		byteData.clear();
		this.instanceCount = 0;
		for (T entity : entities) {
			if (entity.isVisible()) {
				extractByteData(byteData, entity);
				instanceCount ++;
			}
		}
		fillInstanceVboWithData(byteData);
	}

	public int getInstanceCount() {
		return instanceCount;
	}

	public void cleanUp() {
		vao.delete(true);
	}

	protected abstract void extractByteData(ByteArrayBuilder byteData, T entity);

	private void fillInstanceVboWithData(ByteArrayBuilder data) {
		buffer.clear();
		buffer.put(data.getByteArray(), 0, data.getCurrentSize());
		buffer.flip();
		instanceDataVbo.bind();
		//if data larger than vbo size, the just allocate more space to vbo
		instanceDataVbo.orphan();
		instanceDataVbo.storeData(0, buffer);
		instanceDataVbo.unbind();
	}

}
