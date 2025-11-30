package thinmatrix.toolbox.colours;

public class GradientPoint {

	public final Colour colour;
	public final float position;//0 to 1

	public GradientPoint(float position, Colour colour){
		if(position < 0 || position > 1)
			throw new IllegalArgumentException("Position must be between 0 and 1 inclusive");
		this.position = position;
		this.colour = colour;
	}


}
