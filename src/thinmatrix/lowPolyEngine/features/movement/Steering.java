package thinmatrix.lowPolyEngine.features.movement;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.transforms.Transform;
import thinmatrix.toolbox.objectPools.Vec2Pool;

public class Steering {

	private static final float SHARP_TURN_DAMPING = 0.2f;
	private static final float MIN_STOP_SPEED = 0.1f;

	public final Transform transform;
	public final Vector2f velocity = new Vector2f();

	private final float maxSpeed;
	private float currentTargetSpeed;
	private final float turningForceFactor;
	private final float slowRangeSquared;

	public Steering(Transform transform, float maxSpeed, float turningForceFactor, float slowDownRange) {
		this.transform = transform;
		this.maxSpeed = maxSpeed;
		this.currentTargetSpeed = maxSpeed;
		this.turningForceFactor = turningForceFactor;
		this.slowRangeSquared = slowDownRange * slowDownRange;
	}

	public void resetVelocity() {
		velocity.set(0, 0);
	}

	public boolean goToTarget(Vector2f target, float delta, float reachedRange) {
		return goToTarget(target, delta, reachedRange, false);
	}

	public boolean stopAtTarget(Vector2f target, float delta, float reachedRange) {
		return goToTarget(target, delta, reachedRange, true);
	}

	public void changeSpeed(float factor) {
		this.currentTargetSpeed = maxSpeed * factor;
	}

	public Transform getTransform() {
		return transform;
	}

	private boolean goToTarget(Vector2f target, float delta, float reachedRange, boolean stop) {
		if(checkReached(target, reachedRange, stop)) 
			return true;
		Vector2f desiredVelocity = calculateDesiredVelocityWithStop(target, stop);
		Vector2f turningForce = calculateAcceleration(desiredVelocity, target);
		updateVelocity(turningForce, target, delta);
		updatePosition(delta);
		Vec2Pool.releaseAll(desiredVelocity, turningForce);
		return checkReached(target, reachedRange, stop);
	}
	
	private boolean checkReached(Vector2f target, float reachedRange, boolean stop) {
		if(!hasReachedTarget(target, reachedRange))
			return false;
		if(stop) {
			resetVelocity();
		}
		return true;
	}

	private boolean hasReachedTarget(Vector2f target, float reachedRange) {
		Vector2f position = Vec2Pool.get(transform.getPosition().x, transform.getPosition().z);
		float disSquared = Maths.distanceSquared(position, target);
		Vec2Pool.release(position);
		return disSquared < reachedRange * reachedRange;
	}

	private Vector2f calculateAcceleration(Vector2f desiredVelocity, Vector2f target) {
		Vector2f steerForce = Vector2f.sub(desiredVelocity, velocity, Vec2Pool.get());
		applySharpTurnFriction(desiredVelocity, steerForce);
		steerForce.scale(turningForceFactor);
		return steerForce;
	}

	private void applySharpTurnFriction(Vector2f desiredVelocity, Vector2f steerForce) {
		if (Maths.isSizeZero(desiredVelocity) || Maths.isSizeZero(velocity))
			return;
		Vector2f targetDir = (Vector2f) Vec2Pool.get(desiredVelocity).normalise();
		Vector2f currentDir = (Vector2f) Vec2Pool.get(velocity).normalise();
		float howDifferent = 1 - Math.abs(Vector2f.dot(targetDir, currentDir));
		currentDir.negate();
		Maths.mix(steerForce, currentDir, steerForce, howDifferent * howDifferent * SHARP_TURN_DAMPING);
		Vec2Pool.releaseAll(targetDir, currentDir);
	}

	private void updatePosition(float delta) {
		transform.increasePosition(velocity, delta);
	}

	private Vector2f calculateDesiredVelocityWithStop(Vector2f target, boolean stop) {
		Vector2f position = Vec2Pool.get(transform.getPosition().x, transform.getPosition().z);
		Vector2f desiredVelocity = Maths.getDirection(position, target, Vec2Pool.get());
		float speed = !stop ? currentTargetSpeed : getSpeedFactor(position, target);
		desiredVelocity.scale(speed);
		Vec2Pool.release(position);
		return desiredVelocity;
	}

	private float getSpeedFactor(Vector2f position, Vector2f target) {
		float disSquared = Maths.distanceSquared(position, target);
		if (disSquared < slowRangeSquared) {
			float slowFactor = (disSquared / slowRangeSquared);
			slowFactor *= slowFactor;
			slowFactor = Math.max(slowFactor, MIN_STOP_SPEED);
			return currentTargetSpeed * slowFactor;
		} else {
			return currentTargetSpeed;
		}
	}

	private void updateVelocity(Vector2f acceleration, Vector2f target, float delta) {
		acceleration.scale(delta);
		Vector2f.add(velocity, acceleration, velocity);
	}

}
