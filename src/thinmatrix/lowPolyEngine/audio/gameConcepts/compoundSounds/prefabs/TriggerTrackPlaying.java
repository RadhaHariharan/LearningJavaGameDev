package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;

public class TriggerTrackPlaying  implements TrackPlaying {

	private final TriggerTrack info;

	TriggerTrackPlaying(TriggerTrack info){
		this.info = info;
	}

	@Override
	public void start() {

	}

	@Override
	public void cancel() {

	}

	@Override
	public void complete() {

	}

	@Override
	public void update(float delta) {

	}

	@Override
	public void trigger(int id) {
		if(id == info.triggerId){
			info.sound.play();
		}
	}
}
