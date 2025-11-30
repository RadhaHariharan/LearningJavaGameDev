package thinmatrix.lowPolyEngine.audio.core;

import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlBuffer;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

import java.io.File;

public class Sound implements Registrable {

	public final Id id;
	public final AlBuffer buffer;
	public final boolean fullyLoaded;
	public final int samplesRead;//per channel
	public final File file;
	public final int channels;

	public Sound(Id id, AlBuffer buffer, boolean fullyLoaded, int samplesRead, int channels, File file) {
		this.id = id;
		this.buffer = buffer;
		this.fullyLoaded = fullyLoaded;
		this.samplesRead = samplesRead;
		this.channels = channels;
		this.file = file;
	}

	@Override
	public Id getId() {
		return id;
	}

	public boolean isMono(){
		return channels == 1;
	}

}
