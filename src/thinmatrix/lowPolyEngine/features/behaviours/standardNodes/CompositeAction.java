package thinmatrix.lowPolyEngine.features.behaviours.standardNodes;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;

import java.util.ArrayList;
import java.util.List;

public abstract class CompositeAction extends Action {

	private final List<Action> children = new ArrayList<>();

	private int currentChild;

	@Override
	public void init() {
		super.init();
		this.currentChild = -1;
		initLocalVariables();
		children.clear();
		createChildren(children);
		do {
			initNextChild();
		}while(getCurrentChild().getStatus().isComplete() && getStatus() == Status.RUNNING);
	}

	@Override
	public void update(float delta) {
		getCurrentChild().update(delta);
		updateStatus();
		while (getCurrentChild().getStatus().isComplete() && getStatus() == Status.RUNNING) {
			initNextChild();
		}
	}

	public int getChildCount(){
		return children.size();
	}

	public int getCurrentChildIndex(){
		return currentChild;
	}

	protected Action getCurrentChild() {
		return children.get(currentChild);
	}

	protected boolean isFinalChild() {
		return currentChild == children.size() - 1;
	}

	private void initNextChild() {
		this.currentChild = getNextChildIndex();
		getCurrentChild().init();
		updateStatus();
	}

	protected int getNextChildIndex(){
		return currentChild + 1;
	}

	@Override
	public void resume() {
		getCurrentChild().resume();
		updateStatus();
		while (getCurrentChild().getStatus().isComplete() && getStatus() == Status.RUNNING) {
			initNextChild();
		}
	}

	protected abstract void updateStatus();

	protected abstract void initLocalVariables();

	protected abstract void createChildren(List<Action> children);


}
