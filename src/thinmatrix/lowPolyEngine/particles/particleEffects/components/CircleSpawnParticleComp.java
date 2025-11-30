package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class CircleSpawnParticleComp implements ParticleEffectComponent {

	private final Vector3f normal;
	private final float radius;
	
	public CircleSpawnParticleComp(Vector3f normal, float radius) {
		this.normal = normal;
		normal.normalise();
		this.radius = radius;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		Vector3f offset = Maths.randomPointOnCircle(normal, radius);
		Maths.translateVec3(particle.position, offset);
	}

	@Override
	public void updateParticle(Particle particle) {

	}

}
