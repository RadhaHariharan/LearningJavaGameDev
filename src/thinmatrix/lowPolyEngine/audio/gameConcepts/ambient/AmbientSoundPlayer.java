package thinmatrix.lowPolyEngine.audio.gameConcepts.ambient;

import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.AudioType;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.PlayParams;
import thinmatrix.lowPolyEngine.audio.core.soundPlaying.SoundPlaythrough;

public class AmbientSoundPlayer {//Probably best to come up with a different solution now.

	private static final float FADE_TIME = 0.1f;//so low so that bird sounds aren't heard in town when switching to town. Fading out is handled by global sound volumes when switching scene anyway.

	private SoundPlaythrough currentlyPlaying = null;
	private AmbientSound currentSoundEffect = null;

	public void playSound(AmbientSound sound){
		if(currentlyPlaying!=null){
			currentlyPlaying.volume.fadeOut(FADE_TIME);
		}
		this.currentSoundEffect = sound;
		if(currentSoundEffect==null){
			this.currentlyPlaying = null;
			return;
		}
		this.currentlyPlaying = sendPlayRequest(sound, true);

	}

	public void update(){
		//loops the sound (should add looping support into core audio system?)
		if(currentlyPlaying!=null && currentlyPlaying.hasEnded()){
			this.currentlyPlaying = sendPlayRequest(currentSoundEffect, false);
		}
	}

	private SoundPlaythrough sendPlayRequest(AmbientSound soundEffect, boolean fade){
		PlayParams params = new PlayParams(AudioType.AMBIENT);
		if(fade) {
			params.fadeIn(FADE_TIME);
		}
		params.setVolume(soundEffect.volume);
		return AudioMaster.instance().playSound(soundEffect.sound, params);
	}

}
