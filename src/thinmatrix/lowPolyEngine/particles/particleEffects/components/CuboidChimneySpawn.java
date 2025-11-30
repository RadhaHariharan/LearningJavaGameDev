package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

/**
 * Spawns particles evenly on the surface of a cuboid, excluding the top and bottom faces. The origin is the bottom center
 * of the cuboid (good for surrounding ground based entities that are cuboid shaped).
 */
public class CuboidChimneySpawn implements ParticleEffectComponent {

	protected final FloatVar xLength = new FloatVar("cuboid_x_length", 1f);
	protected final FloatVar yLength = new FloatVar("cuboid_y_length", 1f);
	protected final FloatVar zLength = new FloatVar("cuboid_z_length", 1f);

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		Vector3f offset = Vec3Pool.get();
		float xSize = xLength.get(params);
		float zSize = zLength.get(params);
		float ySize = yLength.get(params);

		float total = (xSize + zSize) * 2;
		float randomNumber = Maths.RAND.randFloat(total);

		if(randomNumber < xSize * 2){//spawn front or back
			offset.x = Maths.RAND.randFloat(xSize) - (xSize * 0.5f);
			offset.y = Maths.RAND.randFloat(ySize);
			offset.z = (randomNumber < xSize) ? -(zSize * 0.5f) : (zSize * 0.5f);
		}else{//spawn sides
			offset.z = Maths.RAND.randFloat(zSize) - (zSize * 0.5f);
			offset.y = Maths.RAND.randFloat(ySize);
			offset.x = (randomNumber < xSize * 2 + zSize) ? -(xSize * 0.5f) : (xSize * 0.5f);
		}
		particle.applyTranslation(offset);
		Vec3Pool.release(offset);
	}

	@Override
	public void updateParticle(Particle particle) {

	}

}
