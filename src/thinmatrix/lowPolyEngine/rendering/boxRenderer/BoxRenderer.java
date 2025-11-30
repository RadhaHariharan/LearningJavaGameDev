package thinmatrix.lowPolyEngine.rendering.boxRenderer;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec3Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.VaoUtils;
import thinmatrix.toolbox.math3d.BoundingBox;

public class BoxRenderer {

	private static final int VERTEX_COUNT = 36;

	private final Vao boxVao;
	private final BoxShader shader;

	private final GlRenderConfigs glConfigs = new GlRenderConfigs();

	public BoxRenderer(BoxShader shader, Vao boxVao) {
		this.shader = shader;
		this.boxVao = boxVao;
		glConfigs.depthTesting = true;
		glConfigs.backfaceCulling = true;
	}

	public void render(Iterable<BoundingBox> boxes, Camera camera){
		glConfigs.apply();
		shader.start();
		boxVao.bind();
		shader.projectionViewMatrix.loadMatrix(camera.getProjectionViewMatrix());
		OpenglUtils.goWireframe(true);
		for(BoundingBox box : boxes){
			renderBox(box);
		}
		OpenglUtils.goWireframe(false);
		shader.stop();
	}

	private void renderBox(BoundingBox box){
		shader.modelMatrix.loadMatrix(box.transformBox.getTransformMatrix());
		GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, VERTEX_COUNT);
	}

	public void cleanUp() {
		shader.cleanUp();
		boxVao.delete(true);
	}

	public static BoxRenderer init() {
		BoxShader shader = new BoxShader();
		Vao vao =  VaoUtils.createVao(CUBE_VERTS, new Vec3Attribute(0));
		return new BoxRenderer(shader, vao);
	}

	private static final float[] CUBE_VERTS = {
			// Front face
			-0.5f, -0.5f,  0.5f,  // Bottom-left
			0.5f, -0.5f,  0.5f,  // Bottom-right
			0.5f,  0.5f,  0.5f,  // Top-right
			0.5f,  0.5f,  0.5f,  // Top-right
			-0.5f,  0.5f,  0.5f,  // Top-left
			-0.5f, -0.5f,  0.5f,  // Bottom-left
			// Right face
			0.5f, -0.5f,  0.5f,  // Bottom-left
			0.5f, -0.5f, -0.5f,  // Bottom-right
			0.5f,  0.5f, -0.5f,  // Top-right
			0.5f,  0.5f, -0.5f,  // Top-right
			0.5f,  0.5f,  0.5f,  // Top-left
			0.5f, -0.5f,  0.5f,  // Bottom-left
			// Back face
			0.5f, -0.5f, -0.5f,  // Bottom-left
			-0.5f, -0.5f, -0.5f,  // Bottom-right
			-0.5f,  0.5f, -0.5f,  // Top-right
			-0.5f,  0.5f, -0.5f,  // Top-right
			0.5f,  0.5f, -0.5f,  // Top-left
			0.5f, -0.5f, -0.5f,  // Bottom-left
			// Left face
			-0.5f, -0.5f, -0.5f,  // Bottom-left
			-0.5f, -0.5f,  0.5f,  // Bottom-right
			-0.5f,  0.5f,  0.5f,  // Top-right
			-0.5f,  0.5f,  0.5f,  // Top-right
			-0.5f,  0.5f, -0.5f,  // Top-left
			-0.5f, -0.5f, -0.5f,  // Bottom-left
			// Bottom face
			-0.5f, -0.5f,  0.5f,  // Bottom-left
			0.5f, -0.5f, -0.5f,  // Top-right
			0.5f, -0.5f,  0.5f,  // Bottom-right

			0.5f, -0.5f, -0.5f,  // Top-right
			-0.5f, -0.5f,  0.5f,  // Bottom-left
			-0.5f, -0.5f, -0.5f,  // Top-left

			// Top face
			-0.5f,  0.5f,  0.5f,  // Bottom-left
			0.5f,  0.5f,  0.5f,  // Bottom-right
			0.5f,  0.5f, -0.5f,  // Top-right
			0.5f,  0.5f, -0.5f,  // Top-right
			-0.5f,  0.5f, -0.5f,  // Top-left
			-0.5f,  0.5f,  0.5f   // Bottom-left
	};

}
