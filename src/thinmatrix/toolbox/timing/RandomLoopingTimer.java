package thinmatrix.toolbox.timing;

import thinmatrix.toolbox.math3d.Maths;

public class RandomLoopingTimer extends Timer{
	
	private final float minTime;
	private final float maxTime;

	public RandomLoopingTimer(float minTime, float maxTime) {
		super(generateTime(minTime, maxTime), true);
		this.minTime = minTime;
		this.maxTime = maxTime;
	}

	@Override
	protected void targetReached() {
		super.time %= duration;
		super.duration = generateTime(minTime, maxTime);
	}
	
	private static float generateTime(float minTime, float maxTime) {
		return Maths.RAND.randFloatBetween(minTime, maxTime);
	}

}
