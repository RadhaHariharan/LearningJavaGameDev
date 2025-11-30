package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class CustomConstraint extends UiConstraint{

	private final CustomConstraintCalc calculation;
	
	public CustomConstraint(CustomConstraintCalc calculation) {
		this.calculation = calculation;
	}
	
	@Override
	public float getRelativeValue() {
		return calculation.getRelativeValue();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set custom constraint pixel value");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set custom constraint relative value");
	}
	
	public static interface CustomConstraintCalc{
		
		public float getRelativeValue();
		
	}
	

}
