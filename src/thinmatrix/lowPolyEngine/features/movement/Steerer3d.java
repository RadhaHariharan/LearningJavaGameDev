package thinmatrix.lowPolyEngine.features.movement;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.transforms.Transform;
import thinmatrix.toolbox.objectPools.Vec2Pool;
import thinmatrix.toolbox.smoothValues.SmoothAngle;

public class Steerer3d {

	private static final float SHARP_TURN_DAMPING = 0.2f;//settable
	private static final float MIN_STOP_SPEED = 0.02f;

	private static final float DECELLERATION = 2f;//probably should be settable
	private static final float HEIGHT_NORMALIZATION_SPEED = 2f;//probably should be settable
	private static final float ROTATION_REACHED_THRESHOLD = 5f;

	private static final float ROTATION_NORMALIZATION_SPEED = 70;

	public final Transform transform;
	private final MoveAnimation animation;
	private final float slowRange;
	private final float turningForce;
	private final float maxSpeed;

	private final Vector2f velocity = new Vector2f();
	private final SmoothAngle rotation = new SmoothAngle(0, 3f);//should be settable
	private float lastHeight;

	public Steerer3d(Transform transform, MoveAnimation animation, float speed, float turningForce, float slowRange) {
		this.transform = transform;
		this.animation = animation;
		this.maxSpeed = speed;
		this.turningForce = turningForce;
		this.slowRange = slowRange;
		restart();
	}

	public float getCurrentMoverRotation(){
		return rotation.get();
	}

	public void relatchRotation(){
		rotation.force(transform.getRotY());
	}

	public void restart(){
		velocity.set(0, 0);
		rotation.force(transform.getRotY());
		lastHeight = transform.getPosition().y;
	}

	public boolean goTo(Vector3f target, float delta) {
		return goTo(target, false, false, 0, delta);
	}

	public boolean stopAt(Vector3f target, float delta) {
		return goTo(target, true, false, 0, delta);
	}

	public boolean stopAtAndFace(Vector3f target, float endRotation, float delta) {
		return goTo(target, true, true, endRotation, delta);
	}

	public boolean stopNowAndFace(float endRotation, float delta){
		boolean notMoving = decellerate(delta);
		updateFacingRotation(delta, 0, true, endRotation);
		if(notMoving){
			normalizeRotations(delta);
			normalizeHeight(delta);
		}else {
			animation.update(velocity, delta);
		}
		return rotation.reachedTarget(ROTATION_REACHED_THRESHOLD) && notMoving && rollAndPitchAtZero() && isHeightNormalized();
	}

	private void normalizeHeight(float delta){
		float currentHeight = transform.getPosition().y;
		float nextHeight = Maths.lerpTowards(currentHeight, lastHeight, HEIGHT_NORMALIZATION_SPEED, delta);
		transform.setHeight(nextHeight);
	}

	private boolean isHeightNormalized(){
		return transform.getPosition().y == lastHeight;
	}

	private void normalizeRotations(float delta){
		transform.setRoll(moveRotationToZero(transform.getRoll(), delta));
		transform.setPitch(moveRotationToZero(transform.getPitch(), delta));
		if(rollAndPitchAtZero()){
			transform.setPivotHeight(0);
		}
	}

	private boolean rollAndPitchAtZero(){
		return transform.getRoll() == 0 && transform.getPitch() == 0;
	}

	private float moveRotationToZero(float currentRotation, float delta){
		float normalizedRotation = Maths.normalizeAngle(currentRotation);
		return Maths.lerpTowards(normalizedRotation, 0, ROTATION_NORMALIZATION_SPEED, delta);
	}

	private boolean decellerate(float delta){
		float currentSpeed = velocity.length();
		float targetSpeed = currentSpeed - DECELLERATION * delta;
		if(targetSpeed <= 0){
			velocity.set(0, 0);
		}else{
			transform.setHeight(lastHeight);
			velocity.scale(targetSpeed/currentSpeed);
			transform.increasePosition(velocity.x * delta, 0, velocity.y * delta);
		}
		return targetSpeed <= 0;
	}

