package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * A width constraint that extends the width of the component up to the left-side of some text, with optional padding.
 */
public class FillToTextX extends UiConstraint {

	private final int padding;
	private final Text text;

	private UiConstraint xPos;

	public FillToTextX(Text text, int padding){
		super.setScaleOnly();
		this.text = text;
		this.padding = padding;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.xPos = otherConstraints.getX();
	}

	@Override
	public float getRelativeValue() {
		float relPad = padding / getParentPixelSize();
		float siblingRelPos = text.positioning.getConstraints().getX().getRelativeValue();
		float textStartRel = text.getLastLineStartPx()/super.getParentPixelSize();
		textStartRel += siblingRelPos;
		return (textStartRel-relPad) - xPos.getRelativeValue();
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {

	}
}
