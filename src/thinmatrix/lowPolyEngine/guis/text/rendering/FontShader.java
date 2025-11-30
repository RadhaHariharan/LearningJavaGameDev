package thinmatrix.lowPolyEngine.guis.text.rendering;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.ShaderProgram;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformSampler;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformVec2;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformVec4;
import thinmatrix.toolbox.fileUtils.MyFile;

public class FontShader extends ShaderProgram{
	
	private static final MyFile VERTEX_SHADER = new MyFile("thinmatrix/lowPolyEngine/guis/text/rendering", "fontVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile("thinmatrix/lowPolyEngine/guis/text/rendering", "fontFragment.glsl");
	
	protected UniformVec4 colour = new UniformVec4("colour");
	protected UniformSampler fontTexture = new UniformSampler("fontTexture");
	protected UniformVec4 transform = new UniformVec4("transform");
	protected UniformVec2 displaySize = new UniformVec2("displaySize");

	public FontShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "in_textureCoords");
		super.storeAllUniformLocations(colour, fontTexture, transform, displaySize);
	}

}
