package thinmatrix.lowPolyEngine.guis.uiComponent;

/**
 * Holds the preferred size of a component. These may be used during initialization to set the size of the component
 */
public class PreferredSizes {

	private float width, height;

	public void setWidth(float width) {
		this.width = width;
	}

	public void setHeight(float height) {
		this.height = height;
	}

	public float getWidth() {
		return width;
	}

	public float getHeight() {
		return height;
	}

	//get aspect ratio
	public float getAspectRatio() {
		return width / height;
	}

	public void set(float width, float height) {
		this.width = width;
		this.height = height;
	}

	public void setAspectRatio(float aspectRatio) {
		this.width = aspectRatio;
		this.height = 1;
	}

}
