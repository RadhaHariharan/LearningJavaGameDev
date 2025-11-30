package thinmatrix.toolbox.modifiers;

public class ModifiableValue extends Multipliers {
	
	private final float baseValue;
	
	private float modifiedValue;
	
	public ModifiableValue(float baseValue) {
		this.baseValue = baseValue;
		this.modifiedValue = baseValue;
	}
	
	@Override
	public void addMultiplier(Multiplier value) {
		super.addMultiplier(value);
		this.modifiedValue = baseValue * super.getMultiplier();
	}

	@Override
	public void removeMultiplier(Multiplier value) {
		super.removeMultiplier(value);
		this.modifiedValue = baseValue * super.getMultiplier();
	}

	public float get() {
		return modifiedValue;
	}

}
