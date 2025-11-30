package thinmatrix.lowPolyEngine.features.behaviours.standardNodes.newComposites;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.toolbox.math3d.Maths;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomChoiceNode extends Action {

	private final List<Action> children = new ArrayList<>();

	private Action activeChild = null;

	public RandomChoiceNode(Action... actions) {
		Collections.addAll(children, actions);
	}

	public void addChild(Action action) {
		children.add(action);
	}

	@Override
	public void init() {
		super.init();
		chooseNewChild();
		activeChild.init();
		this.setStatus(activeChild.getStatus());

	}

	@Override
	public void update(float delta) {
		activeChild.update(delta);
		this.setStatus(activeChild.getStatus());
	}

	private void chooseNewChild() {
		this.activeChild = Maths.RAND.randElement(children);
	}
}
