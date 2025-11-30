package thinmatrix.toolbox.valueDrivers;

public abstract class ValueDriver {

	private float startTime;
	private final float length;

	private float currentTime = 0;

	private float currentValue;

	private boolean stopAfterPeriod = false;
	private boolean stopped = false;

	private boolean hasUpdated = false;

	public ValueDriver(float length) {
		this.length = length;
		this.startTime = 0;
		this.currentValue = calculateValue(0);
	}
	
	public ValueDriver(float length, boolean onlyOnePeriod) {
		this.length = length;
		this.startTime = 0;
		this.stopAfterPeriod = onlyOnePeriod;
	}

	public ValueDriver(float startTime, float length, boolean onlyOnePeriod) {
		this.length = length;
		this.startTime = startTime;
		this.stopAfterPeriod = onlyOnePeriod;
	}

	public float update(float delta) {
		hasUpdated = true;
		this.currentTime += delta;
		if (currentTime < startTime) {
			this.currentValue = calculateValue(0);
			return currentValue;
		}
		float totalTime = length + startTime;
		if (currentTime >= totalTime) {
			currentTime %= totalTime;
			startTime = 0;
			if (stopAfterPeriod) {
				this.stopped = true;
			}
		}
		float relativeTime = stopped ? 1 : (currentTime - startTime) / length;
		this.currentValue = calculateValue(relativeTime);
		return currentValue;
	}

	public void stopAfterNextPeriod() {
		this.stopAfterPeriod = true;
	}

	/**
	 * @param time - A value between 0 and 1, indicating how far into this period.
	 * @return The value at this time.
	 */
	protected abstract float calculateValue(float time);

	public boolean isFinished() {
		return stopped;
	}
	
	public boolean isEndless() {
		return !stopAfterPeriod;
	}

	public float getCurrentValue() {
		if(!hasUpdated)
			return calculateValue(0);
		return currentValue;
	}

}
