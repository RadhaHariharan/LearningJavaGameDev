package thinmatrix.toolbox.math3d;

/**
 * The input value t is always between 0-1, as is the output value.
 */
public class Easing {

	public static float smoothStart2(float t) {
		return t * t;
	}

	public static float smoothStart3(float t) {
		return t * t * t;
	}

	public static float smoothStart4(float t) {
		return t * t * t * t;
	}

	public static float smoothStart5(float t) {
		return t * t * t * t * t;
	}

	public static float smoothStop2(float t) {
		t = 1 - t;
		return 1 - (t * t);
	}

	public static float smoothStop3(float t) {
		t = 1 - t;
		return 1 - (t * t * t);
	}

	public static float smoothStop4(float t) {
		t = 1 - t;
		return 1 - (t * t * t * t);
	}

	public static float smoothStop5(float t) {
		t = 1 - t;
		return 1 - (t * t * t * t * t);
	}

	public static float flip(float t) {
		return 1 - t;
	}

	public static float mix(float a, float b, float t) {
		return a + (b - a) * t;
	}

	/**
	 * Function that starts at 1 and then linearly decreases to 0 after the "startFade" value. Output is clamped between
	 * 0 and 1, so it's safe to input any value if you wish.
	 *
	 * @param t         The input, 0 to 1 (but other values are also safe)
	 * @param startFade The value at which the fade starts.
	 * @return The output, 0 to 1
	 */
	public static float fadeOut(float t, float startFade) {
		return Maths.clamp0to1(1 - (t - startFade) / (1 - startFade));
	}

	/**
	 * A function that starts at 0, fades into 1, and then fades out to 0 again. The fade periods are linear and their
	 * length is determined by the fadeThreshold.
	 *
	 * @param t             The input, 0 to 1 (but other values are also safe)
	 * @param fadeThreshold The length of the fade periods, both at the start and end of the animation.
	 * @return The output, 0 to 1
	 */
	public static float fadeInOut(float t, float fadeThreshold) {
		if (t < fadeThreshold) {
			return Maths.clamp0to1(t / fadeThreshold);
		} else if (t > 1 - fadeThreshold) {
			return Maths.clamp0to1((1 - t) / fadeThreshold);
		} else {
			return 1;
		}
	}

	public static float mixDegrees(float angleA, float angleB, float t) {
		float endAngle = angleA + Maths.angleDifference(angleA, angleB);
		return mix(angleA, endAngle, t);
	}

	public static float scale(float x, float scale) {
		return x * scale;
	}

	public static float popAndWobble(float t) {
		float amplitude = 0.4f;
		float damping = 6;
		float frequency = 4.2f;
		float multiplier = (float) (amplitude * Math.exp(-damping * t));
		return (float) (1 + (multiplier * Math.sin(frequency * t * Math.PI)));
	}

	public static float popAndWobble(float t, float amplitude) {
		float damping = 6;
		float frequency = 4.2f;
		float multiplier = (float) (amplitude * Math.exp(-damping * t));
		return (float) (1 + (multiplier * Math.sin(frequency * t * Math.PI)));
	}

	public static float reverseScale(float x, float scale) {
		return x * (1 - scale);
	}

	public static float smoothstep2(float t) {
		return t * t * (3 - 2 * t);
	}

	public static float smoothstepInv2(float t) {
		return t + (t - (t * t * (3f - 2f * t)));
	}

	public static float smoothstep3(float t) {
		return t * t * t * (t * (t * 6 - 15) + 10);
	}

	public static float arch(float t) {
		return 4 * t * (1 - t);
	}

	public static float softBounce(float t) {
		float smoothX = smoothstep2(t);
		float val = (smoothX * 2 - 1);
		return 1 - val * val;
	}

