package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.ParticleMesh;

import java.util.List;

public class MeshParticleEmitter extends ParticleEmitter {
	
	private ParticleMesh mesh;

	public MeshParticleEmitter(ParticleMesh mesh, float pps, List<ParticleEffectComponent> components) {
		super(pps, components);
		this.mesh = mesh;
	}

	@Override
	public void copySettings(ParticleEffect other) {
		super.copySettings(other);
		this.mesh = ((MeshParticleEmitter)other).mesh;
	}

	@Override
	protected Particle generateParticle() {
		return new MeshParticle(mesh, this);
	}

}
