package thinmatrix.lowPolyEngine.inputsOutputs.timing;

import org.lwjgl.glfw.GLFW;
import thinmatrix.toolbox.math3d.RollingAverage;

public class FrameTimer {
	
	private static final float MAX_DELTA = 0.1f;
	private static final float STABLE_TIME = 1.5f;
	private static final int ROLL_AVG_COUNT = 20;
	
	private static final int NANOS_IN_SECOND = 1000 * 1000 * 1000;
	
	private final float idealDelta;
	
	private RollingAverage deltaAverage = new RollingAverage(ROLL_AVG_COUNT);

	private float lastFrameActualDelta;
	private long lastFrameTime;
	private float applicationTime = 0;
	private float delta;
	
	private double timeSinceStart = 0;
	
	public FrameTimer(float idealFps){
		this.idealDelta = 1f / idealFps;
		this.delta = idealDelta;
		this.lastFrameTime = getCurrentTime();
	}
	
	public void update(){
		long currentFrameTime = getCurrentTime();
		this.lastFrameActualDelta = (float)(currentFrameTime - lastFrameTime) / NANOS_IN_SECOND;
		float frameLength = Math.min(MAX_DELTA, lastFrameActualDelta);
		this.lastFrameTime = currentFrameTime;
		applicationTime += frameLength;
		if (applicationTime < STABLE_TIME) {
			frameLength = idealDelta;
		}
		deltaAverage.addValue(frameLength);
		this.delta = deltaAverage.getAverage();
		timeSinceStart += delta;
	}

	public float getLastFrameActualDelta(){
		return lastFrameActualDelta;
	}
	
	public float getDelta(){
		return delta;
	}
	
	/**
	 * @return Time in seconds since the engine started.
	 */
	public double getTime() {
		return timeSinceStart;
	}
	
	private long getCurrentTime() {
		return (long) (GLFW.glfwGetTime() * NANOS_IN_SECOND);
	}

}
