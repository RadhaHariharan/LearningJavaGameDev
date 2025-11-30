package thinmatrix.lowPolyEngine.audio.core.loading;

import java.nio.ShortBuffer;

public interface AudioStream extends AutoCloseable {

	/**Sets the current index from where this stream should be read next time.
	 * @param startSampleIndex The index of the sample (per channel) to start from.
	 */
	void setSampleIndex(int startSampleIndex);

	/**
	 * Loads the next part of the audio data into the provided buffer. The stream
	 * will attempt to fill the buffer, but may not if there are not enough samples
	 * remaining to be read. The buffer provided is cleared before use, and returned ready to be read (position at 0, limit at end of data).
	 * 
	 * @param audioData The buffer to be filled with data from the stream.
	 * @return The number of samples (per channel) that were stored.
	 */
	int getData(ShortBuffer audioData);

	/**
	 * @return true if the stream has reached the end of the audio data.
	 */
	boolean hasReachedEnd();

	/**
	 * @return The total number of samples for this track - i.e. the number of
	 *         shorts of data needed to represent this entire track.
	 */
	int getTotalSampleSize();

	int getChannelCount();

	int getAlFormat();

	int getSampleRate();

}
