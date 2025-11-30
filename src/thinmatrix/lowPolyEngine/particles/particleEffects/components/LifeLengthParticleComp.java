package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class LifeLengthParticleComp implements ParticleEffectComponent{

	private final float averageLife;
	private final float std;
	
	public LifeLengthParticleComp(float averageLife, float std) {
		this.averageLife = averageLife;
		this.std = std;
	}
	
	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		particle.lifeLength = Maths.RAND.randomGauss(averageLife, std);
	}

	@Override
	public void updateParticle(Particle particle) {
		particle.timeAlive += Engine.instance().getDelta();
		particle.dead = particle.timeAlive > particle.lifeLength;
	}

}
