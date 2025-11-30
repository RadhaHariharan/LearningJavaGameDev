package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;

public class FanOutParticleComp implements ParticleEffectComponent {

	private final float xConstant;
	private final float zConstant;
	private final float speed;

	private final FloatVar speedMultiplier = new FloatVar("speed_multiplier", 1);

	public FanOutParticleComp(float speed, float xConstant, float zConstant) {
		this.xConstant = xConstant;
		this.zConstant = zConstant;
		this.speed = speed;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		float y = 1;
		Vector3f particlePos = new Vector3f(particle.position);
		particlePos.y = y;
		particlePos.x *= xConstant;
		particlePos.z *= zConstant;
		particlePos.normalise();
		particlePos.scale(speed * speedMultiplier.get(params));
		particle.velocity.set(particlePos);
	}

	@Override
	public void updateParticle(Particle particle) {

	}
}
