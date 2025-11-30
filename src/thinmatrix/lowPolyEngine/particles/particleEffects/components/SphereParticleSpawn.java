package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class SphereParticleSpawn implements ParticleEffectComponent {

	final FloatVar radius = new FloatVar("radius");
	final FloatVar height = new FloatVar("radius_y");

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		float xzRadius = radius.get(params);
		float yRadius = height.get(params);
		Vector3f offset = Maths.RAND.randomPointInElipsoid(xzRadius, yRadius, xzRadius, Vec3Pool.get());
		particle.applyTranslation(offset);
		Vec3Pool.release(offset);
	}

	@Override
	public void updateParticle(Particle particle) {

	}
}
