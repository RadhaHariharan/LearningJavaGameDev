package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;

public class EndingTrackPlaying implements TrackPlaying {

	private final EndingTrack info;

	public EndingTrackPlaying(EndingTrack info){
		this.info = info;
	}

	@Override
	public void start() {

	}

	@Override
	public void cancel() {
		if (info.playOnCancel) {
			info.sound.play();
		}
	}

	@Override
	public void complete() {
		info.sound.play();
	}

	@Override
	public void update(float delta) {

	}

	@Override
	public void trigger(int id) {

	}
}
