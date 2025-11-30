package thinmatrix.lowPolyEngine.guis.uiComponent;

public abstract class UiConstraint {

	private boolean posOnly = false;
	private boolean scaleOnly = false;

	private boolean xAxis;
	private boolean posValue;
	private UiComponent current;
	private UiComponent parent;

	protected void setAxis(boolean xAxis, boolean posValue) {
		this.xAxis = xAxis;
		this.posValue = posValue;
		if ((posOnly && !posValue))
			throw new IllegalStateException("This constraint can only be used for position!");
		if ((scaleOnly && posValue))
			throw new IllegalStateException("This constraint can only be used for scale!");
	}

	protected boolean isXAxis() {
		return xAxis;
	}

	protected boolean isPosValue() {
		return posValue;
	}

	/**
	 * @return The parent of the component which will be positioned by this
	 *         constraint.
	 */
	protected UiComponent getParent() {
		return parent;
	}
	
	protected boolean isSibling(UiComponent sibling) {
		return sibling.parent == this.parent;
	}

	/**
	 * @return The component which will be positioned by this constraint.
	 */
	protected UiComponent getComponent() {
		return current;
	}

	protected void setPosOnly() {
		if (scaleOnly)
			throw new IllegalStateException("Cannot set both pos and scale only!");
		posOnly = true;
	}

	protected void setScaleOnly() {
		if (posOnly)
			throw new IllegalStateException("Cannot set both pos and scale only!");
		scaleOnly = true;
	}

	/**
	 * Converts a pixel value to a relative value (relative to the parent's size) for the relevant axis.
	 * 
	 * @param pixels The pixel value to convert.
	 * @return The relative value in the current coordinate system.
	 */
	protected float pixelsToRelative(int pixels) {
		return pixels / getParentPixelSize();
	}

	/**
	 * @return The pixel size of the relevant axis of the parent component of the
	 *         component which will be positioned using this constraint.
	 */
	protected float getParentPixelSize() {
		return xAxis ? parent.positioning.getPixelWidth() : parent.positioning.getPixelHeight();
	}

	protected void notifyDimensionChange(boolean scaleChange) {
		current.notifyDimensionChange(scaleChange);
	}

	protected void notifyAdded(UiConstraints otherConstraints, UiComponent current, UiComponent parent) {
		this.parent = parent;
		this.current = current;
		completeSetUp(otherConstraints);
	}

	/**
	 * Gets the corresponding constraint for the other axis. E.g. if a positional
	 * constraint, then it returns the pos constraint for the other axis. If x pos,
	 * it returns y pos. If width, it returns height, etc.
	 *
	 * @param otherConstraints All the constraints for this component.
	 * @return The corresponding constraint for the other axis.
	 */
	protected UiConstraint getOtherAxisConstraint(UiConstraints otherConstraints) {
		if (isPosValue()) {
			return isXAxis() ? otherConstraints.getY() : otherConstraints.getX();
		} else {
			return isXAxis() ? otherConstraints.getHeight() : otherConstraints.getWidth();
		}
	}

	/**
	 * Gets the corresponding size constraint for the same axis as this constraint.
	 * E.g. if this is the x pos constraint, then it will return the width
	 * constraint.
	 * 
	 * @param otherConstraints All the constraints for this component.
	 * @return The size constraint for the same axis as this constraint.
	 */
	protected UiConstraint getSizeConstraint(UiConstraints otherConstraints) {
		return isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	/**
	 * Not used much (or really needed), but I was trying a way to skip the
	 * conversion from absolute to relative back to absolute for some components.
	 * Ultimately the component needs screen space (abs) values for scale, and some
	 * scale constraints are already abs (e.g. pixelconstraint). This can be
	 * overridden to avoid the back and forth conversion.
	 * 
	 * @return
	 */
	protected float getScreenSpaceScale() {
		Dimensions parentDimensions = parent.positioning.screenSpace;
		float parentScreenSpace = isXAxis() ? parentDimensions.width : parentDimensions.height;
		return getRelativeValue() * parentScreenSpace;
	}

	protected abstract void completeSetUp(UiConstraints otherConstraints);

	public abstract float getRelativeValue();

	public abstract void setPixelValue(int pixels);// TODO auto notify component of dimension change (Except text height
													// constraint though!)

	public abstract void setRelativeValue(float value);// TODO auto notify component of dimension change

	// IDEA getter for pixel value too

}
