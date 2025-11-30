package thinmatrix.lowPolyEngine.audio.core.streaming;

import thinmatrix.lowPolyEngine.audio.core.AudioConfigs;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StreamingService extends Thread{

	private final List<ActiveStream> activeStreams = new ArrayList<>();
	private List<SoundPlaythrough> newStreams = new ArrayList<>();

	private boolean alive = true;
	private boolean cleanedUp = false;

	/**Stream a large sound effect file. This is called from the main thread.
	 * @param playthrough The playthrough to stream
	 */
	public synchronized void stream(SoundPlaythrough playthrough){
		playthrough.startBufferingProcess();
		newStreams.add(playthrough);
	}

	/**
	 * Indicate that the streaming service should stop and clean up. Called from the main thread.
	 */
	public void end(){
		this.alive = false;
	}

	@Override
	public void run(){
		while(alive){
			startNewStreams();
			updateActiveStreams();
			pause();
		}
		cleanUp();
	}

	public boolean isCleanedUp(){
		return cleanedUp;
	}

	private void updateActiveStreams(){
		Iterator<ActiveStream> iterator = activeStreams.iterator();
		while(iterator.hasNext()){
			ActiveStream stream = iterator.next();
			boolean active = stream.update();
			if(!active){
				iterator.remove();
				stream.delete();
			}
		}
	}

	private void startNewStreams(){
		for(SoundPlaythrough playthrough : getListOfNewStreams()){
			activeStreams.add(ActiveStream.beginBuffering(playthrough));
		}
	}

	private void cleanUp(){
		for(ActiveStream stream : activeStreams){
			stream.delete();
		}
		this.cleanedUp = true;
	}

	private void pause() {
		try {
			Thread.sleep(AudioConfigs.STREAM_SLEEP_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private synchronized List<SoundPlaythrough> getListOfNewStreams(){
		List<SoundPlaythrough> list = newStreams;
		this.newStreams = new ArrayList<>();
		return list;
	}

	private StreamingService(){}

	public static StreamingService init(){
		StreamingService service = new StreamingService();
		service.start();
		return service;
	}

}
