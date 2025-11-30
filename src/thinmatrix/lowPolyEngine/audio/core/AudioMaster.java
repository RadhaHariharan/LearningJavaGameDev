package thinmatrix.lowPolyEngine.audio.core;

import org.lwjgl.openal.AL10;
import org.lwjgl.openal.AL11;
import thinmatrix.lowPolyEngine.audio.core.emptyShells.EmptyAudioMaster;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeLevels;
import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeModType;
import thinmatrix.lowPolyEngine.audio.core.loading.SoundLoader;
import thinmatrix.lowPolyEngine.audio.core.loading.SoundRepositoryLoader;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlContext;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlListenerManager;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlSource;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.lowPolyEngine.audio.core.sourcePools.SourcePool;
import thinmatrix.lowPolyEngine.audio.core.sourcePools.SourcePoolCreator;
import thinmatrix.lowPolyEngine.audio.core.streaming.StreamingService;
import thinmatrix.toolbox.errors.ErrorManager;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AudioMaster {

	private static AudioMaster singleton = null;

	public final VolumeLevels volumeLevels;
	public final SoundLoader loader;
	public final AlListenerManager listenerManager;
	public final SoundRepository res;

	private Object currentScene = null;

	private final AlContext alContext;
	private final List<SoundPlaythrough> playthroughs = new ArrayList<>();
	private final StreamingService streamingService;
	private final Map<AudioType, SourcePool> sourcePools;


	protected AudioMaster(AlContext alContext, VolumeLevels volumeLevels, SoundLoader loader, StreamingService streamingService,
	                      Map<AudioType, SourcePool> sourcePools, AlListenerManager listenerManager, SoundRepository res) {
		this.alContext = alContext;
		this.volumeLevels = volumeLevels;
		this.loader = loader;
		this.streamingService = streamingService;
		this.sourcePools = sourcePools;
		this.listenerManager = listenerManager;
		this.res = res;
		singleton = this;
	}

	public static AudioMaster instance() {
		if (singleton == null)
			throw new IllegalStateException("AudioMaster has not been initialized!");
		return singleton;
	}

	public void setCurrentScene(Object scene){
		this.currentScene = scene;
	}

	public Object getCurrentScene(){
		return currentScene;
	}

	public SoundPlaythrough playSound(Sound sound, PlayParams params) {
		SoundPlaythrough playthrough = createPlaythroughObject(sound, params.getScene(), params.type);
		if (playthrough.hasEnded()) {//if no source was available
			return playthrough;
		}
		params.applyTo(playthrough);
		playthroughs.add(playthrough);
		if (sound.fullyLoaded) {
			playthrough.startPlaying();
		} else {
			streamingService.stream(playthrough);
		}
		return playthrough;
	}

	public void update(float delta) {
		listenerManager.updateOpenAlListener();
		Iterator<SoundPlaythrough> iterator = playthroughs.iterator();
		while (iterator.hasNext()) {
			boolean active = iterator.next().update(delta);
			if (!active) {
				iterator.remove();
			}
		}
	}

	public void cleanUp() {
		for (SoundPlaythrough playthrough : playthroughs) {
			playthrough.end();
		}
		streamingService.end();
		loader.cleanUp();
		for (SourcePool sourcePool : sourcePools.values()) {
			sourcePool.cleanUp();
		}
		while (!streamingService.isCleanedUp()) {
			pause();//waiting for streaming thread to clean up all its buffers
		}
		alContext.destroy();
	}

	private void pause() {
		try {
			Thread.sleep(10);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private SoundPlaythrough createPlaythroughObject(Sound sound, Object scene, AudioType type) {
		SourcePool sourcePool = sourcePools.get(type);
		AlSource source = sourcePool.requestSource();
		return new SoundPlaythrough(sound, source, scene, sourcePool, volumeLevels.getGlobalVolume(type));
	}

	//******************************INIT*******************************

	public static AudioMaster init(VolumeModType[] volumeModTypes, File... soundFolders) {
		AlContext alContext;
		try {
			alContext = AlContext.init();
		} catch (Exception e) {
			ErrorManager.createErrorLog("OpenAl Init Failed", e);
			return EmptyAudioMaster.init(volumeModTypes, soundFolders);
		}
		AL10.alDistanceModel(AL11.AL_LINEAR_DISTANCE_CLAMPED);
		VolumeLevels volumeLevels = new VolumeLevels(volumeModTypes);
		SoundLoader loader = new SoundLoader();
		SoundRepository sounds = new SoundRepositoryLoader(loader).load(soundFolders);
		StreamingService streamingService = StreamingService.init();
		Map<AudioType, SourcePool> sourcePools = SourcePoolCreator.create();
		AlListenerManager listenerManager = new AlListenerManager();
		return new AudioMaster(alContext, volumeLevels, loader, streamingService, sourcePools, listenerManager, sounds);
	}

}
