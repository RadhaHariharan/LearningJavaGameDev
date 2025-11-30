package thinmatrix.lowPolyEngine.engineMain.gameObjects;

public class Environment {

	public final Light sun;
	public final float fogDensity;
	//could have wind speed, ambient light settings, etc.

	public Environment(Light sun, float fogDensity) {
		this.sun = sun;
		this.fogDensity = fogDensity;
	}

}
