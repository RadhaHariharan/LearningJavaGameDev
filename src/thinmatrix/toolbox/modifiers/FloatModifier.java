package thinmatrix.toolbox.modifiers;

public class FloatModifier implements Multiplier {
	
	public final float modifier;
	
	public FloatModifier(float modifier) {
		this.modifier = modifier;
	}

	@Override
	public float getValueMultiplier() {
		return modifier;
	}

}
