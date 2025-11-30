package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds;

public class CompoundSoundPlaying {

	private final TrackPlaying[] tracks;

	CompoundSoundPlaying(TrackPlaying[] tracks){
		this.tracks = tracks;
	}

	public void update(float delta){
		for(TrackPlaying track : tracks){
			track.update(delta);
		}
	}

	/**
	 * Starts playing the compound sound effect.
	 */
	void start(){
		for(TrackPlaying track : tracks){
			track.start();
		}
	}

	public void trigger(int id){
		for(TrackPlaying track : tracks){
			track.trigger(id);
		}
	}

	/**
	 * When the action is successfully completed - ends the compound sound effect.
	 */
	public void complete(){
		for(TrackPlaying track : tracks){
			track.complete();
		}
	}

	/**
	 * When the action is cancelled before completion - ends the compound sound effect.
	 */
	public void cancel(){
		for(TrackPlaying track : tracks){
			track.cancel();
		}
	}



}
