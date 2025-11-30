package thinmatrix.lowPolyEngine.guis.uiComponent;

public class AlphaControl {
	
	private final UiComponent component;
	
	private float selfAlpha = 1;
	private float totalAlpha = 1;
	
	protected AlphaControl(UiComponent component) {
		this.component = component;
	}
	
	public void set(float selfAlpha) {
		this.selfAlpha = selfAlpha;
		if (component.isInitialized()) {
			notifyTotalAlphaChange();
		}
	}

	/**
	 * Get the alpha value.
	 * 
	 * @return The alpha setting for this component only. This is NOT the total
	 *         alpha for this component, which is affected by the alpha value of
	 *         parents as well.
	 */
	public float getSelfValue() {
		return selfAlpha;
	}

	/**
	 * @return The actual alpha value that this UI element will be rendered at.
	 */
	public float getTotalValue() {
		return totalAlpha;
	}

	public void notifyTotalAlphaChange() {
		calcTotalAlpha();
		for (UiComponent child : component.getChildren()) {
			child.alpha.notifyTotalAlphaChange();
		}
	}
	
	protected void calcTotalAlpha() {
		float animationAlpha = component.animator == null ? 1 : component.animator.getAlpha();
		this.totalAlpha = component.parent.alpha.getTotalValue() * selfAlpha * animationAlpha;
	}

}
