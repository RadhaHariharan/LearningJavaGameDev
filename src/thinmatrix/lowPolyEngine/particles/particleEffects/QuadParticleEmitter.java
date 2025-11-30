package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.ParticleTexture;
import thinmatrix.lowPolyEngine.particles.QuadParticle;

import java.util.List;

public class QuadParticleEmitter extends ParticleEmitter {
	
	private ParticleTexture texture;
	
	public QuadParticleEmitter(ParticleTexture texture, float pps, List<ParticleEffectComponent> components) {
		super(pps, components);
		this.texture = texture;
	}

	@Override
	protected Particle generateParticle() {
		return new QuadParticle(texture, this);
	}
	
	@Override
	public void copySettings(ParticleEffect other) {
		super.copySettings(other);
		this.texture = ((QuadParticleEmitter)other).texture;
	}

}
