package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class SizeParticleComp implements ParticleEffectComponent{

	protected final FloatVar scale = new FloatVar("averageSize", 1);
	protected final FloatVar std = new FloatVar("std", 0);
	
	public SizeParticleComp() {
		
	}
	
	public SizeParticleComp(float scale, float std) {
		this.scale.value = scale ;
		this.std.value = std;
	}
	
	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		particle.baseScale = Maths.RAND.randomGauss(scale.get(params), std.get(params));
	}

	@Override
	public void updateParticle(Particle particle) {
		
	}
	

}
