package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec2Pool;
import thinmatrix.toolbox.objectPools.Vec3Pool;

/**
 * Spawns particles on the surface of a vertical cylinder, excluding the top and bottom. Centered on the origin.
 */
public class ChimneyParticleSpawn implements ParticleEffectComponent {

	protected final FloatVar radiusVar = new FloatVar("radius", 1f);
	protected final FloatVar heightVar = new FloatVar("height", 1f);

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		Vector3f offset = Vec3Pool.get();
		Vector2f pos = Maths.RAND.randUnitVec2(Vec2Pool.get());
		pos.scale(radiusVar.get(params));
		offset.x = pos.x;
		offset.z = pos.y;
		Vec2Pool.release(pos);
		float fullHeight = heightVar.get(params);
		float height = Maths.RAND.randFloat(fullHeight);
		offset.y = (-fullHeight*0.5f) + height;
		particle.applyTranslation(offset);
		Vec3Pool.release(offset);
	}

	@Override
	public void updateParticle(Particle particle) {

	}
}
