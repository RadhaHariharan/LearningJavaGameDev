package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.toolbox.math3d.Maths;

public abstract class RandomSequenceAction extends CompositeAction{

	private final int iterationCount;

	private int iteration;

	public RandomSequenceAction(int iterationCount){
		this.iterationCount = iterationCount;
	}

	@Override
	protected void initLocalVariables() {
		iteration = 0;
	}

	@Override
	protected void updateStatus() {
		Status childStatus = getCurrentChild().getStatus();
		if(childStatus.isComplete() && iteration == iterationCount ){
			setStatus(Status.PASSED);
		}
	}

	@Override
	protected int getNextChildIndex() {
		iteration++;
		return Maths.RAND.randNewInt(super.getChildCount(), super.getCurrentChildIndex());
	}
}
