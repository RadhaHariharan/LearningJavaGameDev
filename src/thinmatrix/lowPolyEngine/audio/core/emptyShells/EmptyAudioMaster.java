package thinmatrix.lowPolyEngine.audio.core.emptyShells;

import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.SoundRepository;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeLevels;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeModType;
import thinmatrix.lowPolyEngine.audio.core.loading.SoundLoader;
import thinmatrix.lowPolyEngine.audio.core.loading.SoundRepositoryLoader;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlListenerManager;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;

import java.io.File;

public class EmptyAudioMaster extends AudioMaster {

	public EmptyAudioMaster(VolumeLevels volumeLevels, SoundLoader loader, AlListenerManager listenerManager, SoundRepository sounds) {
		super(null, volumeLevels, loader, null, null, listenerManager, sounds);
	}

	@Override
	public void update(float delta) {

	}

	@Override
	public void cleanUp() {

	}

	@Override
	public SoundPlaythrough playSound(Sound sound, PlayParams params) {
		return new EmptyPlaythrough(sound, null, null, super.volumeLevels.getGlobalVolume(params.type));
	}

	public static AudioMaster init(VolumeModType[] volumeModTypes, File[] soundFolders){
		EmptySoundLoader loader = new EmptySoundLoader();
		SoundRepository sounds = new SoundRepositoryLoader(loader).load(soundFolders);
		return new EmptyAudioMaster(new VolumeLevels(volumeModTypes), loader, new EmptyListenerManager(), sounds);
	}
}
