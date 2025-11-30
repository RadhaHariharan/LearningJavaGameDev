package thinmatrix.lowPolyEngine.guis.scalingAlgorithms;

import thinmatrix.lowPolyEngine.guis.uiMain.UiScalingAlgorithm;

public class DefaultUiScaling implements UiScalingAlgorithm {

	@Override
	public float getScaleFactor(int displayWidthPixels, int displayHeightPixels) {
		return 1f;
	}
}
