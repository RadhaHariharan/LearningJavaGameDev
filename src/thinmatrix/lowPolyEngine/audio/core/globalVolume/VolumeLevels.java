package thinmatrix.lowPolyEngine.audio.core.globalVolume;

import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;

import java.util.HashMap;
import java.util.Map;

public class VolumeLevels {

	private final Map<VolumeModType, VolumeMod> volumeModulators = new HashMap<>();
	private final Map<AudioType, GlobalVolume> globalVolumes = new HashMap<>();

	public VolumeLevels(VolumeModType[] volumeModTypes){
		for(AudioType type : AudioType.values()){
			globalVolumes.put(type, new GlobalVolume());
		}
		for(VolumeModType type : volumeModTypes){
			registerGlobalVolumeMod(type);
		}
	}
	
	public VolumeMod createVolumeModifier(AudioType... affectedTypes) {
		VolumeMod mod = new VolumeMod();
		for(AudioType affectedType : affectedTypes){
			globalVolumes.get(affectedType).addMod(mod);
		}
		return mod;
	}
	
	public VolumeMod registerGlobalVolumeMod(VolumeModType type){
		VolumeMod mod = createVolumeModifier(type.getAffectedTypes());
		volumeModulators.put(type, mod);
		return mod;
	}

	public VolumeMod getVolumeControl(VolumeModType type){
		return volumeModulators.get(type);
	}

	public GlobalVolume getGlobalVolume(AudioType type){
		return globalVolumes.get(type);
	}

}
