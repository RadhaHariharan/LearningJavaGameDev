package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.toolbox.valueDrivers.ValueDriver;

import java.util.Map;

public class Effect extends Animation {

	private boolean endless;

	protected Effect(Map<ValueType, ValueDriver> valueDrivers) {
		super(valueDrivers);
		this.endless = determineEndlessness(valueDrivers);
	}
	
	public void stop() {
		this.endless = false;
		for (ValueDriver driver : super.getDrivers().values()) {
			driver.stopAfterNextPeriod();
		}
	}

	@Override
	protected boolean hasFinished() {
		if (endless)
			return false;
		for (ValueDriver driver : super.getDrivers().values()) {
			if (!driver.isFinished())
				return false;
		}
		return true;
	}

	@Override
	protected boolean shouldBeRemoved() {
		return hasFinished();
	}

	private static boolean determineEndlessness(Map<ValueType, ValueDriver> valueDrivers) {
		for (ValueDriver driver : valueDrivers.values()) {
			if (driver.isEndless())
				return true;
		}
		return false;
	}

}
