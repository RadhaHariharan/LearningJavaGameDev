package thinmatrix.lowPolyEngine.guis.utils;

import thinmatrix.lowPolyEngine.guis.transitions.EffectBlueprint;
import thinmatrix.lowPolyEngine.guis.transitions.ValueType;
import thinmatrix.lowPolyEngine.guis.transitions.blueprints.BounceDriverBlueprint;
import thinmatrix.lowPolyEngine.guis.transitions.blueprints.WaveDriverBlueprint;

public class Effects {

	private static final float DEFAULT_PULSE_DURATION = 0.2f;

	public static final EffectBlueprint PULSE = pulse(1.15f);
	public static final EffectBlueprint SMALLER_PULSE = pulse(0.85f);
	
	public static EffectBlueprint alphaFlashing(float minAlpha, float waveDuration) {
		EffectBlueprint effect = new EffectBlueprint();
		effect.add(ValueType.ALPHA, new WaveDriverBlueprint(minAlpha, waveDuration));
		return effect;
	}


	/**Wobble the component back and forth (like a sine wave) on the x axis.
	 * @param amount The amount the component should move (relative value based on this component's width).
	 * @param period Period of the wave effect in seconds
	 * @return the effect blueprint
	 */
	public static EffectBlueprint wobbleX(float amount, float period){
		EffectBlueprint effect = new EffectBlueprint();
		effect.add(ValueType.X_POS, new WaveDriverBlueprint(amount, period));
		return effect;
	}

	/**The scale of the component grows and shrinks continuously until the effect is stopped. It will change it's scale between 1 and maxSize (relative to original size).
	 * @param maxSize The maximum size the component should grow to (relative to original size).
	 * @param duration Period of the wave effect in seconds
	 * @return the effect blueprint.
	 */
	public static EffectBlueprint waveScale(float maxSize, float duration){
		EffectBlueprint effect = new EffectBlueprint();
		float maxOffset = 0.5f * (1f - maxSize);
		WaveDriverBlueprint wave = new WaveDriverBlueprint(maxSize, duration);
		WaveDriverBlueprint posWave = new WaveDriverBlueprint(maxOffset, duration);
		effect.add(ValueType.WIDTH, wave);
		effect.add(ValueType.HEIGHT, wave);
		effect.add(ValueType.X_POS, posWave);
		effect.add(ValueType.Y_POS, posWave);
		return effect;
	}
	
	public static EffectBlueprint pulse(float maxSize) {
		EffectBlueprint effect = new EffectBlueprint();
		float maxOffset = 0.5f * (1f - maxSize);
		float duration = DEFAULT_PULSE_DURATION;
		BounceDriverBlueprint bounce = new BounceDriverBlueprint(maxSize, duration, 0);
		BounceDriverBlueprint posBounce = new BounceDriverBlueprint(maxOffset, duration, 0);
		effect.add(ValueType.WIDTH, bounce);
		effect.add(ValueType.HEIGHT, bounce);
		effect.add(ValueType.X_POS, posBounce);
		effect.add(ValueType.Y_POS, posBounce);
		return effect;
	}

	/**The size of the component pulses once.
	 * @param maxSize The relative size at the height of the pulse (relative to component's original size). Can also be smaller than 1 to make the component shrink during the pulse.
	 * @param duration The duration of the entire pulse in seconds.
	 * @return The effect blueprint
	 */
	public static EffectBlueprint pulse(float maxSize, float duration) {
		EffectBlueprint effect = new EffectBlueprint();
		float maxOffset = 0.5f * (1f - maxSize);
		BounceDriverBlueprint bounce = new BounceDriverBlueprint(maxSize, duration, 0);
		BounceDriverBlueprint posBounce = new BounceDriverBlueprint(maxOffset, duration, 0);
		effect.add(ValueType.WIDTH, bounce);
		effect.add(ValueType.HEIGHT, bounce);
		effect.add(ValueType.X_POS, posBounce);
		effect.add(ValueType.Y_POS, posBounce);
		return effect;
	}

}
