package thinmatrix.lowPolyEngine.features.behaviours.standardNodes.newComposites;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

public class NewSequenceAction extends NewCompositeAction{

	private boolean ignoreChildFailure = false;

	public NewSequenceAction(Action... children) {
		super(children);
	}

	public NewSequenceAction(boolean ignoreChildFailure, Action... children) {
		super(children);
		this.ignoreChildFailure = ignoreChildFailure;
	}

	/**
	 * If set, the sequence will not fail if a child fails. Instead, it will continue to the next child (unless the sequence is over, in which case the sequence will pass).
	 */
	public void ignoreChildFailure(){
		this.ignoreChildFailure = true;
	}

	@Override
	protected void updateStatus() {
		Status childStatus = getCurrentChild().getStatus();
		if (childStatus == Status.FAILED) {
			if(!ignoreChildFailure){
				setStatus(Status.FAILED);
			}else if(isFinalChild()){
				setStatus(Status.PASSED);
			}
		} else if (isFinalChild() && childStatus == Status.PASSED) {
			setStatus(Status.PASSED);
		}
	}

}
