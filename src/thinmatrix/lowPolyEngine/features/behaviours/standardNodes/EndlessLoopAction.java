package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public class EndlessLoopAction extends Action {

	private final Action action;

	public EndlessLoopAction(Action action) {
		this.action = action;
	}

	@Override
	public void init() {
		super.init();
		loopToRelevantIteration();
	}

	@Override
	public void update(float delta) {
		action.update(delta);
		updateStatus();
		loopToRelevantIteration();
	}

	private void loopToRelevantIteration() {
		while(!action.getStatus().isRunning() && getStatus() == Status.RUNNING) {
			nextIteration();
			updateStatus();
		}
	}

	private void nextIteration() {
		action.init();
	}

	private void updateStatus() {
		if(action.getStatus() == Status.FAILED) {
			setStatus(Status.FAILED);
		}
	}

	@Override
	public void resume() {
		action.resume();
		updateStatus();
		loopToRelevantIteration();
	}

	@Override
	public StateSerializer getSerializer() {
		return new EndlessLoopSerializer();
	}

	private class EndlessLoopSerializer extends ActionSerializer{

		@Override
		public void export(Writer writer) throws Exception {
			super.export(writer);
			writer.writeObject(action);
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			super.loadState(reader);
			action.getSerializer().loadState(reader);
		}
	}
}
