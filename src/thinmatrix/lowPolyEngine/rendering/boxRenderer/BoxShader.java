package thinmatrix.lowPolyEngine.rendering.boxRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.ShaderProgram;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformMatrix;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class BoxShader extends ShaderProgram {

	private static final MyFile FOLDER = FileUtils.getClassLocationFile(BoxShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "boxVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "boxFragment.glsl");

	protected UniformMatrix projectionViewMatrix = new UniformMatrix("projectionViewMatrix");
	protected UniformMatrix modelMatrix = new UniformMatrix("modelMatrix");

	protected BoxShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position");
		super.storeAllUniformLocations(projectionViewMatrix, modelMatrix);
	}


}
