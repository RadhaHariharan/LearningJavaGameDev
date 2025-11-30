package thinmatrix.lowPolyEngine.features.behaviours.standardNodes.newComposites;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.lowPolyEngine.features.behaviours.standardNodes.FailCondition.Condition;

public class ConditionNode extends Action {

	private final Condition condition;

	public ConditionNode(Condition condition) {
		this.condition = condition;
	}

	@Override
	public void init() {
		super.init();
		if(condition.check()) {
			setStatus(Status.PASSED);
		} else {
			setStatus(Status.FAILED);
		}
	}

	@Override
	public void update(float delta) {

	}
}
