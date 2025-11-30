package thinmatrix.toolbox.timing;

public class NanoTimer {

	private final long maxTime;
	private long remainingTime;
	private long lastTime;

	public NanoTimer(long timeNanoSeconds) {
		this.maxTime = timeNanoSeconds;
		restart();
	}

	public void restart() {
		this.remainingTime = maxTime;
		this.lastTime = System.nanoTime();
	}

	public boolean check() {
		long timeNow = System.nanoTime();
		remainingTime -= (timeNow - lastTime);
		lastTime = timeNow;
		return remainingTime <= 0;
	}

}
