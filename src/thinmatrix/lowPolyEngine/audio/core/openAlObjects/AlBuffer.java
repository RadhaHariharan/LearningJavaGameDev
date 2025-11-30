package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.openal.AL10;

import java.nio.ShortBuffer;

public class AlBuffer {

	public final int id;

	public AlBuffer(){
		this.id = AL10.alGenBuffers();
		AlError.check("Problem creating Al buffer.");
	}

	public void storeData(ShortBuffer dataBuffer, int alFormat, int sampleRate){
		AL10.alBufferData(id, alFormat, dataBuffer, sampleRate);
	}

	public void delete(){
		AL10.alDeleteBuffers(id);
		AlError.softCheck("Problem deleting Al buffer.");
	}

}
