package thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching;

import org.lwjgl.opengl.GL20;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.ColourAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.NormalAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec3Attribute;
import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.renderData.instancing.InstancedDataVao;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;

/**
 * Represents the VAO and it's attached VBOs used for storing 3d mesh particle data.
 * There are two vbos, one for vertex data of all the possible particle meshes,
 * and one instance Vbo that can be filled with particle instance data.
 * 
 * Handles the storing of particle instance data in the Vbo.
 */
public class InstancedParticleMeshVao extends InstancedDataVao<MeshParticle> {

	private static final int INITIAL_VERTEX_COUNT = 1000;
	private static final int INITIAL_INDEX_COUNT = 1000;
	private static final int MAX_INSTANCES = 5000;// TODO resizing;
	public static final int BYTES_PER_INSTANCE = DataUtils.BYTES_IN_FLOAT * 16 + 4;// mat4 + rgba
	public static final int MAX_BYTE_SIZE = BYTES_PER_INSTANCE * MAX_INSTANCES;

	public final Vbo vertexDataVbo;
	public final Vbo indexBuffer;

	protected InstancedParticleMeshVao(Vao vao, int vertexCount, Vbo vertexData, Vbo indexBuffer, Vbo instanceData) {
		super(vao, vertexCount, instanceData, MAX_BYTE_SIZE);
		this.vertexDataVbo = vertexData;
		this.indexBuffer = indexBuffer;
	}

	@Override
	protected void extractByteData(ByteArrayBuilder byteData, MeshParticle particle) {
		byteData.storeColour(particle.colour, particle.getAlpha());
		byteData.storeMatrix(particle.calcModelMatrix());
	}

	public static InstancedParticleMeshVao initEmpty() {
		Vao vao = Vao.create();
		Vbo vertexData = vao.createDataFeed(INITIAL_VERTEX_COUNT, GL20.GL_STATIC_DRAW, new Vec3Attribute(0), new NormalAttribute(1));
		Attribute[] matrix = Attribute.getMatrix4fAttributes(3);
		Vbo instanceVbo = vao.createInstanceDataFeed(MAX_INSTANCES, new ColourAttribute(2), matrix[0], matrix[1],
				matrix[2], matrix[3]);
		Vbo indexBuffer = vao.createIndexBufferFeed(INITIAL_INDEX_COUNT);
		vao.unbind();
		return new InstancedParticleMeshVao(vao, INITIAL_VERTEX_COUNT, vertexData, indexBuffer, instanceVbo);
	}

}
