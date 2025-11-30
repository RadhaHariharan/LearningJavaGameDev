package thinmatrix.lowPolyEngine.postProcessing;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.lowPolyEngine.openglWrapper.fbos.Fbo;
import thinmatrix.lowPolyEngine.openglWrapper.fbos.TextureAttachment;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.VaoUtils;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.ShaderProgram;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;

public class PostProcessingFilter {

	private static final float[] POSITIONS = { -1, 1, -1, -1, 1, 1, 1, -1 };

	private static final GlRenderConfigs glConfigs = new GlRenderConfigs();

	private final Fbo targetFbo;
	private final Vao quadVao;
	private final ShaderProgram shader;

	public static PostProcessingFilter create(Window window, int width, int height, ShaderProgram shader){
		Vao quadVao = VaoUtils.createVao(POSITIONS, new Attribute(0, GL11.GL_FLOAT, 2));//TODO somewhere higher
		Fbo fbo = Fbo.newFbo(window, width, height).addColourAttachment(0, new TextureAttachment(GL11.GL_RGBA8, true, true)).init();
		return new PostProcessingFilter(fbo, quadVao, shader);
	}

	public PostProcessingFilter(Fbo targetFbo, Vao quadVao, ShaderProgram shader) {
		this.targetFbo = targetFbo;
		this.quadVao = quadVao;
		this.shader = shader;
	}

	public Texture applyFilter(Texture... inputTextures){
		prepareForRender(inputTextures);
		GL11.glDrawArrays(GL11.GL_TRIANGLE_STRIP, 0, 4);
		finishRendering();
		return targetFbo.getFboTexture(0);
	}

	public void cleanUp(){
		targetFbo.delete();
		shader.cleanUp();
		quadVao.delete(true);//TODO who owns quad vao?
	}

	protected void loadShaderVariables(){
		//can override
	}

	private void finishRendering(){
		quadVao.unbind();
		shader.stop();
		targetFbo.unbindAfterRender();
	}

	public void replaceOutputTexture(){
		targetFbo.reInitColourAttachment(0);
	}

	private void prepareForRender(Texture... inputTextures){
		targetFbo.bindForRender();
		OpenglUtils.clearColourBuffer();
		glConfigs.apply();
		quadVao.bind();
		shader.start();
		for(int i=0;i<inputTextures.length;i++){
			inputTextures[i].bindToBank(i);
		}
		loadShaderVariables();
	}


}
