package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class FadeParticleComp implements ParticleEffectComponent{

	private final float fadeInPeriod;
	private final float baseAlpha;
	private final float fadeOutAtProgress;
	
	public FadeParticleComp(float baseAlpha, float fadeInPeriod, float fadeOutAtProgress) {
		this.baseAlpha = baseAlpha;
		this.fadeInPeriod = fadeInPeriod;
		this.fadeOutAtProgress = fadeOutAtProgress;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		particle.baseAlpha = baseAlpha;
		particle.alphaModifier *= fadeInPeriod == 0 ? 1 : 0;
	}

	@Override
	public void updateParticle(Particle particle) {
		float prog = particle.getProgress();
		if(prog < fadeInPeriod) {
			particle.alphaModifier *= (prog/fadeInPeriod);
		}else if(prog > fadeOutAtProgress) {
			particle.alphaModifier *= (1 - Maths.clamp((prog - fadeOutAtProgress) / (1 - fadeOutAtProgress), 0, 1));
		}else {
			particle.alphaModifier *= 1;
		}
		
	}
	
	

}
