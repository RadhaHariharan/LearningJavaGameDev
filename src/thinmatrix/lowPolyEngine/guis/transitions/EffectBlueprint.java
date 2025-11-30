package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.Map;

public class EffectBlueprint extends AnimationBlueprint {

	@Override
	protected ValueDriver initDriver(ValueType type, ValueDriverBlueprint driver, Animation oldAnim,
			boolean reverse, float delay) {
		float currentValue = type.getBaseValue();
		if(oldAnim!=null) {
			currentValue = oldAnim.getCurrentValue(type);
		}
		float totalDelay = driver.getSelfDelay() + delay;
		return driver.initDriver(currentValue, type.getBaseValue(), driver.getDuration(), totalDelay);
	}

	@Override
	protected Animation initAnimation(Map<ValueType, ValueDriver> driverInstances, boolean reverse, float delay) {
		return new Effect(driverInstances);
	}

}
