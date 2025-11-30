package thinmatrix.lowPolyEngine.audio.gameConcepts;

import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.toolbox.errors.ErrorManager;

public class SoundUtil {

	public static Sound get(String soundId){
		try {
			return AudioMaster.instance().res.get(soundId);
		}catch(Exception e){
			ErrorManager.crashWithUserAlert("Sound Not Found", "The sound resource with the ID \"" + soundId + "\" could not be found.", e);
			throw e;
		}
	}

}
