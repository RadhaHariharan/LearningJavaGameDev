package thinmatrix.lowPolyEngine.features.behaviours.standardNodes.newComposites;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

public class NewSelectorAction extends NewCompositeAction {

	public NewSelectorAction(Action... children) {
		super(children);
	}

	@Override
	protected void updateStatus() {
		Status childStatus = getCurrentChild().getStatus();
		if (childStatus == Status.PASSED) {
			setStatus(Status.PASSED);
		} else if (isFinalChild() && childStatus == Status.FAILED) {
			setStatus(Status.FAILED);
		}
	}
}
