package thinmatrix.lowPolyEngine.engineMain.master;

import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeModType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;

public enum EngineVolumeControls implements VolumeModType {

	GLOBAL(AudioType.values());

	private final AudioType[] affectedTypes;

	EngineVolumeControls(AudioType... affectedTypes) {
		this.affectedTypes = affectedTypes;
	}

	@Override
	public AudioType[] getAffectedTypes() {
		return affectedTypes;
	}
}
