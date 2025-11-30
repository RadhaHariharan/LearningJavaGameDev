package thinmatrix.lowPolyEngine.guis.scalingAlgorithms;

import thinmatrix.lowPolyEngine.guis.uiMain.UiScalingAlgorithm;

/**
 * Scales the UI based on the display size. 1280/720 is the base size. If the display size is smaller, then the UI will
 * be scaled down proportionally.For bigger display sizes the UI is scaled up, but at half the amount that the display
 * size is above 1280/720. For displays that are double or more, the UI
 */
public class HomegrownScaling implements UiScalingAlgorithm {

	private static final float BASE_WIDTH = 1280*1.2f;
	private static final float BASE_HEIGHT = 720*1.2f;

	private static final float LARGE_SCREEN_FACTOR = 2;//after this the UI just continues to scale up in proportion with the screen size
	private static final float MIDDLE_SCALING_FACTOR = 0.3f;//the amount that the UI scales up for each unit above 1 while less than LARGE_SCREEN_FACTOR. If set to 1, the UI will always scale exactly with the screen size. Less than 1 and it scales slower than the screen size.
	private static final float UPPER_FACTOR = (1 + LARGE_SCREEN_FACTOR * MIDDLE_SCALING_FACTOR - MIDDLE_SCALING_FACTOR)/LARGE_SCREEN_FACTOR;

	@Override
	public float getScaleFactor(int displayWidthPixels, int displayHeightPixels) {
		float widthFactor = displayWidthPixels / BASE_WIDTH;
		float heightFactor = displayHeightPixels / BASE_HEIGHT;
		float factor = Math.min(widthFactor, heightFactor);
		if(factor <= 1){
			return factor;
		}else if(factor >= LARGE_SCREEN_FACTOR){
			return factor * UPPER_FACTOR;
		}else{
			return 1 + (factor - 1) * MIDDLE_SCALING_FACTOR;
		}
	}
}
