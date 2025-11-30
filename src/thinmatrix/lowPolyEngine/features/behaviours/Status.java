package thinmatrix.lowPolyEngine.features.behaviours;

public enum Status {

	UNSTARTED(false),
	PASSED(true),
	FAILED(true),
	RUNNING(false);

	private final boolean complete;

	private Status(boolean complete) {
		this.complete = complete;
	}

	public boolean isComplete() {
		return complete;
	}

	public boolean isRunning() {
		return this == RUNNING;
	}

}
