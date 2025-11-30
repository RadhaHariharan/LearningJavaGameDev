package thinmatrix.toolbox.valueDrivers;

public class FadeDriver extends ValueDriver {

	private float fadeInTime;
	private float fadeOutStart;
	private float peakValue;

	public FadeDriver(float peak, float start, float end, float duration) {
		super(duration);
		this.peakValue = peak;
		this.fadeInTime = start;
		this.fadeOutStart = end;
	}

	public float getStart() {
		return fadeInTime;
	}

	public void setStart(float start) {
		this.fadeInTime = start;
	}

	public float getEnd() {
		return fadeOutStart;
	}

	public void setEnd(float end) {
		this.fadeOutStart = end;
	}

	public float getPeak() {
		return peakValue;
	}

	public void setPeak(float peak) {
		this.peakValue = peak;
	}

	@Override
	protected float calculateValue(float time) {
		if (time < fadeInTime) {
			return (time / fadeInTime) * peakValue;
		} else if (time > fadeOutStart) {
			return (1 - ((time - fadeOutStart) / (1 - fadeOutStart))) * peakValue;
		} else {
			return peakValue;
		}
	}
}
