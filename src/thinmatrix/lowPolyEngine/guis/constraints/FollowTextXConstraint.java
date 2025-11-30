package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.toolbox.errors.ProgramError;

/**
 * A positional constraint only that positions the component after (to the
 * right) of the final line of some text, with some specified pixel padding in
 * between. This is used instead of FollowConstraint for text as the actual text
 * can finish before the right side of the text component. Only works if the text is a sibling component!
 *
 */
public class FollowTextXConstraint extends UiConstraint {
	
	private final Text siblingText;
	private final int padding;

	public FollowTextXConstraint(Text siblingText, int padding) {
		super.setPosOnly();
		this.siblingText = siblingText;
		this.padding = padding;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		if(!super.isSibling(siblingText))
			throw new ProgramError("FollowTextXConstraint only works if the text component is a sibling.");
		if (!super.isXAxis())
			throw new ProgramError("FollowTextXConstraint is only for the x axis");
	}

	@Override
	public float getRelativeValue() {
		float relPad = super.pixelsToRelative(padding);
		float siblingRelPos = siblingText.positioning.getConstraints().getX().getRelativeValue();
		float textLineLength = super.pixelsToRelative((int) siblingText.getLastLineEndPx());
		return siblingRelPos + textLineLength + relPad;
	}

	@Override
	public void setPixelValue(int pixels) {
		throw new ProgramError("Can't set pixel value for FollowTextXConstraint.");
	}

	@Override
	public void setRelativeValue(float value) {
		throw new ProgramError("Can't set relative value for FollowTextXConstraint.");
	}

}
