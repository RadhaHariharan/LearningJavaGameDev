package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

public abstract class TimedAction extends Action {

	private final float duration;

	private float currentTime;

	protected TimedAction(float duration) {
		this.duration = duration;
	}

	@Override
	public void init() {
		super.init();
		this.currentTime = 0;
	}

	@Override
	public void update(float delta) {
		if (currentTime >= duration) {// TODO this condition should never be true. Check at some point and remove if
			// that's the case.
			System.err.println(
					"Animation called with current time already greater than duration! This should never happen. Investigate! "+this);
			return;
		}
		currentTime += delta;
		float normalizedTime = Math.min(1, (currentTime / duration));
		updateProgress(normalizedTime);
		if (currentTime >= duration)
			setStatus(Status.PASSED);
	}

	/**
	 * @param progress - number between 0 and 1, showing how far through the action
	 *                 it currently is.
	 */
	protected abstract void updateProgress(float progress);



}
