package thinmatrix.lowPolyEngine.rendering.simpleMeshRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.*;
import thinmatrix.toolbox.fileUtils.MyFile;

public class SimpleMeshShader extends ShaderProgram {

	private static final MyFile FOLDER = new MyFile("thinmatrix/lowPolyEngine/rendering/simpleMeshRenderer");
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "simpleVertexShader.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "simpleFragmentShader.glsl");

	protected UniformMatrix projectionViewMatrix = new UniformMatrix("projectionViewMatrix");
	protected UniformVec3 lightDirection = new UniformVec3("lightDirection");
	protected UniformVec3 lightColour = new UniformVec3("lightColour");
	protected UniformVec3 cameraPosition = new UniformVec3("cameraPosition");
	protected UniformSampler shadowMap = new UniformSampler("shadowMap");
	protected UniformMatrix shadowMapSpace = new UniformMatrix("shadowMapSpace");

	protected UniformFloat ambientStrength = new UniformFloat("ambientStrength");
	protected UniformFloat sunDiffuseStrength = new UniformFloat("sunDiffuseStrength");
	protected UniformFloat sunSpecularStrength = new UniformFloat("sunSpecularStrength");
	protected UniformFloat specularShinyness = new UniformFloat("specularShinyness");
	protected UniformFloat rimLightStrength = new UniformFloat("rimLightStrength");

	protected UniformFloat brightness = new UniformFloat("brightness");
	protected UniformFloat contrast = new UniformFloat("contrast");
	protected UniformFloat saturation = new UniformFloat("saturation");

	protected UniformFloat filmicValue = new UniformFloat("filmicValue");
	protected UniformFloat rrtValue = new UniformFloat("rrtValue");
	protected UniformFloat basicValue = new UniformFloat("basicValue");
	protected UniformFloat ambientDirectionalBias = new UniformFloat("ambientDirectionalBias");
	
	protected SimpleMeshShader(MyFile vertexShader, MyFile fragmentShader) {
		super(vertexShader, fragmentShader, "in_position", "in_normal", "in_colour");
		super.storeSomeUniformLocations(projectionViewMatrix, lightDirection, lightColour, shadowMapSpace, shadowMap, cameraPosition, ambientStrength, sunDiffuseStrength, sunSpecularStrength, specularShinyness, rimLightStrength, ambientDirectionalBias, brightness, contrast, saturation, filmicValue, rrtValue, basicValue);
	}

	public static SimpleMeshShader createDefault() {
		SimpleMeshShader shader = new SimpleMeshShader(VERTEX_SHADER, FRAGMENT_SHADER);
		shader.storeAllUniformLocations();
		return shader;
	}

}
