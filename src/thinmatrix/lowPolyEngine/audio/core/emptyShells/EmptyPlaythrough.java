package thinmatrix.lowPolyEngine.audio.core.emptyShells;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.GlobalVolume;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlSource;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.lowPolyEngine.audio.core.sourcePools.SourcePool;

public class EmptyPlaythrough extends SoundPlaythrough {

	public EmptyPlaythrough(Sound sound, AlSource source, SourcePool sourcePool, GlobalVolume masterVolume) {
		super(sound, source, null, sourcePool, masterVolume);
	}

	@Override
	public boolean hasEnded() {
		return true;
	}

	//all the other methods in SoundPlaythrough check whether the playthrough has ended before doing anything, so we don't need to override them

}
