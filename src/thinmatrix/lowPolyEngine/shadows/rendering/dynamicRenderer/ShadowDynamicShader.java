package thinmatrix.lowPolyEngine.shadows.rendering.dynamicRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.ShaderProgram;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformBoolean;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformFloat;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformMatrix;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class ShadowDynamicShader extends ShaderProgram{
	
	private static final MyFile FOLDER = FileUtils.getClassLocationFile(ShadowDynamicShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "shadowDynamicVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "shadowDynamicFragment.glsl");
	
	protected UniformMatrix projectionViewMatrix = new UniformMatrix("projectionViewMatrix");
	protected UniformMatrix modelMatrix = new UniformMatrix("modelMatrix");
	protected UniformFloat time = new UniformFloat("time");
	protected UniformFloat maxAnchorHeight = new UniformFloat("maxAnchorHeight");
	protected UniformBoolean useAlphaIndicator = new UniformBoolean("useAlphaIndicator");

	public ShadowDynamicShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "in_normal", "in_colour", "in_material");
		super.storeAllUniformLocations(projectionViewMatrix, modelMatrix, time, maxAnchorHeight, useAlphaIndicator);
	}
	
	public ShadowDynamicShader(MyFile vertexShader, MyFile fragmentShader) {
		super(vertexShader, fragmentShader, "in_position", "in_normal", "in_colour", "in_material");
		super.storeSomeUniformLocations(projectionViewMatrix, modelMatrix, time, maxAnchorHeight, useAlphaIndicator);
	}

}
