package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;

public class GravityParticleComp implements ParticleEffectComponent{

	protected final FloatVar gravity = new FloatVar("gravity", -1);
	
	public GravityParticleComp() {
		
	}
	
	public GravityParticleComp(float gravity) {
		this.gravity.value = gravity;
	}
	
	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		
	}

	@Override
	public void updateParticle(Particle particle) {//TODO params?? Can't even use custom gravity
		particle.velocity.y += Engine.instance().getDelta() * gravity.value;
	}

}
