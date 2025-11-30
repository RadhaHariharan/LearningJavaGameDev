package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.prefabs;

import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds.TrackPlaying;

public class LoopTrackPlaying implements TrackPlaying {

	private final LoopTrack info;

	private SoundPlaythrough playthrough;

	private boolean ended = false;

	public LoopTrackPlaying(LoopTrack info) {
		this.info = info;
	}

	@Override
	public void start() {
		this.playthrough = info.sound.play();
	}

	@Override
	public void cancel() {
		this.ended = true;
		playthrough.volume.fadeOut(info.fadeTime);
	}

	@Override
	public void complete() {
		cancel();
	}

	@Override
	public void update(float delta) {
		if(ended || !playthrough.hasEnded()){
			return;
		}
		this.playthrough = info.sound.play();
	}

	@Override
	public void trigger(int id) {

	}
}
