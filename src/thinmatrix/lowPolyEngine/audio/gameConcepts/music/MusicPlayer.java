package thinmatrix.lowPolyEngine.audio.gameConcepts.music;

import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;

import java.util.List;

public class MusicPlayer {

	private final List<MusicTrack> allMusic;
	private int nextTrackIndex = 0;

	private SoundPlaythrough currentTrackPlaythrough;

	private boolean started = false;

	public MusicPlayer(List<MusicTrack> allMusic){
		this.allMusic = allMusic;
	}

	public void start(){
		this.started = true;
	}

	public void update(){
		if(!started)
			return; // Don't update if not started
		if(currentTrackPlaythrough == null || currentTrackPlaythrough.hasEnded()){
			MusicTrack track = getNextTrack();
			this.currentTrackPlaythrough = playTrack(track);
		}
	}

	private MusicTrack getNextTrack(){
		MusicTrack track = allMusic.get(nextTrackIndex++);
		nextTrackIndex %= allMusic.size();
		return track;
	}

	private SoundPlaythrough playTrack(MusicTrack track){
		PlayParams params = new PlayParams(AudioType.MUSIC).setVolume(track.volume);
		return AudioMaster.instance().playSound(track.sound, params);
	}
}
