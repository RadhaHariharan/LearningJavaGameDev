package thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d;

import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.PitchProvider;
import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.SoundProvider;

public class Sound2d {

	private final float volume;
	private final AudioType audioType;
	private final SoundProvider soundProvider;
	private final PitchProvider pitchProvider;

	Sound2d(AudioType audioType, SoundProvider soundProvider, float volume, PitchProvider pitchProvider) {
		this.audioType = audioType;
		this.soundProvider = soundProvider;
		this.volume = volume;
		this.pitchProvider = pitchProvider;
	}

	public SoundPlaythrough play(){
		PlayParams params = new PlayParams(audioType);
		params.setVolume(volume);
		params.setPitch(pitchProvider.getPitch());
		return AudioMaster.instance().playSound(soundProvider.getSound(), params);
	}

	//TODO could have a sound2d.play(params) method to change some of the params on a one off basis

}
