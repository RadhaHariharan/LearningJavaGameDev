package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Status;

/**
 * Keeps completing a sequence of actions until one passes. Good for providing fall-back options for an action in order of preference.
 */
public abstract class SelectorAction extends CompositeAction{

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
