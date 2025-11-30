package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.constraints.DefaultScale;
import thinmatrix.toolbox.errors.ErrorManager;

public class UiConstraints {

	private UiConstraint xConstraint;
	private UiConstraint yConstraint;
	private UiConstraint widthConstraint;
	private UiConstraint heightConstraint;

	public UiConstraints() {
	}

	public void notifyAdded(UiComponent current, UiComponent parent) {
		if (widthConstraint == null){
			setWidth(new DefaultScale());
		}
		if (heightConstraint == null){
			setHeight(new DefaultScale());
		}
		try {
			xConstraint.notifyAdded(this, current, parent);
			yConstraint.notifyAdded(this, current, parent);
			widthConstraint.notifyAdded(this, current, parent);
			heightConstraint.notifyAdded(this, current, parent);
		} catch (Exception e) {
			ErrorManager.crashWithUserAlert("Ui Set-up Error", "Unable to set up the constraints for a UI.", e);
		}
	}

	public UiConstraints(UiConstraint x, UiConstraint y, UiConstraint width, UiConstraint height) {
		setX(x);
		setY(y);
		setWidth(width);
		setHeight(height);
	}

	public UiConstraint getX() {
		return xConstraint;
	}

	public UiConstraint getY() {
		return yConstraint;
	}

	public UiConstraint getWidth() {
		return widthConstraint;
	}

	public UiConstraint getHeight() {
		return heightConstraint;
	}

	public void setX(UiConstraint xConstraint) {
		this.xConstraint = xConstraint;
		xConstraint.setAxis(true, true);
	}

	public void setY(UiConstraint yConstraint) {
		this.yConstraint = yConstraint;
		yConstraint.setAxis(false, true);
	}

	public void setWidth(UiConstraint widthConstraint) {
		this.widthConstraint = widthConstraint;
		widthConstraint.setAxis(true, false);
	}

	public void setHeight(UiConstraint heightConstraint) {
		this.heightConstraint = heightConstraint;
		heightConstraint.setAxis(false, false);
	}

}
