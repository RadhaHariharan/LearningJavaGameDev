package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;

public class RelativeTextScaling implements UiScaling{

	private final UiComponent component;
	private final boolean width;

	public RelativeTextScaling(UiComponent component, boolean width) {
		this.component = component;
		this.width = width;
	}

	@Override
	public float getSizeMultiplier() {
		float compSize = width ? component.positioning.getPixelWidth() : component.positioning.getPixelHeight();
		return compSize/ Text.LINE_HEIGHT_PIXELS;
	}

	public static RelativeTextScaling width(UiComponent component) {
		return new RelativeTextScaling(component, true);
	}

	public static RelativeTextScaling height(UiComponent component) {
		return new RelativeTextScaling(component, false);
	}
}
