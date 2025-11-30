package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.constraints.PixelConstraint;

/**
 * There is not proper support for this in the UI system yet. For now the size
 * will need to be manually changed when the contents of the component change.
 *
 */
public class WrapContentConstraint extends PixelConstraint{
	
	public WrapContentConstraint() {
		super(100);//arbitrary non-zero value for now to avoid NaN in child constraints when they calc their rel values.
		super.setScaleOnly();
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Don't call setRelativeValue() on a WrapContentConstraint! Set the pixel size instead.");
	}
	
	

}
