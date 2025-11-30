package thinmatrix.lowPolyEngine.rendering.smoothPolyUvRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformBoolean;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformSampler;
import thinmatrix.lowPolyEngine.rendering.smoothPolyRenderer.SmoothPolyDynamicShader;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class SmoothPolyUvShader extends SmoothPolyDynamicShader {

	public static final int TEXTURE_MAP_BANK = 1;

	private static final MyFile FOLDER = FileUtils.getClassLocationFile(SmoothPolyUvShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "smoothPolyUvVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "smoothPolyUvFragment.glsl");

	protected UniformSampler textureMap = uniforms.add(new UniformSampler("textureMap"));
	protected UniformBoolean useTexture = uniforms.add(new UniformBoolean("useTexture"));

	protected SmoothPolyUvShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "in_normal", "in_colour", "in_material", "in_texCoords");
		super.indicateVariablesInitNeeded();
		super.completeSetup();
	}

	@Override
	protected void initVariables() {
		super.initVariables();
		textureMap.loadTexUnit(TEXTURE_MAP_BANK);
	}
}
