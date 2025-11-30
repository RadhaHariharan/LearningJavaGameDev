package thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding;

import thinmatrix.lowPolyEngine.audio.core.Sound;

public class SingleSoundProvider implements SoundProvider{

	private final Sound sound;

	SingleSoundProvider(Sound sound) {
		this.sound = sound;
	}

	@Override
	public Sound getSound() {
		return sound;
	}

}
