package thinmatrix.lowPolyEngine.audio.core.globalVolume;

import thinmatrix.toolbox.math3d.Maths;

/**
 * Represents a global volume setting that is applied to multiple audio types. An example would be the music slider in
 * the options menu (applied to music only), or the game sound volume (applied to game related audio types) which would
 * be lowered when in the main menu.
 */
public class VolumeMod {

	private float volume = 1;

	public void setVolume(float volume){
		this.volume = Maths.clamp0to1(volume);
	}

	public float getVolume(){
		return volume;
	}

}
