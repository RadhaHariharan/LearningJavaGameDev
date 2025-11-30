package thinmatrix.lowPolyEngine.audio.core.sourcePools;

import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlSource;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.toolbox.errors.ErrorManager;

import java.util.ArrayDeque;

public class SourcePool {

	private final AudioType type;
	private final ArrayDeque<AlSource> sources = new ArrayDeque<>();

	public SourcePool(AudioType type) {
		this.type = type;
	}

	public AlSource requestSource() {
		if (sources.isEmpty()) {
			ErrorManager.createErrorLog("No Sources", "Ran out of audio sources for " + type);
			return null;
		}
		return sources.pop();
	}

	public int getNumSources() {
		return sources.size();
	}

	public void releaseSource(AlSource source) {
		sources.add(source);
	}

	public void cleanUp() {
		for (AlSource source : sources) {
			source.delete();
		}
		sources.clear();
	}

	void initNewSource() {
		sources.add(new AlSource());
	}

}
