package thinmatrix.lowPolyEngine.audio.core.globalVolume;

import java.util.HashSet;
import java.util.Set;

public class GlobalVolume {

	private final Set<VolumeMod> mods = new HashSet<>();

	public void addMod(VolumeMod mod){
		mods.add(mod);
	}

	public float getVolume(){
		float total = 1;
		for(VolumeMod mod : mods){
			total *= mod.getVolume();
		}
		return total;
	}

}
