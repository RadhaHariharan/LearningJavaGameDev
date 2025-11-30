package thinmatrix.lowPolyEngine.particles;

import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEmitter;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

public class MeshParticle extends Particle{

	public final ParticleMesh mesh;
	public float rotX, rotY, rotZ;
	public final Colour colour = new Colour(0.4f,0.4f,2f);//colour pools?
	
	private final Matrix4f modelMatrix = new Matrix4f();
	
	public MeshParticle(ParticleMesh mesh, ParticleEmitter system) {
		super(system);
		this.mesh = mesh;
		ParticleMaster.instance().registerMeshParticle(this);
	}
	
	public Matrix4f calcModelMatrix() {
		Maths.updateModelMatrix(modelMatrix, position, rotY, rotX, rotZ, getSize(), 0);
		return modelMatrix;
	}
	
}
