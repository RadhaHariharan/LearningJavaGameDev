package thinmatrix.lowPolyEngine.features.behaviours.standardNodes.newComposites;

import thinmatrix.lowPolyEngine.features.behaviours.Action;
import thinmatrix.lowPolyEngine.features.behaviours.Status;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

import java.util.ArrayList;
import java.util.List;

public abstract class NewCompositeAction extends Action {

	private final List<Action> children = new ArrayList<>();

	private int currentChild;

	protected NewCompositeAction(Action... children) {
		for (Action child : children) {
			addChild(child);
		}
	}

	public void addChild(Action child) {
		children.add(child);
	}

	@Override
	public void init() {
		super.init();
		this.currentChild = -1;
		do {
			initNextChild();
		} while (getCurrentChild().getStatus().isComplete() && getStatus() == Status.RUNNING);
	}

	@Override
	public void update(float delta) {
		getCurrentChild().update(delta);
		updateStatus();
		while (getCurrentChild().getStatus().isComplete() && getStatus() == Status.RUNNING) {
			initNextChild();
		}
	}

	public int getChildCount() {
		return children.size();
	}

	public int getCurrentChildIndex() {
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

	protected int getNextChildIndex() {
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

	@Override
	public StateSerializer getSerializer() {
		return new CompositeActionSerializer();
	}

	private class CompositeActionSerializer extends ActionSerializer{

		@Override
		public void export(Writer writer) throws Exception {
			super.export(writer);
			if(!getStatus().isRunning())
				return;
			writer.writeInt(currentChild);
			writer.writeObject(getCurrentChild());
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			super.loadState(reader);
			if(!getStatus().isRunning())
				return;
			currentChild = reader.readInt();
			getCurrentChild().getSerializer().loadState(reader);
		}
	}

}
