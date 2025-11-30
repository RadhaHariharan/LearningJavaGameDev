package thinmatrix.lowPolyEngine.features.behaviours;

import thinmatrix.lowPolyEngine.features.behaviours.standardNodes.TransitionAction;
import thinmatrix.lowPolyEngine.features.movement.Steerer3d;

import java.util.ArrayDeque;

public class ActionManager {//TODO the transition part is very specific to 3D movers

	//holds and updates current action, deals with interruptions (and action stack), or switching actions

	private final ArrayDeque<Action> actionQueue = new ArrayDeque<>();

	private final Steerer3d steerer;

	public ActionManager(Steerer3d steerer) {
		this.steerer = steerer;
	}

	public void setAction(Action action) {
		actionQueue.clear();
		actionQueue.add(action);
	}

	public void interrupt(Action interruptingAction, float startRotation) {
		if (!actionQueue.isEmpty()) {
			actionQueue.getFirst().markPaused(true);
			actionQueue.addFirst(new TransitionAction(steerer, steerer.getCurrentMoverRotation()));
		}
		actionQueue.addFirst(interruptingAction);
		actionQueue.addFirst(new TransitionAction(steerer, startRotation));
	}

	public void endCurrentAction(){
		if (!actionQueue.isEmpty()) {
			actionQueue.removeFirst();
		}
	}

	public void update(float delta) {
		while(!actionQueue.isEmpty() && actionQueue.getFirst().getStatus().isComplete()){
			actionQueue.removeFirst();
		}
		if(actionQueue.isEmpty())
			return;
		Action currentAction = actionQueue.getFirst();
		if(currentAction.getStatus() == Status.UNSTARTED){
			currentAction.markPaused(false);//just in case
			currentAction.init();
		}else if(currentAction.isPaused()){
			currentAction.markPaused(false);
			currentAction.resume();
		}
		currentAction.update(delta);
	}

}
