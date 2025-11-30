package thinmatrix.lowPolyEngine.audio.gameConcepts.sound3d;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.SoundBuilder;

public class Sound3dBuilder extends SoundBuilder<Sound3d> {

	private final float range;

	Sound3dBuilder(Sound[] sounds, float range){
		super(AudioType.ENTITY, sounds);
		this.range = range;
		for(Sound sound : sounds){
			if(!sound.isMono())
				throw new IllegalArgumentException("3D sound effects must be mono: "+sound.id);
		}
	}

	@Override
	public Sound3d build() {
		return new Sound3d(soundProvider, volume, range, pitchProvider);
	}

	public static Sound3dBuilder newEffect(float range, String... soundIds){
		Sound[] sounds = SoundBuilder.getSounds(soundIds);
		return new Sound3dBuilder(sounds, range);
	}

	public static Sound3dBuilder newEffect(float range, Sound... sounds){
		return new Sound3dBuilder(sounds, range);
	}

}
