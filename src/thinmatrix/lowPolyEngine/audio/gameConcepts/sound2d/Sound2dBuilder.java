package thinmatrix.lowPolyEngine.audio.gameConcepts.sound2d;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.SoundBuilder;

public class Sound2dBuilder extends SoundBuilder<Sound2d> {

	Sound2dBuilder(AudioType type, Sound... sounds){
		super(type, sounds);
	}

	public Sound2d build(){
		return new Sound2d(type, soundProvider, volume, pitchProvider);
	}

	public static Sound2dBuilder gameEffect(String... soundIds){
		Sound[] sounds = SoundBuilder.getSounds(soundIds);
		return new Sound2dBuilder(AudioType.GAMEPLAY, sounds);
	}

	public static Sound2dBuilder gameEffect(Sound... sounds){
		return new Sound2dBuilder(AudioType.GAMEPLAY, sounds);
	}

	public static Sound2dBuilder uiEffect(String... soundIds){
		Sound[] sounds = SoundBuilder.getSounds(soundIds);
		return new Sound2dBuilder(AudioType.UI, sounds);
	}

	public static Sound2dBuilder uiEffect(Sound... sounds){
		return new Sound2dBuilder(AudioType.UI, sounds);
	}

}
