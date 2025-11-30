package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.lowPolyEngine.features.movement.Steerer3d;

/**
 * Smoothly stops any movement and moves all rotations back to 0, except for the y rotation which is smoothly
 * transitioned to the aim rotation.
 */
public class TransitionAction extends Action {

	private final float aimRotation;
	private final Steerer3d mover;

	public TransitionAction(Steerer3d mover, float aimRotation) {
		this.mover = mover;
		this.aimRotation = aimRotation;
	}

	@Override
	public void init() {
		super.init();
		mover.relatchRotation();//TODO maybe, but what if rotY was part of walking anim. Do this if not currently walking
	}

	@Override
	public void update(float delta) {
		boolean reached = mover.stopNowAndFace(aimRotation, delta);
		if(reached){
			setStatus(Status.PASSED);
		}
	}

}