	private boolean goTo(Vector3f target, boolean stop, boolean stopWithRot, float endRotation, float delta) {
		Vector2f toTarget = calcVectorToTarget(target);
		float disToTarget = toTarget.length();
		boolean reachedTarget;
		if(disToTarget == 0){
			reachedTarget = true;
		}else{
			updateVelocity(toTarget, delta);
			applySpeedLimit(disToTarget, stop);
			reachedTarget = checkReached(disToTarget, delta);
			updateHeight(toTarget, target.y, delta);
			updatePosition(stop && reachedTarget, target, delta);
		}
		updateFacingRotation(delta, disToTarget, stop && stopWithRot, endRotation);
		animation.update(velocity, delta);
		Vec2Pool.releaseAll(toTarget);
		return reachedTarget && (!stopWithRot || rotation.reachedTarget(ROTATION_REACHED_THRESHOLD));
	}

	private boolean atTarget(Vector3f target){
		Vector3f pos = transform.getPosition();
		return pos.x == target.x && pos.y == target.y && pos.z == target.z;
	}

	private boolean checkReached(float disToTarget, float delta) {
		float speed = velocity.length();
		float disThisFrame = speed * delta;
		return disToTarget <= disThisFrame;
	}

	private void updateHeight(Vector2f toTarget, float targetHeight, float delta) {
		Vector2f movement = Vec2Pool.get(velocity);
		movement.scale(delta);
		float progress = Maths.projectionScalarProportion(toTarget, movement);
		lastHeight = Maths.mix(lastHeight, targetHeight, progress);
		transform.setHeight(lastHeight);
		Vec2Pool.release(movement);
	}

	private void updatePosition(boolean finishMovement, Vector3f target, float delta) {
		if (finishMovement) {
			velocity.set(0, 0);
			transform.setPosition(target.x, target.y, target.z);
		} else {
			transform.increasePosition(velocity.x * delta, 0, velocity.y * delta);
		}
	}

	private void applySpeedLimit(float disToTarget, boolean stop) {
		float speedLimit = getSpeedLimit(disToTarget, stop);
		float speed = velocity.length();
		if (speed > speedLimit) {
			velocity.scale(speedLimit / speed);
		}
	}

	private Vector2f calcVectorToTarget(Vector3f target) {
		float toTargetX = target.x - transform.getPosition().x;
		float toTargetZ = target.z - transform.getPosition().z;
		return Vec2Pool.get(toTargetX, toTargetZ);
	}

	private void updateFacingRotation(float delta, float disToTarget, boolean stopWithRot, float endRot) {
		if (stopWithRot && disToTarget < slowRange) {
			rotation.setTarget(endRot);
		} else if (velocity.x != 0 || velocity.y != 0) {
			rotation.setTarget(Maths.getFacingAngle(velocity));
		}
		rotation.update(delta);
		transform.setRotation(rotation.get());
	}

	private void updateVelocity(Vector2f toTarget, float delta) {
		Vector2f idealVelocity = Vec2Pool.get(toTarget);
		idealVelocity.normalise();
		idealVelocity.scale(maxSpeed);
		Vector2f acceleration = calculateAcceleration(idealVelocity);
		acceleration.scale(delta);
		Vector2f.add(velocity, acceleration, velocity);
		Vec2Pool.releaseAll(acceleration, idealVelocity);
	}

	private Vector2f calculateAcceleration(Vector2f desiredVelocity) {
		Vector2f steerForce = Vector2f.sub(desiredVelocity, velocity, Vec2Pool.get());
		applySharpTurnFriction(desiredVelocity, steerForce);
		steerForce.scale(turningForce);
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

	private float getSpeedLimit(float disToTarget, boolean stop) {
		if (!stop)
			return maxSpeed;
		float slowDownFactor = getSlowDownFactor(disToTarget);
		return maxSpeed * slowDownFactor;
	}

	private float getSlowDownFactor(float disToTarget) {
		if (disToTarget < slowRange) {
			float progress = disToTarget / slowRange;
			return Math.max((float) Math.sqrt(progress), MIN_STOP_SPEED);
		}
		return 1;
	}

}
