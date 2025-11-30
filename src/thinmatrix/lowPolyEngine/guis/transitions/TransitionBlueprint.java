package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.Map;

public class TransitionBlueprint extends AnimationBlueprint{
	
	private float totalDuration = 0;

	@Override
	public AnimationBlueprint add(ValueType type, ValueDriverBlueprint transition) {
		super.add(type, transition);
		totalDuration = Math.max(totalDuration, transition.getTotalDuration());
		return this;
	}
	
	@Override
	protected Animation initAnimation(Map<ValueType, ValueDriver> driverInstances, boolean reverse, float delay) {
		float transitionDuration = totalDuration + delay;
		return new Transition(driverInstances, reverse, transitionDuration);
	}
	
	@Override
	protected ValueDriver initDriver(ValueType type, ValueDriverBlueprint driverBlueprint, Animation oldModifier, boolean reverse, float delay) {
		float baseValue = type.getBaseValue();
		float currentValue = reverse ? driverBlueprint.getTargetValue() : baseValue;
		if(oldModifier!=null) {
			currentValue = oldModifier.getCurrentValue(type);
		}
		float target = reverse ? baseValue : driverBlueprint.getTargetValue();
		float selfDelay = reverse ? totalDuration - driverBlueprint.getTotalDuration() : driverBlueprint.getSelfDelay();
		return driverBlueprint.initDriver(currentValue, target, driverBlueprint.getDuration(), delay + selfDelay);
	}

}
