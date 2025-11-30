package thinmatrix.lowPolyEngine.guis.uiMain;

import thinmatrix.lowPolyEngine.guis.scalingAlgorithms.DefaultUiScaling;
import thinmatrix.lowPolyEngine.guis.uiResources.UiStyleConfigs;

public class UiConfigs {

	public float manualUiSize = 1;
	public int windowMinWidth = 600;
	public int windowMinHeight = 350;
	public UiStyleConfigs style = new UiStyleConfigs();
	public UiScalingAlgorithm uiScalingAlgorithm = new DefaultUiScaling();
	public boolean enableHotloading = false;

}
