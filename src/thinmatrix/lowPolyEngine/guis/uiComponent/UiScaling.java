package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.uiMain.Ui;

public interface UiScaling {

	UiScaling FIXED = () -> 1;
	UiScaling WIDTH_RELATIVE = () -> Ui.getDisplayWidth() / 1280f;
	UiScaling HEIGHT_RELATIVE = () -> Ui.getDisplayHeight() / 720f;

	float getSizeMultiplier();

}
