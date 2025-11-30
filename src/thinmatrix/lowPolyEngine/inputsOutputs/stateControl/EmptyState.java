package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

public class EmptyState implements State {

	@Override
	public int getPriority() {
		return Integer.MAX_VALUE;
	}

	@Override
	public void init() {

	}

}
