package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.openal.AL10;
import org.lwjgl.util.vector.Vector3f;

public class AlListenerManager {

	private AudioListener listener = new AudioListener.DefaultListener();

	private final float[] orientationData = new float[6];

	public AlListenerManager(){
		updateOpenAlListener();
	}

	public void setListener(AudioListener listener){
		this.listener = listener;
		updateOpenAlListener();
	}

	public AudioListener getListener(){
		return listener;
	}

	public void updateOpenAlListener(){
		Vector3f position = listener.getPosition();
		AL10.alListener3f(AL10.AL_POSITION, position.x, position.y, position.z);
		Vector3f at = listener.getForwardVector();
		Vector3f up = listener.getUpVector();
		orientationData[0] = at.x;
		orientationData[1] = at.y;
		orientationData[2] = at.z;
		orientationData[3] = up.x;
		orientationData[4] = up.y;
		orientationData[5] = up.z;
		AL10.alListenerfv(AL10.AL_ORIENTATION, orientationData);
	}

}
