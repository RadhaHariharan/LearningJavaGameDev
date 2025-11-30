package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.toolbox.math3d.Maths;

public class WaitRandom extends Action {

	private final float lowerBound;
	private final float upperBound;

	private float timeLeft;

	public WaitRandom(float lowerBound, float upperBound) {
		if (lowerBound < 0 || upperBound < 0 || upperBound < lowerBound)
			throw new IllegalArgumentException("Bounds must be positive and upperBound must be greater than lowerBound");
		this.lowerBound = lowerBound;
		this.upperBound = upperBound;
	}

	@Override
	public void init() {
		super.init();
		this.timeLeft = Maths.RAND.randFloatBetween(lowerBound, upperBound);
	}

	@Override
	public void update(float delta) {
		timeLeft -= delta;
		if(timeLeft <= 0){
			super.setStatus(Status.PASSED);
		}
	}
}
