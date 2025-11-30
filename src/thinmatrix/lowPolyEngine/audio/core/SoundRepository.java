package thinmatrix.lowPolyEngine.audio.core;

import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.Id;

public class SoundRepository {

	private final HashRegistry<Sound> sounds;

	public SoundRepository(HashRegistry<Sound> sounds) {
		this.sounds = sounds;
	}

	public Sound get(String stringId){
		Id id = Id.gen(stringId);
		return get(id);
	}

	public Sound get(Id id){
		Sound sound = sounds.get(id);
		if(sound == null)
			throw new ProgramError("No sound with the ID " + id + " was found in the sound repository.");
		return sound;
	}

}
