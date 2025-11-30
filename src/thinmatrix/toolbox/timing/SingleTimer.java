package thinmatrix.toolbox.timing;

public class SingleTimer extends Timer {

	public SingleTimer(float length) {
		super(length, true);
	}
	
	public SingleTimer(float length, boolean running) {
		super(length, running);
	}

	@Override
	protected void targetReached() {
		super.running = false;
	}

}
