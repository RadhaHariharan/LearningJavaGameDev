package thinmatrix.lowPolyEngine.guis.uiComponent;

/**
 * Used for scaling UI elements (such as text and rounded corners) relative to the dimensions of another component.
 *
 */
public class PercentScaling implements UiScaling{

	private final UiComponent parent;
	private final boolean width;
	
	private PercentScaling(UiComponent parent, boolean width) {
		this.parent = parent;
		this.width = width;
	}

	@Override
	public float getSizeMultiplier() {
		return width ? parent.positioning.getPixelWidth() : parent.positioning.getPixelHeight();
	}
	
	public static PercentScaling width(UiComponent component) {
		return new PercentScaling(component, true);
	}

	public static PercentScaling height(UiComponent component) {
		return new PercentScaling(component, false);
	}
	

}
