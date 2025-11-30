package thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.gameConcepts.SoundUtil;

public abstract class SoundBuilder<T> {

	public abstract T build();

	private static final PitchProvider DEFAULT_PITCH_PROVIDER = new SimplePitchProvider(1);

	protected final AudioType type;
	protected final SoundProvider soundProvider;
	protected PitchProvider pitchProvider = DEFAULT_PITCH_PROVIDER;
	protected float volume = 1;

	protected SoundBuilder(AudioType type, Sound... sounds){
		this.type = type;
		if(sounds.length > 1) {
			this.soundProvider = new RandSoundProvider(sounds);
		}else{
			this.soundProvider = new SingleSoundProvider(sounds[0]);
		}
	}

	public SoundBuilder<T> withVolume(float volume){
		this.volume = volume;
		return this;
	}

	public SoundBuilder<T> withPitch(float pitch){
		this.pitchProvider = new SimplePitchProvider(pitch);
		return this;
	}

	public SoundBuilder<T> randomPitch(float average, float variance){
		this.pitchProvider = new VaryingPitchProvider(average, variance);
		return this;
	}

	public SoundBuilder<T> randomPitch(float variance){
		return randomPitch(1, variance);
	}

	protected static Sound[] getSounds(String[] soundIds){
		Sound[] sounds = new Sound[soundIds.length];
		for(int i = 0; i < soundIds.length; i++){
			sounds[i] = SoundUtil.get(soundIds[i]);
		}
		return sounds;
	}

}
