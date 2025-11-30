package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.Map;

public class Transition extends Animation{

	private final float duration;
	private final boolean reverse;
	
	protected Transition(Map<ValueType, ValueDriver> valueDrivers, boolean reverse, float duration) {
		super(valueDrivers);
		this.duration = duration;
		this.reverse = reverse;
	}
	
	@Override
	protected boolean hasFinished() {
		return getTime() > duration;
	}
	
	@Override
	protected boolean shouldBeRemoved() {
		return reverse && hasFinished();
	}
	
}
