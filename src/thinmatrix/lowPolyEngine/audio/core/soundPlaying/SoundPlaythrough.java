package thinmatrix.lowPolyEngine.audio.core.soundPlaying;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.Sound;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.GlobalVolume;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlBuffer;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlSource;
import thinmatrix.lowPolyEngine.audio.core.sourcePools.SourcePool;

/**
 * Represents a single instance of a sound being played. Provides methods to control the playback of the sound.
 */
public class SoundPlaythrough {

	public final Sound sound;
	private final AlSource source;
	private final SourcePool sourcePool;//the pool from which the source for this playthrough came
	public final VolumeControl volume;
	private final Object scene;//can be null
	private boolean ended = false;
	private boolean buffering = false;//if there is still data to be loaded from the sound file (only if streaming)

	public SoundPlaythrough(Sound sound, AlSource source, Object scene, SourcePool sourcePool, GlobalVolume globalVolume) {
		this.sound = sound;
		this.source = source;
		this.scene = scene;
		this.sourcePool = sourcePool;
		this.volume = new VolumeControl(source, globalVolume);
		if(source == null) {
			this.ended = true;
		}
	}

	/**
	 * @return true if the playthrough has ended. That means the source relating to this playthrough has been ended and
	 * is no longer in use.
	 */
	public boolean hasEnded() {
		return ended;
	}

	public boolean update(float delta) {
		if (ended)
			return false;
		volume.update(delta);
		if ((!source.isPlaying() && !buffering) || volume.hasFadedOut() || isWrongScene()) {
			end();
		}
		return !ended;
	}

	private boolean isWrongScene(){
		if(this.scene == null)
			return false;
		return this.scene != AudioMaster.instance().getCurrentScene();
	}

	public synchronized void end() {
		if (ended)
			return;
		source.end();
		sourcePool.releaseSource(source);
		this.ended = true;
	}

	public synchronized void queueBuffer(AlBuffer buffer) {
		if (ended)
			return;
		source.queue(buffer);
	}

	public synchronized int getFinishedBuffersCount() {
		if (ended)
			return 0;
		return source.getFinishedBuffersCount();
	}

	public synchronized void unqueueFinishedBuffer() {
		if (ended)
			return;
		source.unqueueFinishedBuffer();
	}

	public synchronized void startPlaying() {
		if (ended)
			return;
		source.play(sound.buffer);
	}

	public synchronized void startBufferingProcess() {
		if (ended)
			return;
		this.buffering = true;
		source.queue(sound.buffer);
		source.playQueuedBuffers();
	}

	/**
	 * Indicate that no further buffer data needs to be queued because the end of the sound file has been reached. However,
	 * this does not mean that the sound has finished playing - just that it is fully loaded.
	 */
	public void setBufferingEnded() {
		this.buffering = false;
	}

	public synchronized void continueStreaming() {
		if (ended)
			return;
		if(!source.isPlaying()) {
			source.playQueuedBuffers();
		}
	}

	//************params**************

	public synchronized void setPitch(float pitch) {
		if (ended)
			return;
		source.setPitch(pitch);
	}

	public synchronized void setPosition(Vector3f position) {
		if (ended)
			return;
		source.setPosition(position);
	}

	public synchronized void setUndiminishing(boolean undiminishing){
		if (ended)
			return;
		source.setUndiminishing(undiminishing);
	}

	public synchronized void setRange(float range) {
		if (ended)
			return;
		source.setRange(range);
	}

	public synchronized void setRanges(float fullVolumeRange, float totalRange) {
		if (ended)
			return;
		source.setRanges(fullVolumeRange, totalRange);
	}

}
