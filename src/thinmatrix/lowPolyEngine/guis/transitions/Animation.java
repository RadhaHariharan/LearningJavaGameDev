package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.Map;
import java.util.Map.Entry;

public abstract class Animation {
	
	private final Map<ValueType, ValueDriver> valueDrivers;

	private float time = 0;	
	
	protected Animation(Map<ValueType, ValueDriver> valueDrivers) {
		this.valueDrivers = valueDrivers;
	}

	protected void update(float delta, Animator animator) {
		boolean valueChanging = !hasFinished();
		time += delta;
		for(Entry<ValueType, ValueDriver> transition : valueDrivers.entrySet()) {
			float value = transition.getValue().update(delta);
			//IDEA update method takes in time?
			transition.getKey().applyValue(animator, value, valueChanging);
		}
	}
	
	protected float getTime() {
		return time;
	}
	
	protected float getCurrentValue(ValueType type) {
		ValueDriver driver = valueDrivers.get(type);
		return driver.getCurrentValue();
	}
	
	protected Map<ValueType, ValueDriver> getDrivers(){
		return valueDrivers;
	}
	
	protected abstract boolean hasFinished();
	
	protected abstract boolean shouldBeRemoved();
	
}
