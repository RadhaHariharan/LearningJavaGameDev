package thinmatrix.lowPolyEngine.audio.core.loading;

import org.lwjgl.openal.AL10;
import org.lwjgl.stb.STBVorbis;
import org.lwjgl.stb.STBVorbisInfo;
import thinmatrix.toolbox.errors.ProgramError;

import java.io.File;
import java.nio.ShortBuffer;

/**
 * The OggStream is used for obtaining audio sample data (in the form of a shorts, one per sample) from an ogg file.
 *
 */
public class OggStream implements AudioStream{
	
	private final long vorbisDecoder;
	
	private final int alFormat;
	private final int sampleRate;
	private final int channels;
	private final int lengthInSamples;//per channel
	
	private int sampleIndex = 0;//next sample to read
	
	private OggStream(long vorbisDecoder, int channels, int alFormat, int sampleRate, int lengthInSamples) {
		this.vorbisDecoder = vorbisDecoder;
		this.alFormat = alFormat;
		this.sampleRate = sampleRate;
		this.channels = channels;
		this.lengthInSamples = lengthInSamples;
	}

	@Override
	public void setSampleIndex(int startSampleIndex) {
		STBVorbis.stb_vorbis_seek(vorbisDecoder, startSampleIndex);
		this.sampleIndex = startSampleIndex;
	}

	@Override
	public int getData(ShortBuffer audioData) {
		audioData.clear();
		int samplesStored = STBVorbis.stb_vorbis_get_samples_short_interleaved(vorbisDecoder, channels, audioData);
		//TODO I've seen this done in a loop, keep calling until the buffer is filled or it returns 0 samples
		this.sampleIndex += samplesStored;
		audioData.limit(samplesStored * channels);
		return samplesStored;
	}

	@Override
	public int getAlFormat() {
		return alFormat;
	}

	@Override
	public int getSampleRate() {
		return sampleRate;
	}

	@Override
	public int getTotalSampleSize() {
		return lengthInSamples * channels;
	}

	@Override
	public int getChannelCount() {
		return channels;
	}

	@Override
	public boolean hasReachedEnd() {
		return sampleIndex >= lengthInSamples;
	}
	
	@Override
	public void close() {
		STBVorbis.stb_vorbis_close(vorbisDecoder);
	}
	
	public static OggStream open(File file){
		int[] errorCheck = new int[1];
		long vorbisDecoder = STBVorbis.stb_vorbis_open_filename(file.getPath(), errorCheck, null);
		if(errorCheck[0] != STBVorbis.VORBIS__no_error)
			throw new ProgramError("Error opening vorbis decoder for file: " + file.getPath()+" - Error ID: "+errorCheck[0]);
		STBVorbisInfo infoObject = STBVorbisInfo.malloc();
		STBVorbis.stb_vorbis_get_info(vorbisDecoder, infoObject);
		int channels = infoObject.channels();
		int sampleRate = infoObject.sample_rate();
		int lengthSamples = STBVorbis.stb_vorbis_stream_length_in_samples(vorbisDecoder);
		int alFormat = (channels == 1) ? AL10.AL_FORMAT_MONO16 : AL10.AL_FORMAT_STEREO16;
		infoObject.free();
		return new OggStream(vorbisDecoder, channels, alFormat, sampleRate, lengthSamples);
	}

}
