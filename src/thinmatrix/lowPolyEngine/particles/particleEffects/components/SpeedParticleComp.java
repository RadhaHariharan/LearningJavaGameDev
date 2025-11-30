package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class SpeedParticleComp implements ParticleEffectComponent{
	
	private final Vector3f initialDirection;
	private final float angle;
	private final float initialSpeed;
	private final float speedStd;

	protected final FloatVar speedMultiplier = new FloatVar("speed_multiplier", 1);

	private final boolean isDirectionLinkedToOffset;
	private final boolean isOnlyHorizontal;

	public SpeedParticleComp(Vector3f initialDirection, float angle, float initialSpeed, float speedStd) {
		this.initialDirection = initialDirection;
		initialDirection.normalise();
		this.angle = angle;
		this.initialSpeed = initialSpeed;
		this.speedStd = speedStd;
		this.isDirectionLinkedToOffset = false;
		this.isOnlyHorizontal = false;
	}

	/**Creates a particle component that sets the initial direction of the particle based on the offset from the origin.
	 * @param onlyHorizontal If true, the initial direction will be calculated only based on the x,z offset from the origin.
	 * @param errorAngle Error margin, angle in degrees from the calculated direction.
	 * @param initialSpeed Average speed
	 * @param speedStd Standard deviation of the speed
	 */
	public SpeedParticleComp(boolean onlyHorizontal, float errorAngle, float initialSpeed, float speedStd) {
		this.isOnlyHorizontal = onlyHorizontal;
		this.isDirectionLinkedToOffset = true;
		this.initialDirection = null;
		this.angle = errorAngle;
		this.initialSpeed = initialSpeed;
		this.speedStd = speedStd;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		float multiplier = speedMultiplier.get(params);
		Vector3f averageDirection = getAverageDirection(particle);
		Vector3f direction = Maths.generateRandomUnitVectorWithinCone(averageDirection, angle, Vec3Pool.get());
		direction.scale(Maths.RAND.randomGauss(initialSpeed, speedStd)*multiplier);
		particle.velocity.set(direction);
		Vec3Pool.release(direction);
		if(isDirectionLinkedToOffset){
			Vec3Pool.release(averageDirection);
		}
	}

	@Override
	public void updateParticle(Particle particle) {
		float delta = Engine.instance().getDelta();
		particle.position.x += particle.velocity.x * delta;
		particle.position.y += particle.velocity.y * delta;
		particle.position.z += particle.velocity.z * delta;
	}

	private Vector3f getAverageDirection(Particle particle){
		if(!isDirectionLinkedToOffset)
			return initialDirection;
		Vector3f offset = Vec3Pool.get();
		offset.set(particle.position);
		if(isOnlyHorizontal){
			offset.y = 0;
		}
		if(offset.x != 0 || offset.z != 0) {
			offset.normalise();
		}
		return offset;
	}

}
