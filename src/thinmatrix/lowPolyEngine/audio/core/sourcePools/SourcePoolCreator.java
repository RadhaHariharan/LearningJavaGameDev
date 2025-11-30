package thinmatrix.lowPolyEngine.audio.core.sourcePools;

import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.toolbox.errors.ErrorManager;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Fills the source pools in such a way that no pool would be left with 0 sources if there are fewer sources supported than expected.
 */
public class SourcePoolCreator {

	public static Map<AudioType, SourcePool> create(){
		Map<AudioType, Integer> requiredSources = new HashMap<>();
		Map<AudioType, SourcePool> sourcePools = new HashMap<>();
		for(AudioType type : AudioType.values()){
			sourcePools.put(type, new SourcePool(type));
			requiredSources.put(type, type.getMaxSources());
		}
		boolean distributing = true;
		while(distributing){
			distributing = distributeSources(requiredSources, sourcePools);
		}
		return sourcePools;
	}

	private static boolean distributeSources(Map<AudioType, Integer> requiredSources, Map<AudioType, SourcePool> sourcePools){
		Iterator<Entry<AudioType, Integer>> iterator = requiredSources.entrySet().iterator();
		while(iterator.hasNext()){
			Entry<AudioType, Integer> entry = iterator.next();
			AudioType type = entry.getKey();
			int required = entry.getValue();
			SourcePool pool = sourcePools.get(type);
			try{
				pool.initNewSource();
			}catch(Exception e){
				ErrorManager.createErrorLog("Source Pool Error", "Couldn't create desired number of audio sources!", e);
				return false;
			}
			if(required == 1){
				iterator.remove();
			}else{
				requiredSources.put(type, required-1);
			}
		}
		return !requiredSources.isEmpty();
	}

}
