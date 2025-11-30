package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds;

public interface TrackPlaying {

	void start();

	void cancel();

	void complete();

	void update(float delta);

	void trigger(int id);

}
