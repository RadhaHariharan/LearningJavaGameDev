package thinmatrix.lowPolyEngine.guis.constraints;

/**
 * Not properly implemented, need full support for wrapping. Right now this is just a pixel constraint, and you need to
 * manually resize at the end of the component's init method.
 */
public class WrapConstraint extends PixelConstraint {

	public WrapConstraint() {
		super(400);
	}
}
