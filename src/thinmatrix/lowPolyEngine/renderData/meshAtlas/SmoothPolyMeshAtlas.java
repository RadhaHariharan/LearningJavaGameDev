package thinmatrix.lowPolyEngine.renderData.meshAtlas;

import org.lwjgl.opengl.GL15;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.lowPolyEngine.renderData.byteExtracting.ByteFormat;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

public class SmoothPolyMeshAtlas {

	private static final int INITIAL_SIZE = 1000;//TODO pretty pointless and arbitrary.

	private final Vao vao;
	private final MeshDataAtlasUpdater atlasUpdater;

	private SmoothPolyMeshAtlas(Vao vao, MeshDataAtlasUpdater atlasUpdater) {
		this.vao = vao;
		this.atlasUpdater = atlasUpdater;
	}

	public Vao getVao() {
		return vao;
	}

	public void cleanUp() {
		vao.delete(true);
	}

	/**
	 * Queues a model to be stores in the atlas the next time {@link #updateAtlas()} is called. The atlas MUST be
	 * updated before trying to render the model.
	 *
	 * @param model The model to store in the atlas.
	 * @return The data of the stored mesh, indicating the position of the mesh in the atlas. This will be required when
	 * rendering this model.
	 */
	public MeshData queueModel(SmoothPolyModel model) {
		return atlasUpdater.queue(model);
	}

	/**
	 * Adds all the queued models to the atlas, converting them all to a byte buffer and appending them into the VAO
	 * with an OpenGL call. This can be expensive, so try to call this as few times as possible by queueing as many
	 * models as possible first. The queue is empty after this method is called.
	 */
	public void updateAtlas() {
		atlasUpdater.updateAtlas();
	}

	/**
	 * Initializes the mesh atlas, creating the relevant VAOs and VBOs.
	 *
	 * @param debugName          The name of the atlas for use in debugging.
	 * @param byteFormat         The byte format to use for storing the smooth poly models in the VBO.
	 * @return The initialized mesh atlas.
	 */
	public static SmoothPolyMeshAtlas init(String debugName, ByteFormat byteFormat) {
		Vao vao = Vao.create();
		Vbo vertexDataVbo = vao.createDataFeed(INITIAL_SIZE, GL15.GL_STATIC_DRAW, byteFormat.getVboAttributes());
		Vbo indexBuffer = vao.createIndexBufferFeed(INITIAL_SIZE);
		vao.unbind();
		MeshDataAtlasUpdater atlasUpdater = new MeshDataAtlasUpdater(vertexDataVbo, indexBuffer, byteFormat);
		atlasUpdater.setDebugName(debugName);
		return new SmoothPolyMeshAtlas(vao, atlasUpdater);
	}

}
