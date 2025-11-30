package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class SquareSpawnParticleComp implements ParticleEffectComponent{
	
	private final float width;
	private final float height;

	public SquareSpawnParticleComp(float width, float height) {
		this.width = width;
		this.height = height;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		//TODO facing direction
		particle.position.x += Maths.RAND.randFloatBetween(0 - width*0.5f, 0 + width * 0.5f);
		particle.position.z += Maths.RAND.randFloatBetween(0 - height*0.5f, 0 + height * 0.5f);
	}

	@Override
	public void updateParticle(Particle particle) {

	}

	
	
}
