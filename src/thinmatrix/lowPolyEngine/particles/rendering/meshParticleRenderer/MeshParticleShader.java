package thinmatrix.lowPolyEngine.particles.rendering.meshParticleRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.shaders.ShaderProgram;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformMatrix;
import thinmatrix.lowPolyEngine.openglWrapper.shaders.UniformVec3;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class MeshParticleShader extends ShaderProgram {
	
	private static final MyFile FOLDER = FileUtils.getClassLocationFile(MeshParticleShader.class);
	private static final MyFile VERTEX_SHADER = new MyFile(FOLDER, "meshParticleVertex.glsl");
	private static final MyFile FRAGMENT_SHADER = new MyFile(FOLDER, "meshParticleFragment.glsl");
	
	protected UniformMatrix projectionViewMatrix = new UniformMatrix("projectionViewMatrix");
	protected UniformVec3 lightDirection = new UniformVec3("lightDirection");
	protected UniformVec3 lightColour = new UniformVec3("lightColour");
	
	public MeshParticleShader() {
		super(VERTEX_SHADER, FRAGMENT_SHADER, "in_position", "in_normal", "instance_colour", "instance_modelMatrix");
		super.storeAllUniformLocations(projectionViewMatrix, lightDirection, lightColour);
	}
}
