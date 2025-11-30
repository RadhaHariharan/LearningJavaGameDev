package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.uiMain.Ui;

public class ClippingBounds {

	public final Dimensions screenSpace;

	ClippingBounds(Dimensions screenSpace) {
		this.screenSpace = screenSpace;
	}


	/**
	 * @return The bounds [x, y, width, height] in pixels, of this component, relative to the bottom left of the screen.
	 */
	public int[] getPixelBounds() {
		return new int[]{
				Math.round(screenSpace.x * Ui.getActualDisplayWidthPixels()),
				Math.round((1f - (screenSpace.y + screenSpace.height)) * Ui.getActualDisplayHeightPixels()),//opengl has 0,0 at bottom left
				Math.round(screenSpace.width * Ui.getActualDisplayWidthPixels()),
				Math.round(screenSpace.height * Ui.getActualDisplayHeightPixels())
		};
	}

}
