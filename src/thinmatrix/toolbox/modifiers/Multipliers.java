package thinmatrix.toolbox.modifiers;

import java.util.HashSet;
import java.util.Set;

public class Multipliers {
	
	private final Set<Multiplier> multipliers = new HashSet<>();
	
	public void addMultiplier(Multiplier value) {
		multipliers.add(value);
	}
	
	public void removeMultiplier(Multiplier value) {
		multipliers.remove(value);
	}
	
	public float getMultiplier() {
		float value = 1;
		for(Multiplier multiplier : multipliers) {
			value *= multiplier.getValueMultiplier();
		}
		return value;
	}

}
