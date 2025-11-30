package thinmatrix.toolbox.colours;

/**
 * A 1D gradient of colours.
 */
public interface ColourGradient {

	/**
	 * @param value between 0 and 1
	 * @return The colour at the given value in the gradient, in a new colour object.
	 */
	Colour get(float value);

}
