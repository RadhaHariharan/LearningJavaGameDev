package thinmatrix.lowPolyEngine.audio.gameConcepts.sound3d;

import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.PitchProvider;
import thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding.SoundProvider;

public class Sound3d {

	public final float volume;
	public final float range;
	public final SoundProvider soundProvider;
	public final PitchProvider pitchProvider;

	Sound3d(SoundProvider soundProvider, float volume, float range, PitchProvider pitchProvider) {
		this.soundProvider = soundProvider;
		this.volume = volume;
		this.range = range;
		this.pitchProvider = pitchProvider;
	}

}
