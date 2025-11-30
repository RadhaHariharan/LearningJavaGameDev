package thinmatrix.lowPolyEngine.openglWrapper.openglUtils;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.system.MemoryStack;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

public class VaoUtils {

	private static final float[] QUAD_POSITIONS = {0, 0, 0, 1, 1, 0, 1, 1};

	/**
	 * Creates a VAO containing the 4 vertex positions for a 2D quad. The points are (0,0), (0,1), (1,0), (1,1). These
	 * should be rendered using GL_TRIANGLE_STRIP.
	 *
	 * @return The VAO containing the quad.
	 */
	public static Vao create2dQuadVao() {
		return createVao(QUAD_POSITIONS, new Attribute(0, GL11.GL_FLOAT, 2));
	}

	public static Vao createVao(float[] interleavedData, Attribute... attributes) {
		Vao vao = Vao.create();
		try (MemoryStack stack = MemoryStack.stackPush()) {
			FloatBuffer buffer = stack.mallocFloat(interleavedData.length);
			buffer.put(interleavedData);
			buffer.flip();
			vao.initDataFeed(buffer, GL15.GL_STATIC_DRAW, attributes);
		}
		vao.unbind();
		return vao;
	}

	public static Vao createVao(byte[] data, Attribute... attributes) {
		Vao vao = Vao.create();
		ByteBuffer buffer = DataUtils.storeDataInDirectByteBuffer(data);
		vao.initDataFeed(buffer, GL15.GL_STATIC_DRAW, attributes);
		DataUtils.releaseBuffer(buffer);
		vao.unbind();
		return vao;
	}

}
