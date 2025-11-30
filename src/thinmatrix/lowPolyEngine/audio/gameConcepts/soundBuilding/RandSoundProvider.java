package thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.toolbox.math3d.Maths;

public class RandSoundProvider implements SoundProvider{

	private final Sound[] sounds;

	private int previousIndex = -1;

	RandSoundProvider(Sound[] sounds) {
		this.sounds = sounds;
		if(sounds.length <= 1)
			throw new IllegalArgumentException("RandSoundProvider requires at least 2 sounds");
	}

	@Override
	public Sound getSound() {
		int soundIndex = Maths.RAND.randInt(sounds.length);
		if(soundIndex == previousIndex){//avoids playing same sound twice in a row
			soundIndex += Maths.RAND.randIntBetween(1, sounds.length - 1);
			soundIndex %= sounds.length;
		}
		this.previousIndex = soundIndex;
		return sounds[soundIndex];
	}
}
