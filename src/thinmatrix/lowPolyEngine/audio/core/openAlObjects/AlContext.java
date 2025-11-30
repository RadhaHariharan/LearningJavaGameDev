package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.openal.AL;
import org.lwjgl.openal.ALC;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALCCapabilities;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public class AlContext {

	private static final long NULL = 0L;

	private final long context;
	private final long device;

	private AlContext(long context, long device){
		this.context = context;
		this.device = device;
	}

	/**Initializes OpenAL and returns the context.
	 * @return The OpenAl context.
	 */
	public static AlContext init(){
		long device = ALC10.alcOpenDevice((ByteBuffer) null);
		if(device == NULL)
			throw new IllegalStateException("Failed to open an OpenAL device.");
		ALCCapabilities deviceCaps = ALC.createCapabilities(device);
		if(!deviceCaps.OpenALC10)
			throw new IllegalStateException("OpenALC10 not supported by device.");
		long context = ALC10.alcCreateContext(device, (IntBuffer) null);
		if(context == NULL)
			throw new IllegalStateException("Failed to create OpenAL context.");
		ALC10.alcMakeContextCurrent(context);
		AL.createCapabilities(deviceCaps);
		AlError.check("Failed to initialize OpenAL.");
		return new AlContext(context, device);
	}

	public void destroy(){
		ALC10.alcMakeContextCurrent(NULL);
		ALC10.alcDestroyContext(context);
		ALC10.alcCloseDevice(device);
	}

}
