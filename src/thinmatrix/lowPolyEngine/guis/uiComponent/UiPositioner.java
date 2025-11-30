package thinmatrix.lowPolyEngine.guis.uiComponent;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.toolbox.objectPools.Vec2Pool;

public class UiPositioner {

	public final Dimensions screenSpace = new Dimensions();
	public final PreferredSizes preferredSize = new PreferredSizes();

	private final UiComponent component;
	
	private UiConstraints constraints;

	private final Vector2f modifiedSpace = new Vector2f(1, 1);
	//IDEA maybe have modify dimensions here, set by animator

	protected UiPositioner(UiComponent component) {
		this.component = component;
	}
	
	public void setConstraints(UiConstraints constraints) {
		this.constraints = constraints;
		constraints.notifyAdded(component, component.parent);
	}
	
	public UiConstraints getConstraints() {
		return constraints;
	}
	
	public Vector2f getTotalScaleModifier() {
		return modifiedSpace;
	}
	
	//All these methods below IGNORE modifiers. The act as if there were no modifiers being used on this UI component, or any of its parents.

	public float pixelsToRelativeX(float pixels) {
		return pixels / getPixelWidth();
	}

	public float pixelsToRelativeY(float pixels) {
		return pixels / getPixelHeight();
	}
	
	/**
	 * Multiply this with a child component's pixel width to get its screen space width (before applying its own anim)
	 * @return The multiplier.
	 */
	public float getScreenWidthMultiplier() {
		return modifiedSpace.x/Ui.getDisplayWidth();
	}
	
	/**Multiply this with a child component's pixel height to get its screen space height (before applying its own anim)
	 * @return The multiplier.
	 */
	public float getScreenHeightMultiplier() {
		return modifiedSpace.y/Ui.getDisplayHeight();
	}

	public float getPixelWidth() {
		return (screenSpace.width * Ui.getDisplayWidth()) / modifiedSpace.x;
	}

	public float getPixelHeight() {
		return (screenSpace.height * Ui.getDisplayHeight()) / modifiedSpace.y;
	}

	public float getAspectRatio() {
		return getPixelWidth() / getPixelHeight();
	}

	public float getRelativeHeightCoords(float relativeWidth) {
		return relativeWidth * getAspectRatio();
	}

	public float getRelativeWidthCoords(float relativeHeight) {
		return relativeHeight / getAspectRatio();
	}
	
	//********************************************


	protected void notifyDimensionChange(boolean scaleChange) {
		if (scaleChange) {
			updateModifiedSpace();
		}
		calculateScreenSpacePosition(scaleChange);
	}
	
	private void updateModifiedSpace() {
		Vector2f parentModify = component.parent.positioning.modifiedSpace;
		this.modifiedSpace.x = parentModify.x * getAnimWidth();
		this.modifiedSpace.y = parentModify.y * getAnimHeight();
	}

	/**
	 * @return The position of the mouse relative to this component. (0,0) is at the top left of this component, (1,1) is at the bottom right.
	 */
	public Vector2f getMouseRelativePos() {
		Mouse mouse = Ui.getMouse();
		float relPosX = (mouse.getX() - screenSpace.x) / screenSpace.width;
		float relPosY = (mouse.getY() - screenSpace.y) / screenSpace.height;
		return Vec2Pool.get(relPosX, relPosY);
	}

	/**
	 * @return The x position of the mouse, relative to this component. 0 is at the left of the component, 1 is at the right.
	 */
	public float getMouseRelativeX() {
		Mouse mouse = Ui.getMouse();
		return (mouse.getX() - screenSpace.x) / screenSpace.width;
	}

	/**
	 * @return The y position of the mouse, relative to this component. 0 is at the top of the component, 1 is at the bottom.
	 */
	public float getMouseRelativeY() {
		Mouse mouse = Ui.getMouse();
		return (mouse.getY() - screenSpace.y) / screenSpace.height;
	}

	protected void calculateScreenSpacePosition(boolean calcScale) {
		// TODO optimize and remove unnecessary calcs, double
		// calcing on width/height, etc. Consider dirty flag and cache
		Dimensions parent = component.parent.positioning.screenSpace;
		screenSpace.x = parent.x + (constraints.getX().getRelativeValue() + getAnimationX()) * parent.width;
		screenSpace.y = parent.y + (constraints.getY().getRelativeValue() + getAnimationY()) * parent.height;
		if (calcScale) {
			screenSpace.width = constraints.getWidth().getScreenSpaceScale() * getAnimWidth();
			screenSpace.height = constraints.getHeight().getScreenSpaceScale() * getAnimHeight();
		}
	}

	private float getAnimWidth() {
		if (component.animator == null) {
			return 1;
		}
		return component.animator.getWidth();
	}

	private float getAnimHeight() {
		if (component.animator == null) {
			return 1;
		}
		return component.animator.getHeight();
	}

	private float getAnimationX() {
		if (component.animator == null) {
			return 0;
		}
		return component.animator.getX() * constraints.getWidth().getRelativeValue();
	}

	private float getAnimationY() {
		if (component.animator == null) {
			return 0;
		}
		return component.animator.getY() * constraints.getHeight().getRelativeValue();
	}

}
