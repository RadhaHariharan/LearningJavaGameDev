package thinmatrix.lowPolyEngine.audio.core.loading;

import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.SoundRepository;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.hashIds.HashRegistry;

import java.io.File;

public class SoundRepositoryLoader {

	private final SoundLoader loader;

	public SoundRepositoryLoader(SoundLoader loader) {
		this.loader = loader;
	}

	public SoundRepository load(File[] folder){
		HashRegistry<Sound> sounds = new HashRegistry<>();
		for (File file : folder) {
			loadSoundFolder(file, sounds);
		}
		return new SoundRepository(sounds);
	}

	private void loadSoundFolder(File folder, HashRegistry<Sound> sounds){
		if(!folder.exists()){
			ErrorManager.createErrorLog("Sound File Error", folder.getPath() + " is not a valid folder (trying to load sounds).");
			return;
		}
		for(File file : folder.listFiles()){
			if(file.isDirectory()){
				loadSoundFolder(file, sounds);
			}else{
				try {
					sounds.register(loader.loadSound(file));
				}catch(Exception e){
					ErrorManager.createErrorLog("Loading Sound Failed", "Failed to load sound file: " + file.getPath(), e);
				}
			}
		}
	}

}
