package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.Track;
import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;
import thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d.Sound2d;

public class RandomTrack implements Track {

	final Sound2d sound;
	final float minPause;
	final float maxPause;
	final float minStart;
	final float maxStart;

	public RandomTrack(Sound2d sound, float minPause, float maxPause){
		this.sound = sound;
		this.minPause = minPause;
		this.maxPause = maxPause;
		this.minStart = minPause;
		this.maxStart = maxPause;
	}

	public RandomTrack(Sound2d sound, float minPause, float maxPause, float minStart, float maxStart){
		this.sound = sound;
		this.minPause = minPause;
		this.maxPause = maxPause;
		this.minStart = minStart;
		this.maxStart = maxStart;
	}

	@Override
	public TrackPlaying play() {
		return new RandomTrackPlaying(this);
	}
}