	/**
	 * Function starts at 0, and end at 1. The gradient at the start slowly increases (during the first "period"
	 * seconds), then remains constant, before slowly decreasing to 0 at the end (during the last "period" seconds). Can
	 * be used to ease in and out other animations, like smoothstep, but with a long constant speed section in the
	 * middle: float value = animationFunction(fadeInfadeOut(t, period));
	 *
	 * @param firstT The time (0-1)
	 * @param period The length of the fade in and out periods.
	 * @return The output, 0 when t=0, 1 when t=1.
	 */
	public static float fadeInfadeOut(float firstT, float period) {
		period = period / (1 - period * 0.5f);
		float halfPeriod = period * 0.5f;
		float scaleFactor = 1f / (1 - halfPeriod);
		float t = firstT * (1 + halfPeriod);

		if (t < period) {
			return fadeInFunction(t, period, scaleFactor);
		} else if (t > 1 - halfPeriod) {
			return 1f - fadeInFunction(1 - t + halfPeriod, period, scaleFactor);
		} else {
			return (t - halfPeriod) * scaleFactor;
		}
	}

	private static float fadeInFunction(float t, float period, float scaleFactor) {
		float tCubed = t * t * t;
		float periodSquared = period * period;
		float base = (tCubed) / (periodSquared) - (tCubed * t) / (2 * periodSquared * period);
		return base * scaleFactor;
	}

	/**
	 * Starts at 0 and ends at 0. Like arch() but with a small bounce at the end.
	 *
	 * @param t The input, 0 to 1
	 * @return The output, 0 to 1
	 */
	public static float bounceArch(float t) {
		float tSquared = t * t;
		return 11.799f * Math.abs(t * tSquared - 1.7f * tSquared + 0.7f * t);
	}

	public static float jumpUp(float t) {
		if (t >= 1)
			return 1;
		t = t * 0.666666666f;
		return 4.5f * t * (1 - t);
	}

	public static float jumpUp(float t, float height) {
		if (t >= 1)
			return 1;
		float value = (float) calcScalingValue(height);
		t = t * value;
		return height * t * (1 - t);
	}

	private static double calcScalingValue(float height) {
		return (1 + Math.sqrt(1 - 4f / height)) / 2f;
	}

	public static float jumpOff(float t) {
		return jumpUp(1 - t);
	}

	public static float bellCurve(float t) {
		return 64 * flip(smoothStop3(t)) * smoothStart3(t);
	}

	public static float bounceIn(float t, float bounceSize) {
		if (t >= 1)
			return 1;
		t = t * t;
		//TODO use quick sin?
		float wave = (float) (Math.sin(t * 2f * Math.PI - Math.PI / 2f) * bounceSize + bounceSize);
		float blend = smoothstep2(t);
		return mix(wave, 1, blend);
	}

	public static float easeOutBounce(float t) {
		float n1 = 7.5625f;
		float d1 = 2.75f;

		if (t < 1 / d1) {
			return n1 * t * t;
		} else if (t < 2f / d1) {
			return n1 * (t -= 1.5f / d1) * t + 0.75f;
		} else if (t < 2.5f / d1) {
			return n1 * (t -= 2.25f / d1) * t + 0.9375f;
		} else {
			return n1 * (t -= 2.625f / d1) * t + 0.984375f;
		}
	}

	public static float smoothstart4Bounce(float t) {
		float n1 = 7.5625f;
		float d1 = 1.9112f;

		float extra = 1.5f / d1;

		if (t < 0.603f) {
			return n1 * t * t * t * t;
		} else {
			return n1 * (t - extra) * (t - extra) + 0.75f;
		}
	}

	public static float map0to1Range(float lowerBound, float upperBound, float value) {
		return (value - lowerBound) / (upperBound - lowerBound);
	}

	public static float elasticBounce(float t) {
		float c4 = (2 * (float) Math.PI) / 3;
		if (t <= 0)
			return 0;
		if (t >= 1)
			return 1;
		return (float) (Math.pow(2, -10 * t) * Math.sin((t * 10 - 0.75) * c4) + 1);
	}

	public static float map0to1RangeClamped(float lowerBound, float upperBound, float value) {
		return Maths.clamp(map0to1Range(lowerBound, upperBound, value), 0, 1);
	}

}
