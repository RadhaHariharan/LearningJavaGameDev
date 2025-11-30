package thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.nio.ByteBuffer;

public class QuadVaoCreator {
	
	public static final int VERTEX_COUNT = 6;
	
	public static Vao createVao() {
		Vao vao = Vao.create();
		byte[] meshData = genMeshData();
		ByteBuffer buffer = DataUtils.createDirectByteBuffer(meshData.length);
		buffer.put(meshData);
		buffer.flip();
		vao.initDataFeed(buffer, GL20.GL_STATIC_DRAW, new Attribute(0, GL11.GL_FLOAT, 2));
		DataUtils.releaseBuffer(buffer);
		vao.unbind();
		return vao;
	}


	private static final int BYTES_PER_VERTEX = 2 * DataUtils.BYTES_IN_FLOAT;

	private static byte[] genMeshData() {
		ByteArrayBuilder builder = ByteArrayBuilder.createEmpty(6 * BYTES_PER_VERTEX);
		storeVertex(-0.5f, 0.5f, builder);
		storeVertex(-0.5f, -0.5f, builder);
		storeVertex(0.5f, -0.5f, builder);
		storeVertex(0.5f, -0.5f, builder);
		storeVertex(0.5f, 0.5f, builder);
		storeVertex(-0.5f, 0.5f, builder);
		return builder.getByteArray();
	}

	private static void storeVertex(float x, float y, ByteArrayBuilder builder) {
		builder.storeFloatVector(new Vector2f(x, y));
	}

}
