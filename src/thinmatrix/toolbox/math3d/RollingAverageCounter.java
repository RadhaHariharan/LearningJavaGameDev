package thinmatrix.toolbox.math3d;

public class RollingAverageCounter extends RollingAverage{
	
	private final int framesPerMaxUpdate;
	
	private int count = 0;
	private int framesSinceMaxUpdate = 0;
	
	private int nextMax = 0;
	private int recentMax = 0;

	public RollingAverageCounter(int max, int framesPerMaxUpdate) {
		super(max);
		this.framesPerMaxUpdate = framesPerMaxUpdate;
	}
	
	public RollingAverageCounter(int max) {
		super(max);
		this.framesPerMaxUpdate = 1;
	}
	
	public void increment() {
		count++;
	}
	
	public void update() {
		super.addValue(count);
		nextMax = Math.max(count, nextMax);
		this.count = 0;
		if(++framesSinceMaxUpdate >= framesPerMaxUpdate) {
			updateMax();
		}
	}
	
	public int getRecentMax() {
		return recentMax;
	}
	
	private void updateMax() {
		this.recentMax = nextMax;
		this.nextMax = 0;
		framesSinceMaxUpdate = 0;
	}

}
