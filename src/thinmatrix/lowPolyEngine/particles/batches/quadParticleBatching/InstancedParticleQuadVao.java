package thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vbo;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.ColourAttribute;
import thinmatrix.lowPolyEngine.particles.QuadParticle;
import thinmatrix.lowPolyEngine.renderData.instancing.InstancedDataVao;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;

public class InstancedParticleQuadVao extends InstancedDataVao<QuadParticle> {

	private static final int MAX_INSTANCES = 5000;
	public static final int BYTES_PER_INSTANCE = 4 * DataUtils.BYTES_IN_FLOAT + 4
			+ 16 * DataUtils.BYTES_IN_FLOAT;
	public static final int MAX_BYTE_SIZE = BYTES_PER_INSTANCE * MAX_INSTANCES;

	private Matrix4f viewMatrix;

	protected InstancedParticleQuadVao(Vao vao, int vertexCount, Vbo instanceData, int maxByteSize) {
		super(vao, vertexCount, instanceData, maxByteSize);
	}

	public void setViewMatrix(Matrix4f viewMatrix) {
		this.viewMatrix = viewMatrix;
	}

	@Override
	protected void extractByteData(ByteArrayBuilder byteData, QuadParticle particle) {
		byteData.storeFloatVector(particle.texOffset1);
		byteData.storeFloatVector(particle.texOffset2);
		byteData.store0to1AsByte(particle.blendFactor);//TODO could use 2 shorts for blend and alpha
		byteData.storeByte((byte) 0);
		byteData.storeByte((byte) 0);
		byteData.store0to1AsByte(particle.getAlpha());
		byteData.storeMatrix(particle.calcModelViewMatrix(viewMatrix));
	}

	public static InstancedParticleQuadVao init() {
		Vao vao = QuadVaoCreator.createVao();
		vao.bind();
		Attribute[] matrix = Attribute.getMatrix4fAttributes(3);
		Vbo instanceVbo = vao.createInstanceDataFeed(MAX_INSTANCES, new Attribute(1, GL11.GL_FLOAT, 4),
				new ColourAttribute(2), matrix[0], matrix[1], matrix[2], matrix[3]);
		vao.unbind();
		return new InstancedParticleQuadVao(vao, QuadVaoCreator.VERTEX_COUNT, instanceVbo, MAX_BYTE_SIZE);

	}

}
