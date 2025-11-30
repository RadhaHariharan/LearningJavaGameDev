package thinmatrix.lowPolyEngine.audio.gameConcepts.sound3d;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.math3d.transforms.EntityTransform;
import thinmatrix.toolbox.math3d.transforms.Transform;

import java.util.*;
import java.util.Map.Entry;

/**
 * Can play 3d sound effects at a location in the 3d world. Handles the updating of the position for all sounds that are
 * played from this emitter, and also stops playing any sound effects that are out of range of the listener.
 */
public class Sound3dEmitter {
	//TODO inner range

	private static final float RANGE_THRESHOLD = 1.25f;

	private final Object scene;
	private final Transform transform;
	private final AudioType audioType;

	private boolean positionChanged = true;

	private final Map<SoundPlaythrough, Sound3d> playingSounds = new HashMap<>();

	private final Set<Sound3d> loopingSounds = new HashSet<>();

	public Sound3dEmitter(Object scene, AudioType audioType, EntityTransform transform) {
		this.transform = transform;
		this.scene = scene;
		this.audioType = audioType;
		addTransformListener(transform);
	}

	public void playLoopingSound(Sound3d sound){
		boolean added = loopingSounds.add(sound);
		if(added){
			playSound(sound);
		}
	}

	public void playSound(Sound3d sound){
		if(isOutOfRange(sound))
			return;
		SoundPlaythrough playthrough = sendPlayRequest(sound);
		playingSounds.put(playthrough, sound);
	}

	//TODO where to update? In SoundEmitter, or in a central place?
	public void update(){
		Iterator<Entry<SoundPlaythrough, Sound3d>> iterator = playingSounds.entrySet().iterator();
		while(iterator.hasNext()){
			boolean stillPlaying = updatePlaythrough(iterator.next());
			if(!stillPlaying){
				iterator.remove();
			}
		}
		for(Sound3d sound : loopingSounds){
			if(!playingSounds.containsValue(sound)){
				playSound(sound);
			}
		}
		this.positionChanged = false;
	}

	/**
	 * Stops all currently playing sounds. Looping sounds will be restarted if in range when update is next called.
	 */
	public void silence(){
		for(SoundPlaythrough playthrough : playingSounds.keySet()){
			playthrough.end();
		}
		playingSounds.clear();
	}

	private boolean updatePlaythrough(Entry<SoundPlaythrough, Sound3d> entry){
		SoundPlaythrough playthrough = entry.getKey();
		if(playthrough.hasEnded())
			return false;
		if(positionChanged){
			playthrough.setPosition(transform.getPosition());
		}
		if(isOutOfRange(entry.getValue())){
			playthrough.end();
			return false;
		}
		return true;
	}

	private boolean isOutOfRange(Sound3d sound){
		Vector3f listenerPos = AudioMaster.instance().listenerManager.getListener().getPosition();
		float disSquared = Maths.distanceSquared(transform.getPosition(), listenerPos);
		float range = sound.range * RANGE_THRESHOLD;
		return disSquared > range * range;
	}

	private SoundPlaythrough sendPlayRequest(Sound3d sound){
		PlayParams params = new PlayParams(audioType);
		params.setScene(scene);
		params.setVolume(sound.volume);
		params.setPitch(sound.pitchProvider.getPitch());
		params.setPosition(transform.getPosition());
		params.setRanges(0, sound.range);
		return AudioMaster.instance().playSound(sound.soundProvider.getSound(), params);
	}

	private void addTransformListener(EntityTransform transform){
		transform.addChangeListener(e -> {
			if(e.posChange){
				positionChanged = true;
			}
		});
	}

}
