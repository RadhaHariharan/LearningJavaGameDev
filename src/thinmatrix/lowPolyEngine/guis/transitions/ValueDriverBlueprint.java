package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

public interface ValueDriverBlueprint {
	
	public ValueDriver initDriver(float startValue, float endValue, float duration, float totalDelay);
	public float getTotalDuration();
	public float getDuration();
	public float getSelfDelay();
	
	/**Only important for transition drivers.
	 * @return The output value on which the driver will end.
	 */
	public float getTargetValue();

}
