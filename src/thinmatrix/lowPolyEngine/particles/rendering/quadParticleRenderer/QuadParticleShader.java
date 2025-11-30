package thinmatrix.lowPolyEngine.particles.rendering.quadParticleRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.*;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class QuadParticleShader extends ShaderProgram{
	
	private static final MyFile FOLDER = FileUtils.getClassLocationFile(QuadParticleShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "quadParticleVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "quadParticleFragment.glsl");
	
	protected UniformFloat numberOfRows = new UniformFloat("numberOfRows");
	protected UniformVec3 lighting = new UniformVec3("lighting");
	protected UniformMatrix projectionMatrix = new UniformMatrix("projectionMatrix");
	protected UniformSampler particleTexture = new UniformSampler("particleTexture");

	public QuadParticleShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "instance_texOffsets", "instance_otherInfo", "instance_modelViewMatrix");
		super.storeAllUniformLocations(numberOfRows, lighting, projectionMatrix, particleTexture);                               
	}

}
