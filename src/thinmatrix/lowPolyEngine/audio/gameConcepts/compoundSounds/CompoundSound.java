package thinmatrix.lowPolyEngine.audio.gameConcepts.compoundSounds;

public class CompoundSound {

	private final Track[] tracks;

	public CompoundSound(Track... tracks){
		this.tracks = tracks;
	}

	public CompoundSoundPlaying play(){
		TrackPlaying[] playingTracks = new TrackPlaying[tracks.length];
		for(int i=0;i<tracks.length;i++){
			playingTracks[i] = tracks[i].play();
		}
		CompoundSoundPlaying playingSound = new CompoundSoundPlaying(playingTracks);
		playingSound.start();
		return playingSound;
	}

}
