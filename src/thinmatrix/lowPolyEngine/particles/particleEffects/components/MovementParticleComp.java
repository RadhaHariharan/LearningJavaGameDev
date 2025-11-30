package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;

/**
 * Like the speed component, but just updates the movement. Therefore, some other component can be used to determine
 * initial speed. Don't use together with speed component!
 */
public class MovementParticleComp implements ParticleEffectComponent {


	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {

	}

	@Override
	public void updateParticle(Particle particle) {
		float delta = Engine.instance().getDelta();
		particle.position.x += particle.velocity.x * delta;
		particle.position.y += particle.velocity.y * delta;
		particle.position.z += particle.velocity.z * delta;
	}

}
