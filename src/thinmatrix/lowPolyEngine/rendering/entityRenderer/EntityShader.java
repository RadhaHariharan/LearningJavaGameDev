package thinmatrix.lowPolyEngine.rendering.entityRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.*;
import thinmatrix.toolbox.fileUtils.MyFile;

public class EntityShader extends ShaderProgram{
	
	private static final MyFile FOLDER = new MyFile("thinmatrix/lowPolyEngine/rendering/entityRenderer");
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "entityVertexShader.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "entityFragmentShader.glsl");

	protected UniformMatrix projectionViewMatrix = new UniformMatrix("projectionViewMatrix");
	protected UniformVec3 lightDirection = new UniformVec3("lightDirection");
	protected UniformVec3 lightColour = new UniformVec3("lightColour");
	protected UniformVec3 lightSettings = new UniformVec3("lightSettings");
	protected UniformMatrix modelMatrix = new UniformMatrix("modelMatrix");
	protected UniformVec4 tintColour = new UniformVec4("tintColour");
	protected UniformFloat time = new UniformFloat("time");

	protected EntityShader(MyFile vertexShader, MyFile fragmentShader) {
		super(vertexShader, fragmentShader, "in_position", "in_normal", "in_colour");
		super.storeSomeUniformLocations(projectionViewMatrix, lightDirection, lightColour, lightSettings, modelMatrix, tintColour, time);
	}

	public static EntityShader createDefault() {
		EntityShader shader = new EntityShader(VERTEX_SHADER, FRAGMENT_SHADER);
		shader.storeAllUniformLocations();
		return shader;
	}

}
