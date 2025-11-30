package thinmatrix.lowPolyEngine.guis.utils;

import thinmatrix.lowPolyEngine.guis.transitions.AnimationBlueprint;
import thinmatrix.lowPolyEngine.guis.transitions.TransitionBlueprint;
import thinmatrix.lowPolyEngine.guis.transitions.ValueType;
import thinmatrix.lowPolyEngine.guis.transitions.blueprints.EaseDriverBlueprint;
import thinmatrix.lowPolyEngine.guis.transitions.blueprints.EasingFunction;
import thinmatrix.lowPolyEngine.guis.transitions.blueprints.SlideDriverBlueprint;
import thinmatrix.toolbox.math3d.Easing;

public class Transitions {

	public static final AnimationBlueprint SIMPLE_GROW = grow(1.1f, 0.08f);
	public static final AnimationBlueprint EXPAND_IN = expandFade(0.7f, 0.12f);

	public static AnimationBlueprint fade(float duration) {
		return new TransitionBlueprint().add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
	}

	public static AnimationBlueprint fadeCustom(EasingFunction easing, float duration) {
		return new TransitionBlueprint().add(ValueType.ALPHA, new EaseDriverBlueprint(easing, 0, duration));
	}

	public static AnimationBlueprint scaleUpFromLeft(float scale, float length) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(scale, length));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(-(scale - 1) / 2f, length));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(scale, length));
		return trans;
	}
	
	public static AnimationBlueprint slideXAndFade(float distance, float length) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(distance, length));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, length));
		return trans;
	}

	/**Slide the component horizontally.
	 * @param distance The distance (relative to the size of this component) to slide. Negative distances slide left.
	 * @param duration The duration in seconds of the slide.
	 * @return The transition.
	 */
	public static AnimationBlueprint slideX(float distance, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(distance, duration));
		return trans;
	}
	
	public static AnimationBlueprint slideYAndFade(float distance, float length) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(distance, length));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, length));
		return trans;
	}

	/**SLides the component up or down a bit, using smoothstep.
	 * @param distance The distance (relative to the size of this component) to slide. Negative distances slide up.
	 * @param duration The duration in seconds of the slide.
	 * @return The transition.
	 */
	public static AnimationBlueprint slideY(float distance, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(distance, duration));
		return trans;
	}
	
	public static AnimationBlueprint expandFadeX(float startWidth, float fadeLength, float expandLength) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float startX = 0.5f * (1f - startWidth);
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(startX, expandLength));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(startWidth, expandLength));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, fadeLength));
		return trans;
	}

	public static AnimationBlueprint expandFadeY(float startHeight, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float startY = 0.5f * (1f - startHeight);
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(startY, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(startHeight, duration));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
		return trans;
	}

	public static AnimationBlueprint expandFade(float startSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float startPos = 0.5f * (1f - startSize);
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(startPos, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(startPos, duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
		return trans;
	}

	public static AnimationBlueprint expandElasticFade(float startSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float startPos = 0.5f * (1f - startSize);
		EasingFunction easing = Easing::elasticBounce;
		trans.add(ValueType.X_POS, new EaseDriverBlueprint(easing, startPos, duration));
		trans.add(ValueType.Y_POS, new EaseDriverBlueprint(easing, startPos, duration));
		trans.add(ValueType.WIDTH, new EaseDriverBlueprint(easing, startSize, duration));
		trans.add(ValueType.HEIGHT, new EaseDriverBlueprint(easing, startSize, duration));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
		return trans;
	}

	/**Same as expandFade, but the component expands from the center of the bottom edge (plus an optional offset).
	 * @param startSize The size of the component at the start of the transition, relative to the full size e.g. 0.8 is 80% of the full size.
	 * @param duration The duration in seconds of the transition.
	 * @param yOffset The offset (relative to the full size of this component) under the bottom edge to grow from.
	 * @return The transition.
	 */
	public static AnimationBlueprint expandFadeFromCenterBottom(float startSize, float duration, float yOffset) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float startPosX = 0.5f * (1f - startSize);
		float startPosY = (1 + yOffset) - startSize;
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(startPosX, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(startPosY, duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
		return trans;
	}

	public static AnimationBlueprint expandFadeFromBottomLeft(float startSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();

		float startPosY = 1 - startSize;

		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(startPosY, duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(startSize, duration));
		trans.add(ValueType.ALPHA, new SlideDriverBlueprint(0, duration));
		return trans;
	}
	
	public static AnimationBlueprint expandX(float length) {
		AnimationBlueprint trans = new TransitionBlueprint();
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(0.5f, length));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(0, length));
		return trans;
	}

	public static AnimationBlueprint grow(float endSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float endPos = -(endSize - 1) / 2f;
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(endPos, duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(endSize, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(endPos, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(endSize, duration));
		return trans;
	}

	public static AnimationBlueprint growEqual(float endSize, float aspect, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float changeY = endSize - 1;
		float changeX = changeY / aspect;
		float endPosX = -changeX / 2f;
		float endPosY = -changeY / 2f;
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(endPosX, duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(1+changeX, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(endPosY, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(1+changeY, duration));
		return trans;
	}

	/**The scale of the component changes but the left edge stays in place.
	 * @param endSize The size to scale to.
	 * @param duration The duration in seconds of the scale.
	 * @return The transition.
	 */
	public static AnimationBlueprint growFixedLeft(float endSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float endPos = -(endSize - 1) / 2f;
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(endSize, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(endPos, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(endSize, duration));
		return trans;
	}

	public static AnimationBlueprint growFixedRight(float endSize, float duration) {
		AnimationBlueprint trans = new TransitionBlueprint();
		float endPos = -(endSize - 1) / 2;
		trans.add(ValueType.X_POS, new SlideDriverBlueprint(-(endSize - 1), duration));
		trans.add(ValueType.WIDTH, new SlideDriverBlueprint(endSize, duration));
		trans.add(ValueType.Y_POS, new SlideDriverBlueprint(endPos, duration));
		trans.add(ValueType.HEIGHT, new SlideDriverBlueprint(endSize, duration));
		return trans;
	}

}
