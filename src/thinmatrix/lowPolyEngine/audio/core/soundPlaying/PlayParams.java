package thinmatrix.lowPolyEngine.audio.core.soundPlaying;

import org.lwjgl.util.vector.Vector3f;

/**
 * Initial variables for playing a sound.
 */
public class PlayParams {

	public final AudioType type;
	private float volume = 1;
	private float pitch = 1;
	private final Vector3f position = new Vector3f();
	private boolean undiminishing = true;
	private boolean fadeIn = false;
	private float fadeInTime = 0;
	private float innerRange;
	private float outerRange;
	private Object scene;

	public PlayParams(AudioType type){
		this.type = type;
	}

	public PlayParams setScene(Object scene){
		this.scene = scene;
		return this;
	}

	public Object getScene(){
		return scene;
	}

	public PlayParams setVolume(float volume){
		this.volume = volume;
		return this;
	}

	public PlayParams setPitch(float pitch){
		this.pitch = pitch;
		return this;
	}

	public PlayParams fadeIn(float time){
		this.fadeIn = true;
		this.fadeInTime = time;
		return this;
	}

	public PlayParams setPosition(Vector3f pos){
		this.position.set(pos);
		return this;
	}

	public PlayParams setRanges(float inner, float totalRange){
		this.innerRange = inner;
		this.outerRange = totalRange;
		this.undiminishing = false;
		return this;
	}

	public void applyTo(SoundPlaythrough playthrough){
		playthrough.volume.set(volume);
		playthrough.setPitch(pitch);
		playthrough.setPosition(position);
		playthrough.setUndiminishing(undiminishing);
		if(!undiminishing){
			playthrough.setRanges(innerRange, outerRange);
		}
		if(fadeIn){
			playthrough.volume.fadeIn(fadeInTime);
		}
	}

}
