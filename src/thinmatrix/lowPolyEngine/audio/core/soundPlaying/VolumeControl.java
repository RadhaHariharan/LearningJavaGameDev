package thinmatrix.lowPolyEngine.audio.core.soundPlaying;

import thinmatrix.lowPolyEngine.audio.core.globalVolume.GlobalVolume;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AlSource;
import thinmatrix.toolbox.math3d.Maths;

public class VolumeControl {

	private final AlSource source;
	private final GlobalVolume masterVolume;

	private float localVolume = 1;
	private float fadeFactor = 1;//for fading in/out

	private float lastVolume = -1;

	private boolean fadingOut = false;
	private boolean fadingIn = false;
	private float fadeDuration;
	private float fadeTime;

	public VolumeControl(AlSource source, GlobalVolume masterVolume){
		this.source = source;
		this.masterVolume = masterVolume;
	}

	public void fadeOut(float time){
		fadingOut = true;
		fadingIn = false;
		this.fadeTime = time*fadeFactor;//in case it was in process of fading in
		this.fadeDuration = time;
	}

	public void fadeIn(float time){
		fadingIn = true;
		this.fadeTime = 0;
		this.fadeDuration = time;
		this.fadeFactor = 0;
		updateOverallVolume();
	}

	public void set(float localVolume){
		this.localVolume = localVolume;
		updateOverallVolume();
	}

	void update(float delta){
		if(fadingOut){
			updateFading(delta, false);
		}else if(fadingIn){
			updateFading(delta, true);
		}
		updateOverallVolume();
	}

	boolean hasFadedOut(){
		return fadingOut && fadeFactor == 0;
	}

	void updateOverallVolume(){
		float newVolume = calcVolume();
		if(newVolume != lastVolume){
			source.setVolume(newVolume);
			lastVolume = newVolume;
		}
	}

	private void updateFading(float delta, boolean fadingIn){
		float direction = fadingIn ? 1 : -1;
		fadeTime += delta * direction;
		this.fadeFactor = Maths.clamp0to1(fadeTime / fadeDuration);
	}

	private float calcVolume(){
		return masterVolume.getVolume() * localVolume * fadeFactor;
	}

}
