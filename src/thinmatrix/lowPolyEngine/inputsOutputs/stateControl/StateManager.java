package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StateManager {

	private final State defaultState;

	private final RegisteredUsers registeredUsers = new RegisteredUsers();

	private State currentState;
	private final List<QueuedState> stateQueue = new ArrayList<>();//is the queue really necessary?

	public StateManager(State defaultState, State initialState) {
		this.defaultState = defaultState;
		this.currentState = initialState;
		suggestState(initialState, true);
	}

	public boolean isState(State state) {
		return currentState == state;
	}

	public boolean isState(State... states) {
		for(State state : states){
			if(currentState == state)
				return true;
		}
		return false;
	}

	public boolean isNotState(State... states) {
		for(State state : states){
			if(currentState == state)
				return false;
		}
		return true;
	}

	public void suggestState(State state, boolean waitForEndRequest) {
		QueuedState queuedState = new QueuedState(state, waitForEndRequest);
		sortStateIntoQueue(queuedState);
	}

	public void endState(State state) {
		Iterator<QueuedState> iterator = stateQueue.iterator();
		while (iterator.hasNext()) {
			QueuedState queuedState = iterator.next();
			if (queuedState.state == state) {
				iterator.remove();
			}
		}
	}

	public State getState() {
		return currentState;
	}

	public void updateState() {
		State nextState = getNextState();
		cleanQueue();
		if (currentState == nextState) {
			return;
		}
		switchState(nextState);
	}
	
	public void registerUser(InputUser user, State... states) {
		for (State state : states) {
			registeredUsers.registerUser(state, user);
		}
	}
	
	public void registerKeyboardUser(InputUser user, State... states) {
		for (State state : states) {
			registeredUsers.registerKeyboardUser(state, user);
		}
	}
	
	public void registerMouseUser(InputUser user, State... states) {
		for (State state : states) {
			registeredUsers.registerMouseUser(state, user);
		}
	}

	private void switchState(State newState) {
		registeredUsers.endState(currentState);
		this.currentState = newState;
		currentState.init();
		registeredUsers.initState(currentState);
	}

	private State getNextState() {
		if (stateQueue.isEmpty()) {
			return defaultState;
		}
		return stateQueue.get(0).state;
	}

	private void cleanQueue() {
		stateQueue.removeIf(state -> !state.waitForEndRequest);
	}

	private void sortStateIntoQueue(QueuedState newState) {
		for (int i = 0; i < stateQueue.size(); i++) {
			if (newState.state.getPriority() > stateQueue.get(i).state.getPriority()) {
				stateQueue.add(i, newState);
				return;
			}
		}
		stateQueue.add(newState);
	}

	public static class QueuedState {

		private final State state;
		private final boolean waitForEndRequest;

		private QueuedState(State state, boolean waitForEndRequest) {
			this.state = state;
			this.waitForEndRequest = waitForEndRequest;
		}

	}

}
