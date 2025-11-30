package thinmatrix.lowPolyEngine.openglWrapper.openglUtils;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec2Attribute;

/**
 * A full screen quad. Simply a VAO with four 2D vertices that cover the entire screen.
 */
public class FullScreenQuad {

	private final Vao quadVao;

	private FullScreenQuad(Vao quadVao){
		this.quadVao = quadVao;
	}

	public void render(){
		quadVao.bind();
		GL11.glDrawArrays(GL11.GL_TRIANGLE_STRIP, 0, 4);
		quadVao.unbind();
	}

	public void delete(){
		quadVao.delete(true);
	}


	private static final float[] POSITIONS = { -1, 1, -1, -1, 1, 1, 1, -1 };

	public static FullScreenQuad init(){
		Vao quadVao = VaoUtils.createVao(POSITIONS, new Vec2Attribute(0));
		return new FullScreenQuad(quadVao);
	}
}
