package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.openal.AL10;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.errors.ProgramError;

public class AlError {

	/**Check OpenAL for any errors. If there is one it throws a program error with the provided message and the error code.
	 * @param errorMessage The message to be displayed in the error.
	 */
	public static void check(String errorMessage){
		int error = AL10.alGetError();
		if(error != AL10.AL_NO_ERROR)
			throw new ProgramError(errorMessage + " - Error code: " + error);
	}

	/**Check OpenAL for any errors. If there is one it just creates an error log (and prints to console). No exception is thrown.
	 * @param errorMessage The message to be displayed in the error.
	 */
	public static void softCheck(String errorMessage){
		int error = AL10.alGetError();
		if(error != AL10.AL_NO_ERROR)
			ErrorManager.createErrorLog("AL ERROR", errorMessage + " - Error code: " + error);
	}

}
