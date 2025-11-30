package thinmatrix.toolbox.listeners;

import java.util.HashSet;
import java.util.Set;

public class BoolListenerSet {

	private final Set<BoolListener> listeners = new HashSet<>();

	public void add(BoolListener listener) {
		listeners.add(listener);
	}

	public void remove(BoolListener listener) {
		listeners.remove(listener);
	}

	public void notifyListeners(boolean value) {
		for(BoolListener listener : listeners) {
			listener.eventOccurred(value);
		}
	}
}
