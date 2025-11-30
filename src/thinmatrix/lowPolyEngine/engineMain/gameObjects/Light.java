package thinmatrix.lowPolyEngine.engineMain.gameObjects;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class Light {
	
	private Vector3f lightDirection = new Vector3f(0, -1, 0);
	private Colour lightColour = new Colour(1f, 0.82f, 0.69f);
	private Vector3f lightSettings = new Vector3f(1f, 1f, 0.0f);//ambient, diffuse, shade
	
	public Light(float diffuse, float ambient){
		lightSettings.x = ambient;
		lightSettings.y = diffuse;
	}
	
	public Light(Vector3f direction, Colour colour, float diffuse, float ambient){
		this(diffuse, ambient);
		setLightDirection(direction);
		this.lightColour.set(colour);
	}
	
	public Light(Vector3f direction, Colour colour){
		setLightDirection(direction);
		this.lightColour.set(colour);
	}
	
	public void setLightDirection(Vector3f dir){
		lightDirection.set(dir);
		lightDirection.normalise();
	}
	
	public void setColour(Colour colour){
		lightColour.set(colour);
	}

	public Vector3f getLightDirection() {
		return lightDirection;
	}

	public Colour getLightColour() {
		return lightColour;
	}

	public Vector3f getLightSettings() {
		return lightSettings;
	}	
	
}
