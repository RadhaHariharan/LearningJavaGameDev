package thinmatrix.lowPolyEngine.audio.core.loading;

import org.lwjgl.system.MemoryUtil;
import thinmatrix.lowPolyEngine.audio.core.AudioConfigs;
import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlBuffer;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.hashIds.Id;

import java.io.File;
import java.nio.ShortBuffer;
import java.util.HashSet;
import java.util.Set;

public class SoundLoader {

	private final ShortBuffer streamSoundBuffer;
	private final ShortBuffer shortSoundBuffer;
	private final Set<AlBuffer> buffers = new HashSet<>();

	public SoundLoader(){
		this.shortSoundBuffer = MemoryUtil.memAllocShort(AudioConfigs.SMALL_AUDIO_TOTAL_SAMPLES);
		this.streamSoundBuffer = MemoryUtil.memAllocShort(AudioConfigs.STREAM_BUFFER_TOTAL_SAMPLES);
	}

	public Sound loadSound(File file) throws Exception{
		try(AudioStream stream = AudioStreamFactory.openStream(file)) {
			boolean needsStreaming = stream.getTotalSampleSize() > AudioConfigs.SMALL_AUDIO_TOTAL_SAMPLES;
			ShortBuffer dataBuffer = needsStreaming ? streamSoundBuffer : shortSoundBuffer;
			int samplesRead = stream.getData(dataBuffer);
			AlBuffer buffer = new AlBuffer();
			buffers.add(buffer);
			buffer.storeData(dataBuffer, stream.getAlFormat(), stream.getSampleRate());
			return new Sound(Id.gen(FileUtils.getNameNoExt(file)), buffer, stream.hasReachedEnd(), samplesRead, stream.getChannelCount(), file);
		}
	}

	public void cleanUp(){
		MemoryUtil.memFree(streamSoundBuffer);
		MemoryUtil.memFree(shortSoundBuffer);
		for(AlBuffer buffer : buffers){
			buffer.delete();
		}
	}

}
