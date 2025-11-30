package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;
import thinmatrix.toolbox.math3d.Maths;

public class RandomTrackPlaying implements TrackPlaying {

	private final RandomTrack info;

	private float timeUntilNextSound;

	private boolean ended = false;

	public RandomTrackPlaying(RandomTrack info){
		this.info = info;
	}

	@Override
	public void start() {
		this.timeUntilNextSound = Maths.RAND.randFloatBetween(info.minStart, info.maxStart);
	}

	@Override
	public void cancel() {
		this.ended = true;
	}

	@Override
	public void complete() {
		this.ended = true;
	}

	@Override
	public void update(float delta) {
		if(ended){
			return;
		}
		timeUntilNextSound -= delta;
		if(timeUntilNextSound <= 0){
			info.sound.play();
			this.timeUntilNextSound = Maths.RAND.randFloatBetween(info.minPause, info.maxPause);
		}
	}

	@Override
	public void trigger(int id) {

	}

}
