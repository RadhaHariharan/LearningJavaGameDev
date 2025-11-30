package thinmatrix.lowPolyEngine.rendering.smoothPolyRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.*;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class SmoothPolyDynamicShader extends ShaderProgram {

	public static final int SHADOW_MAP_BANK = 0;

	private static final MyFile FOLDER = FileUtils.getClassLocationFile(SmoothPolyDynamicShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "smoothPolyVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "smoothPolyFragment.glsl");

	protected UniformMatrix projectionViewMatrix = uniforms.newMatrix("projectionViewMatrix");
	protected UniformVec3 lightDirection = uniforms.newVec3("lightDirection");
	protected UniformVec3 lightColour = uniforms.newVec3("lightColour");
	protected UniformVec3 cameraPosition = uniforms.newVec3("cameraPosition");
	protected UniformMatrix modelMatrix = uniforms.newMatrix("modelMatrix");
	protected UniformVec4 tintColour = uniforms.newVec4("tintColour");
	protected UniformFloat time = uniforms.newFloat("time");
	protected UniformFloat fogDensity = uniforms.newFloat("fogDensity");
	protected UniformVec3[] materialColours = UniformVec3.createArray(4, "materialColours");
	protected UniformFloat maxAnchorHeight = uniforms.newFloat("maxAnchorHeight");
	protected UniformSampler shadowMap = uniforms.newSampler("shadowMap");
	protected UniformMatrix shadowMapSpace = uniforms.add(new UniformMatrix("shadowMapSpace"));
	protected UniformFloat alpha = uniforms.add(new UniformFloat("alpha"));
	protected UniformBoolean useAlphaIndicator = uniforms.add(new UniformBoolean("useAlphaIndicator"));
	protected UniformFloat materialFactor = uniforms.add(new UniformFloat("materialFactor"));

	protected UniformFloat sunDiffuseStrength = uniforms.add(new UniformFloat("sunDiffuseStrength"));
	protected UniformFloat ambientStrength = uniforms.add(new UniformFloat("ambientStrength"));
	protected UniformFloat ambientDirectionalBias = uniforms.add(new UniformFloat("ambientDirectionalBias"));
	protected UniformFloat skyReflectionStrength = uniforms.add(new UniformFloat("skyReflectionStrength"));
	protected UniformFloat rimLightStrength = uniforms.add(new UniformFloat("rimLightStrength"));
	protected UniformFloat sunSpecularStrength = uniforms.add(new UniformFloat("sunSpecularStrength"));
	protected UniformFloat specularShinyness = uniforms.newFloat("specularShinyness");

	protected UniformFloat brightness = uniforms.add(new UniformFloat("brightness"));
	protected UniformFloat contrast = uniforms.add(new UniformFloat("contrast"));
	protected UniformFloat saturation = uniforms.add(new UniformFloat("saturation"));

	protected UniformFloat filmicValue = uniforms.add(new UniformFloat("filmicValue"));
	protected UniformFloat rrtValue = uniforms.add(new UniformFloat("rrtValue"));
	protected UniformFloat basicValue = uniforms.add(new UniformFloat("basicValue"));

	public SmoothPolyDynamicShader() {
		this(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "in_normal", "in_colour", "in_material");
		super.indicateVariablesInitNeeded();
		super.completeSetup();
	}

	protected SmoothPolyDynamicShader(MyFile vertexFile, MyFile fragmentFile, String... attributes) {
		super(vertexFile, fragmentFile, attributes);
		super.storeUniformArrayLocation(materialColours);
		super.indicateVariablesInitNeeded();
	}

	@Override
	protected void initVariables() {
		shadowMap.loadTexUnit(SHADOW_MAP_BANK);
		for(UniformVec3 materialColour : materialColours){
			materialColour.loadVec3(0, 0, 0);
		}
	}

}
