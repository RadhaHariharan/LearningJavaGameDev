package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

/**
 * Fades the particle based on its height.
 */
public class HeightFadeParticleComp implements ParticleEffectComponent {

	private final float particleRadius;
	private final float fadeHeightStart;
	private final float fadeHeightEnd;

	public HeightFadeParticleComp(float particleRadius, float fadeHeightStart, float fadeHeightEnd) {
		this.particleRadius = particleRadius;
		this.fadeHeightStart = fadeHeightStart;
		this.fadeHeightEnd = fadeHeightEnd;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {

	}

	@Override
	public void updateParticle(Particle particle) {
		float particleBottom = particle.position.y - particleRadius * particle.getSize();
		float blend = (particleBottom - fadeHeightEnd) / (fadeHeightStart - fadeHeightEnd);
		blend = Maths.clamp(blend, 0, 1);
		particle.alphaModifier *= blend;
	}
}
