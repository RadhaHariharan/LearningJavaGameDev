package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public abstract class AnimationBlueprint {
	
	private final Map<ValueType, ValueDriverBlueprint> valueDrivers = new HashMap<>();

	public AnimationBlueprint add(ValueType type, ValueDriverBlueprint transition) {
		valueDrivers.put(type, transition);
		return this;
	}
	
	protected Animation createInstance(Animation oldModifier, boolean reverse, float delay) {
		Map<ValueType, ValueDriver> driverInstances = new HashMap<>();
		for(Entry<ValueType, ValueDriverBlueprint> driver : valueDrivers.entrySet()) {
			ValueDriver driverInstance = initDriver(driver.getKey(), driver.getValue(), oldModifier, reverse, delay);
			driverInstances.put(driver.getKey(), driverInstance);
		}
		return initAnimation(driverInstances, reverse, delay);
	}
	
	protected abstract ValueDriver initDriver(ValueType type, ValueDriverBlueprint transition, Animation oldModifier, boolean reverse, float delay);

	protected abstract Animation initAnimation(Map<ValueType, ValueDriver> driverInstances, boolean reverse, float delay);

}
