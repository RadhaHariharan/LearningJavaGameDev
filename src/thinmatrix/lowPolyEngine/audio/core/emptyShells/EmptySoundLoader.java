package thinmatrix.lowPolyEngine.audio.core.emptyShells;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.loading.SoundLoader;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.hashIds.Id;

import java.io.File;

public class EmptySoundLoader extends SoundLoader {

	@Override
	public Sound loadSound(File file) {
		return new Sound(Id.gen(FileUtils.getNameNoExt(file)), null, true, 0, 1, file);
	}

	@Override
	public void cleanUp() {

	}
}
