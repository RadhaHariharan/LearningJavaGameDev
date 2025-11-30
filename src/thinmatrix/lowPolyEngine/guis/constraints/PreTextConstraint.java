package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Positional constraint that places the component before the start of the text, with a given pixel padding.
 */
public class PreTextConstraint extends UiConstraint{
	
	private final int padding;
	private final Text text;
	
	private UiConstraint sizeConstraint;

	/**Positional constraint that places the component before the start of the text, with a given pixel padding.
	 * @param text The text to place the component before
	 * @param padding Padding in pixels between the right side of the component and the left side of the text.
	 */
	public PreTextConstraint(Text text, int padding) {
		this.text = text;
		this.padding = padding;
		super.setPosOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float relPad = padding / getParentPixelSize();
		UiConstraints cons = text.positioning.getConstraints();
		float siblingRelPos = isXAxis() ? cons.getX().getRelativeValue() : cons.getY().getRelativeValue();
		float textStartRel = text.getLastLineStartPx()/super.getParentPixelSize();
		float selfSize = sizeConstraint.getRelativeValue();
		return (siblingRelPos + textStartRel) - (relPad+selfSize);
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {
	}
	
	

}
