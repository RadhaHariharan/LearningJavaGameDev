package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.Track;
import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;
import thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d.Sound2d;

public class LoopTrack implements Track {

	final Sound2d sound;
	final float fadeTime;

	public LoopTrack(Sound2d sound, float fadeTime){
		this.sound = sound;
		this.fadeTime = fadeTime;
	}

	@Override
	public TrackPlaying play() {
		return new LoopTrackPlaying(this);
	}
}
