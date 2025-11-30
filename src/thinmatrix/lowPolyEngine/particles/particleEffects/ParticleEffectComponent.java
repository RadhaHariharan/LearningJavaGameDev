package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;

public interface ParticleEffectComponent {

	public void initParticle(Particle particle, ParticleEffectParams params);
	public void updateParticle(Particle particle);
	
}
