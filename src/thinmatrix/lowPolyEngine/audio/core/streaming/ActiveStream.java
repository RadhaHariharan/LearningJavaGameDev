package thinmatrix.lowPolyEngine.audio.core.streaming;

import org.lwjgl.system.MemoryUtil;
import thinmatrix.lowPolyEngine.audio.core.AudioConfigs;
import thinmatrix.lowPolyEngine.audio.core.loading.AudioStream;
import thinmatrix.lowPolyEngine.audio.core.loading.AudioStreamFactory;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlBuffer;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.toolbox.errors.ErrorManager;

import java.nio.ShortBuffer;
import java.util.ArrayDeque;

public class ActiveStream {

	private static final int NUM_BUFFERS = 2;

	private final SoundPlaythrough playthrough;
	private final AudioStream dataStream;
	private final ShortBuffer tempBuffer;

	private final ArrayDeque<AlBuffer> unusedBuffers = new ArrayDeque<>();
	private final ArrayDeque<AlBuffer> queuedBuffers = new ArrayDeque<>();

	private boolean initialBufferPlaying = true;

	private ActiveStream(SoundPlaythrough playthrough, AudioStream dataStream) {
		this.playthrough = playthrough;
		this.dataStream = dataStream;
		dataStream.setSampleIndex(playthrough.sound.samplesRead);
		this.tempBuffer = MemoryUtil.memAllocShort(AudioConfigs.STREAM_BUFFER_TOTAL_SAMPLES);
		initBuffers();
	}

	/**Updates the stream, reusing old buffers and filling them up with new data if necessary.
	 * @return true if the stream is still active.
	 */
	public boolean update(){
		if(playthrough.hasEnded())
			return false;
		removeProcessedBuffers();
		fillUnusedBuffers();
		playthrough.continueStreaming();//in unlikely event buffers weren't filled fast enough
		return true;
	}

	/**
	 * Ends the stream (and the playthrough if not already ended) and closes and deletes stream-related resources.
	 */
	public void delete(){
		try {
			dataStream.close();
		} catch (Exception e) {
			ErrorManager.createErrorLog("Failed to close audio stream: "+playthrough.sound.file.getName(), e);
		}
		MemoryUtil.memFree(tempBuffer);
		for(AlBuffer buffer : unusedBuffers){
			buffer.delete();
		}
		for(AlBuffer buffer : queuedBuffers){
			buffer.delete();
		}
	}

	private void removeProcessedBuffers(){
		int finishedBufferCount = playthrough.getFinishedBuffersCount();
		while(finishedBufferCount > 0){
			playthrough.unqueueFinishedBuffer();
			if(!initialBufferPlaying){
				unusedBuffers.add(queuedBuffers.removeFirst());
			}
			finishedBufferCount--;
			initialBufferPlaying = false;
		}
	}

	/**
	 * Refill and queue any unused buffers as long as there's still data to stream (then check if buffering finished).
	 */
	private void fillUnusedBuffers(){
		if(dataStream.hasReachedEnd())
			return;
		while(!dataStream.hasReachedEnd() && !unusedBuffers.isEmpty()){
			requeueUnusedBuffer();
		}
		if(dataStream.hasReachedEnd()){
			playthrough.setBufferingEnded();
		}
	}

	private void requeueUnusedBuffer(){
		AlBuffer buffer = unusedBuffers.removeFirst();
		fillBufferWithData(buffer);
		queueBuffer(buffer);
	}

	private void fillBufferWithData(AlBuffer buffer){
		dataStream.getData(tempBuffer);
		buffer.storeData(tempBuffer, dataStream.getAlFormat(), dataStream.getSampleRate());
	}

	private void queueBuffer(AlBuffer buffer){
		queuedBuffers.add(buffer);
		playthrough.queueBuffer(buffer);
	}

	private void initBuffers(){
		for(int i=0;i<NUM_BUFFERS;i++){
			unusedBuffers.add(new AlBuffer());
		}
	}

	/**Opens the file data stream and begins the buffering process for a sound playthrough.
	 * @param playthrough The playthrough is assumed to be already playing through the initial buffer.
	 * @return The ActiveStream in charge of updating the playthrough.
	 */
	public static ActiveStream beginBuffering(SoundPlaythrough playthrough){
		AudioStream dataStream = AudioStreamFactory.openStream(playthrough.sound.file);
		return new ActiveStream(playthrough, dataStream);
	}

}
