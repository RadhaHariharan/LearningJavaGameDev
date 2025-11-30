package thinmatrix.lowPolyEngine.guis.uiRendering;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.*;
import thinmatrix.toolbox.fileUtils.MyFile;

public class UiShader extends ShaderProgram {

	private static final MyFile VERTEX_SHADER = new MyFile("thinmatrix","lowPolyEngine", "guis", "uiRendering", "uiVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile("thinmatrix","lowPolyEngine", "guis", "uiRendering", "uiFragment.glsl");

	public UniformVec4 transform = new UniformVec4("transform");
	public UniformVec3 overrideColour = new UniformVec3("overrideColour");
	public UniformFloat alpha = new UniformFloat("alpha");
	public UniformSampler blurTexture = new UniformSampler("blurTexture");
	public UniformSampler guiTexture = new UniformSampler("guiTexture");
	public UniformBoolean flipTexture = new UniformBoolean("flipTexture");
	public UniformBoolean useBlur = new UniformBoolean("useBlur");
	public UniformBoolean useOverrideColour = new UniformBoolean("useOverrideColour");
	public UniformBoolean useTexture = new UniformBoolean("useTexture");
	public UniformFloat uiWidth = new UniformFloat("uiWidth");
	public UniformFloat uiHeight = new UniformFloat("uiHeight");
	public UniformFloat radius = new UniformFloat("radius");
	public UniformMatrix2 rotation = new UniformMatrix2("rotation");

	public UiShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position");
		super.storeAllUniformLocations(transform, alpha, flipTexture, overrideColour, useOverrideColour, blurTexture,
				guiTexture, useBlur, useTexture, uiWidth, uiHeight, radius, rotation);
		super.start();
		guiTexture.loadTexUnit(0);
		blurTexture.loadTexUnit(1);
		super.stop();
	}

}
