package thinmatrix.toolbox.timing;

import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public abstract class Timer implements Exportable {

	protected float duration;

	protected float time = 0;
	protected boolean running = false;

	public Timer(float length, boolean running) {
		this.duration = length;
		this.running = running;
	}
	
	public Timer randomizeStartTime() {
		this.time = Maths.RAND.randFloat(duration);
		return this;
	}

	public boolean check(float delta) {
		if (!running)
			return false;
		
		time += delta;
		if (time >= duration) {
			targetReached();
			return true;
		} else {
			return false;
		}
	}

	public void restart() {
		this.running = true;
		this.time = 0;
	}
	
	/**
	 * Stops the timer from running and resets it to 0.
	 */
	public void stop() {
		this.running = false;
		this.time = 0;
	}

	public void pause() {
		this.running = false;
	}

	public void continueOn() {
		running = true;
	}

	protected abstract void targetReached();

	@Override
	public TimerSerializer getSerializer() {
		return new TimerSerializer();
	}

	public class TimerSerializer implements StateSerializer {

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeFloat(duration);
			writer.writeFloat(time);
			writer.writeBoolean(running);
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			duration = reader.readFloat();
			time = reader.readFloat();
			running = reader.readBoolean();
		}
	}

}
