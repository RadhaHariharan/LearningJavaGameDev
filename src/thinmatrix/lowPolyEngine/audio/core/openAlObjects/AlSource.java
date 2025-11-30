package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.openal.AL10;
import org.lwjgl.util.vector.Vector3f;

public class AlSource {

	private final int sourceId;

	public AlSource() {
		this.sourceId = createSource();
	}

	public void play(AlBuffer buffer) {
		AL10.alSourcei(sourceId, AL10.AL_BUFFER, buffer.id);
		AL10.alSourcePlay(sourceId);
	}

	public void playQueuedBuffers() {
		AL10.alSourcePlay(sourceId);
	}

	public void setVolume(float volume) {
		AL10.alSourcef(sourceId, AL10.AL_GAIN, volume);
	}

	public void setUndiminishing(boolean undiminishing) {
		AL10.alSourcei(sourceId, AL10.AL_SOURCE_RELATIVE,undiminishing ? AL10.AL_TRUE : AL10.AL_FALSE);
	}

	public void queue(AlBuffer buffer) {
		AL10.alSourceQueueBuffers(sourceId, buffer.id);
	}

	public void setPosition(Vector3f position) {
		AL10.alSource3f(sourceId, AL10.AL_POSITION, position.x, position.y, position.z);
	}

	public void setPitch(float pitch) {
		AL10.alSourcef(sourceId, AL10.AL_PITCH, pitch);
	}

	public void setRange(float radius) {
		AL10.alSourcef(sourceId, AL10.AL_ROLLOFF_FACTOR, 1);
		AL10.alSourcef(sourceId, AL10.AL_REFERENCE_DISTANCE, 0);
		AL10.alSourcef(sourceId, AL10.AL_MAX_DISTANCE, radius);
	}

	public void setRanges(float primaryRadius, float secondaryRadius) {
		AL10.alSourcef(sourceId, AL10.AL_ROLLOFF_FACTOR, 1);
		AL10.alSourcef(sourceId, AL10.AL_REFERENCE_DISTANCE, primaryRadius);
		AL10.alSourcef(sourceId, AL10.AL_MAX_DISTANCE, secondaryRadius);
	}

	public boolean isPlaying() {
		return AL10.alGetSourcei(sourceId, AL10.AL_SOURCE_STATE) == AL10.AL_PLAYING;
	}

	/**
	 * Stops the source from playing and removes any connection with buffers. The source is free to be used again after calling this.
	 */
	public void end() {
		if (isPlaying()) {
			AL10.alSourceStop(sourceId);
		}
		AL10.alSourcei(sourceId, AL10.AL_BUFFER, AL10.AL_NONE);
		while (getFinishedBuffersCount() > 0) {
			unqueueFinishedBuffer();
		}
	}

	/**
	 * Removes the top buffer that has already been played from the queue (for use when streaming).
	 */
	public void unqueueFinishedBuffer() {
		AL10.alSourceUnqueueBuffers(sourceId);
	}

	/**When queuing buffers, this method returns the number of buffers that have finished playing.
	 * @return The number of buffers that have finished playing.
	 */
	public int getFinishedBuffersCount() {
		return AL10.alGetSourcei(sourceId, AL10.AL_BUFFERS_PROCESSED);
	}

	public void delete() {
		AL10.alDeleteSources(sourceId);
		AlError.softCheck("Problem deleting AL source.");
	}

	private static int createSource() {
		int sourceID = AL10.alGenSources();
		AlError.check("Problem creating AL source.");
		return sourceID;
	}

}
