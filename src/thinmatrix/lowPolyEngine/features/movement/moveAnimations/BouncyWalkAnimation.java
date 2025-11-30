package thinmatrix.lowPolyEngine.features.movement.moveAnimations;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.features.movement.MoveAnimation;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.transforms.Transform;

public class BouncyWalkAnimation implements MoveAnimation {

	private static final float BOUNCE_HEIGHT = 0.1f;
	private static final float BOUNCE_SPEED = 2.8f;
	private static final float ROTATION_AMOUNT = 8;

	private static final float PIVOT_HEIGHT = 0.3f;

	private final float maxSpeed;
	private final Transform transform;

	private float animTime = 0;

	public BouncyWalkAnimation(Transform transform, float maxSpeed) {
		this.maxSpeed = maxSpeed;
		this.transform = transform;
		transform.setPivotHeight(PIVOT_HEIGHT);
	}

	@Override
	public void update(Vector2f velocity, float delta) {
		float speedMulti = velocity.length() / maxSpeed;
		animTime += delta * BOUNCE_SPEED;
		float bounce = speedMulti * (Maths.sineWave(animTime)*0.5f+0.5f);

		transform.increasePosition(0, bounce * BOUNCE_HEIGHT, 0);
		transform.setRoll(speedMulti * Maths.sineWave(animTime*0.5f)*ROTATION_AMOUNT);
	}

}
