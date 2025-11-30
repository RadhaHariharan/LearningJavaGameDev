package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Easing;

public class ScaleUpParticleComp implements ParticleEffectComponent{
	
	private final float startScale;

	public ScaleUpParticleComp(float startScale) {
		this.startScale = startScale;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {

	}

	@Override
	public void updateParticle(Particle particle) {
		float progress = Easing.smoothStop3(particle.getProgress());
		particle.scaleModifier *= (startScale + (1 - startScale) * progress);
	}

}
