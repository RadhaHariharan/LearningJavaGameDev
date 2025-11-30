package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

public class FailCondition  extends Action {

	private final Action child;
	private final Condition condition;

	public FailCondition(Action child, Condition condition) {
		this.child = child;
		this.condition = condition;
	}

	@Override
	public void update(float delta) {
		if(condition.check()) {
			setStatus(Status.FAILED);
			return;
		}
		child.update(delta);
		setStatus(child.getStatus());
	}

	@Override
	public void init() {
		super.init();
		child.init();
		setStatus(child.getStatus());
	}

	public interface Condition{
		boolean check();
	}

	@Override
	public void resume() {
		child.resume();
	}
}
