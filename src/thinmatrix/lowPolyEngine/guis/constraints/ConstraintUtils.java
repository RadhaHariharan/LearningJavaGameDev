package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.lowPolyEngine.guis.utils.RelPadding;

public class ConstraintUtils {

	public static UiConstraints getDefault() {
		return new UiConstraints();
	}

	public static UiConstraints getRelative(float x, float y, float width, float height) {
		return new UiConstraints(new RelativeConstraint(x), new RelativeConstraint(y), new RelativeConstraint(width),
				new RelativeConstraint(height));
	}

	public static UiConstraints getPixel(int x, int y, int width, int height) {
		return new UiConstraints(new PixelConstraint(x), new PixelConstraint(y), new PixelConstraint(width),
				new PixelConstraint(height));
	}

	public static UiConstraints getRelativePos(float x, float y) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new RelativeConstraint(x));
		cons.setY(new RelativeConstraint(y));
		return cons;
	}

	public static UiConstraints getPixelPos(int x, int y) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new PixelConstraint(x));
		cons.setY(new PixelConstraint(y));
		return cons;
	}

	public static void setRelativePos(UiConstraints cons, float x, float y) {
		cons.setX(new RelativeConstraint(x));
		cons.setY(new RelativeConstraint(y));
	}

	public static void setRelativeSize(UiConstraints cons, float width, float height) {
		cons.setWidth(new RelativeConstraint(width));
		cons.setHeight(new RelativeConstraint(height));
	}

	public static void setPixelPos(UiConstraints cons, int x, int y) {
		cons.setX(new PixelConstraint(x));
		cons.setY(new PixelConstraint(y));
	}

	public static void setPixelSize(UiConstraints cons, int width, int height) {
		cons.setWidth(new PixelConstraint(width));
		cons.setHeight(new PixelConstraint(height));
	}

	public static UiConstraints fill() {
		return getRelative(0, 0, 1, 1);
	}

	public static UiConstraints fill(int padding) {
		return new UiConstraints(new PixelConstraint(padding), new PixelConstraint(padding), new FillConstraint(padding),
				new FillConstraint(padding));
	}

	public static UiConstraints fill(float padding){
		return new UiConstraints(new RelativeConstraint(padding), new RelativeConstraint(padding), new FillRelativeConstraint(padding),
				new FillRelativeConstraint(padding));

	}

	public static UiConstraints fill(int topPadding, int sidePadding, int bottomPadding) {
		return new UiConstraints(new PixelConstraint(sidePadding), new PixelConstraint(topPadding), new FillConstraint(sidePadding),
				new FillConstraint(bottomPadding));
	}

	public static UiConstraints fill(RelPadding relPadding) {
		return new UiConstraints(new RelativeConstraint(relPadding.sides), new RelativeConstraint(relPadding.top), new FillRelativeConstraint(relPadding.sides),
				new FillRelativeConstraint(relPadding.bottom));
	}

	/**
	 * Scales the component (while maintaining the desired aspect ratio) until it completely fills the parent
	 * component.
	 *
	 * @param aspectRatio The desired aspect ratio of the component.
	 * @return The constraints.
	 */
	public static UiConstraints scaleToFit(float aspectRatio) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new CenterConstraint());
		cons.setWidth(new BestFitConstraint(aspectRatio));
		cons.setHeight(new BestFitConstraint(aspectRatio));
		return cons;
	}

	/**
	 * Full constraints for a component that fills the parent exactly while the aspect ratio is within the given bounds.
	 * When the aspect ratio becomes to extreme, the component's aspect ratio is fixed at the max or min and the
	 * component is scaled so that it fills the parent on one axis. The other axis will be smaller than the parent, and the component is centered.
	 *
	 * @param maxWidthToHeightRatio The maximum with:height ratio of the component.
	 * @param maxHeightToWidthRatio The maximum height:width ratio of the component.
	 * @return The constraints.
	 */
	public static UiConstraints scaleToFitWithLimitedAspect(float maxWidthToHeightRatio, float maxHeightToWidthRatio) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new CenterConstraint());
		cons.setWidth(new AspectFitConstraint(maxWidthToHeightRatio));
		cons.setHeight(new AspectFitConstraint(maxHeightToWidthRatio));
		return cons;
	}


	/**
	 * @return Constraints with x and y centered. Scale is still to be set.
	 */
	public static UiConstraints getCenteredPos() {
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new CenterConstraint());
		return cons;
	}

	public static UiConstraints centered(int width, int height) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new CenterConstraint());
		cons.setWidth(new PixelConstraint(width));
		cons.setHeight(new PixelConstraint(height));
		return cons;
	}

	public static UiConstraints centeredRelSquare(float relWidth) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new CenterConstraint());
		cons.setWidth(new RelativeConstraint(relWidth));
		cons.setHeight(new RatioConstraint(1));
		return cons;
	}

}
