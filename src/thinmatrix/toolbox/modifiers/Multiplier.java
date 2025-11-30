package thinmatrix.toolbox.modifiers;

public interface Multiplier {
	
	float getValueMultiplier();

	class DefaultMultiplier implements Multiplier{
		@Override
		public float getValueMultiplier() {
			return 1;
		}
	}

}
