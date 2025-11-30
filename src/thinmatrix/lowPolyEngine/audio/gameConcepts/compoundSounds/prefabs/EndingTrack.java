package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.Track;
import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;
import thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d.Sound2d;

public class EndingTrack implements Track {

	final Sound2d sound;
	final boolean playOnCancel;

	public EndingTrack(Sound2d sound, boolean playOnCancel){
		this.sound = sound;
		this.playOnCancel = playOnCancel;
	}


	@Override
	public TrackPlaying play() {
		return new EndingTrackPlaying(this);
	}
}
