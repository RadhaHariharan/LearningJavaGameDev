package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Status;

/**
 * Carries out a sequence of actions, one after the other. If any action fails, the sequence immediately fails.
 */
public abstract class SequenceAction extends CompositeAction{

	@Override
	protected void updateStatus() {
		Status childStatus = getCurrentChild().getStatus();
		if (childStatus == Status.FAILED) {
			setStatus(Status.FAILED);
		} else if (isFinalChild() && childStatus == Status.PASSED) {
			setStatus(Status.PASSED);
		}
	}

}
