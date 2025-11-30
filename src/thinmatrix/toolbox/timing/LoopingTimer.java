package thinmatrix.toolbox.timing;

public class LoopingTimer extends Timer{
	public LoopingTimer(float duration) {
		super(duration, true);
	}

	@Override
	protected void targetReached() {
		time %= duration;
	}
}
