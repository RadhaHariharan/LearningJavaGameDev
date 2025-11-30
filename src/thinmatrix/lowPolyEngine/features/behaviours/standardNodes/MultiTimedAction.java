package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.toolbox.math3d.transforms.Transform;

public class MultiTimedAction extends TimedAction{

	private final Transform transform;
	private final int count;

	protected MultiTimedAction(Transform transform, float singleDuration, int count) {
		super(singleDuration);
		this.transform = transform;
		this.count = count;
	}

	@Override
	protected void updateProgress(float progress) {

	}
}
