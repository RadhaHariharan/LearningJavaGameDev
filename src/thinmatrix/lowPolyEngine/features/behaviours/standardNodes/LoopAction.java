package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

public class LoopAction extends Action {

	private final int loopCount;
	private final Action action;

	private int loopIndex;

	public LoopAction(int loopCount, Action action) {
		this.action = action;
		this.loopCount = loopCount;
	}

	@Override
	public void init() {
		super.init();
		this.loopIndex = -1;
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
		loopIndex++;
		action.init();
	}

	private void updateStatus() {
		if(action.getStatus() == Status.FAILED) {
			setStatus(Status.FAILED);
		}else if(loopIndex == loopCount-1 && action.getStatus() == Status.PASSED) {
			setStatus(Status.PASSED);
		}
	}

	@Override
	public void resume() {
		action.resume();
		updateStatus();
		loopToRelevantIteration();
	}

}
