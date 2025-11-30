package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.Track;
import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;
import thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d.Sound2d;

public class TriggerTrack implements Track {

	final int triggerId;
	final Sound2d sound;

	public TriggerTrack(Sound2d sound, int triggerId){
		this.sound = sound;
		this.triggerId = triggerId;
	}

	@Override
	public TrackPlaying play() {
		return new TriggerTrackPlaying(this);
	}
}
