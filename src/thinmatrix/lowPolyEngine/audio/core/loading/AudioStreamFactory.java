package thinmatrix.lowPolyEngine.audio.core.loading;

import thinmatrix.toolbox.errors.ProgramError;

import java.io.File;

public class AudioStreamFactory {
	
	public static AudioStream openStream(File audioFile){
		String extension = audioFile.getName().split("\\.")[1];
		if(extension.equals("ogg")) {
			return OggStream.open(audioFile);
		}else {//TODO could add support for .wav here
			throw new ProgramError("Tried to open unsupported audio file type: "+extension);
		}
	}

}
