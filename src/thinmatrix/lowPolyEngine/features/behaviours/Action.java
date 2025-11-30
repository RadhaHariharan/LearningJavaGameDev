package thinmatrix.lowPolyEngine.features.behaviours;

import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public abstract class Action implements Exportable {

	private Status status = Status.UNSTARTED;

	public boolean pausedFlag = false;

	public abstract void update(float delta);

	public void init() {
		this.status = Status.RUNNING;
	}

	public void markPaused(boolean paused){
		this.pausedFlag = paused;
	}

	public boolean isPaused(){
		return pausedFlag;
	}

	public final void setStatus(Status status) {//final because it's used during loading, so don't want any additional functionality here
		this.status = status;
	}

	public Status getStatus() {
		return status;
	}

	public void resume(){
		this.status = Status.PASSED;
	}

	@Override
	public StateSerializer getSerializer(){
		return new ActionSerializer();
	}

	protected class ActionSerializer implements StateSerializer {

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeInt(status.ordinal());
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			status = Status.values()[reader.readInt()];
		}
	}
}
