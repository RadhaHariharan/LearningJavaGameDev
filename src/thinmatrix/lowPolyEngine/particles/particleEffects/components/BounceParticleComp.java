package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.objectPools.Vec2Pool;

public class BounceParticleComp implements ParticleEffectComponent{
	
	private final float speedDamping;
	private final float particleRadius;
	private final float bounceHeight;
	
	public BounceParticleComp(float damping, float particleRadius, float bounceHeight) {
		this.speedDamping = damping;
		this.particleRadius = particleRadius;
		this.bounceHeight = bounceHeight;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		
	}

	@Override
	public void updateParticle(Particle particle) {
		if(particle.position.y - particleRadius * particle.getSize() < bounceHeight && particle.velocity.y < 0) {
			particle.velocity.y = Math.abs(particle.velocity.y * speedDamping);
			Vector2f horizVelocity = Vec2Pool.get(particle.velocity.x, particle.velocity.z);
			horizVelocity.scale(speedDamping);
			particle.velocity.x = horizVelocity.x;
			particle.velocity.z = horizVelocity.y;
			Vec2Pool.release(horizVelocity);
		}
	}

}
