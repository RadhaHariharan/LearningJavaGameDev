package thinmatrix.lowPolyEngine.audio.gameConcepts.misc;

import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeMod;
import thinmatrix.toolbox.math3d.Maths;

/**
 * Controls the volume of a set of sound types. Can fades the sounds in or out.
 *
 */
public class AudioFader {
	
	private static final float FADE_DURATION = 1;
	
	private final VolumeMod gameSoundsVolume;
	
	private boolean soundsOn;
	private final float fadeChangeSpeed;
	
	public AudioFader(VolumeMod gameSoundsVolume, boolean startOn) {
		this(gameSoundsVolume, startOn, FADE_DURATION);
	}

	public AudioFader(VolumeMod gameSoundsVolume, boolean startOn, float duration) {
		this.gameSoundsVolume = gameSoundsVolume;
		this.soundsOn = startOn;
		gameSoundsVolume.setVolume(soundsOn ? 1 : 0);
		this.fadeChangeSpeed = 1f/duration;
	}
	
	public void update(float delta) {
		float currentVolume = gameSoundsVolume.getVolume();
		if(soundsOn) {
			currentVolume += fadeChangeSpeed * delta;
		}else {
			currentVolume -= fadeChangeSpeed * delta;
		}
		currentVolume = Maths.clamp0to1(currentVolume);
		gameSoundsVolume.setVolume(currentVolume);
	}
	
	/**Causes the game sounds to fade in or out.
	 * @param fadeIn Whether the sounds should fade in or not (false to fade out).
	 */
	public void fadeSounds(boolean fadeIn) {
		this.soundsOn = fadeIn;
	}


}
