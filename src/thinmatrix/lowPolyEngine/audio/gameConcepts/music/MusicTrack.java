package thinmatrix.lowPolyEngine.audio.gameConcepts.music;

import thinmatrix.lowPolyEngine.audio.core.Sound;

public class MusicTrack {

	final Sound sound;
	final float volume;

	public MusicTrack(Sound sound) {
		this.sound = sound;
		this.volume = 1;
	}

	public MusicTrack(Sound sound, float volume) {
		this.sound = sound;
		this.volume = volume;
	}


}
