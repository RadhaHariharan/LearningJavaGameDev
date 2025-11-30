package thinmatrix.toolbox.timing;

import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public class Countdown implements Exportable {

	private float startTime = 0;
	private float time = 0;
	
	public void startCountdown(float time) {
		this.startTime = time;
		this.time = time;
	}
	
	public float getTime() {
		return time;
	}

	/**
	 * @return A value between 0 and 1, showing how far along the countdown is. e.g. 0.5 means half way through, and 1 means finished.
	 */
	public float getProgress(){
		return 1 - (time / startTime);
	}
	
	public boolean check(float delta) {
		if(time == 0)
			return false;
		time -= delta;
		if(time <= 0) {
			time = 0;
			return true;
		}
		return false;
	}

	@Override
	public CountdownSerializer getSerializer() {
		return new CountdownSerializer();
	}

	public class CountdownSerializer implements StateSerializer{

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeFloat(time);
			writer.writeFloat(startTime);
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			time = reader.readFloat();
			startTime = reader.readFloat();
		}
	}

}
