package thinmatrix.lowPolyEngine.guis.uiComponent;

import org.lwjgl.util.vector.Vector2f;

public class Dimensions {

	protected float x, y;
	protected float width, height;
	
	public float getX() {
		return x;
	}
	
	public void setX(float x) {
		this.x = x;
	}
	
	public float getY() {
		return y;
	}
	
	public void setY(float y) {
		this.y = y;
	}
	
	public float getWidth() {
		return width;
	}
	
	public void setWidth(float width) {
		this.width = width;
	}
	
	public float getHeight() {
		return height;
	}
	
	public void setHeight(float height) {
		this.height = height;
	}
	
	public void set(float x, float y, float width, float height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}

	/**Converts a position which is in the same coordinate system as these dimensions and converts it to a relative position, relative to these dimensions, where top left is (0, 0) and bottom right is (1, 1).
	 * @param position 2d position (x,y) in the same coordinate system as these dimensions. This position will be modified to be relative to these dimensions.
	 */
	public void convertToRelative(Vector2f position){
		position.x = (position.x - x) / width;
		position.y = (position.y - y) / height;
	}
	
	public boolean contains(float testX, float testY) {
		return testX >= x && testX <= x + width && testY >= y && testY <= y + height;
	}
	
	
}
