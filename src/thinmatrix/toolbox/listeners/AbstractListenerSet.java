package thinmatrix.toolbox.listeners;

import java.util.HashSet;
import java.util.Set;

/**
 * A set of listeners of any type. Can be extended to determine the name of the notify method. Listeners can safely be removed when reacting to an event.
 *
 * @param <T> The type of listener being used.
 */
public abstract class AbstractListenerSet<T> {

	private final Set<T> listeners = new HashSet<>();
	private final Set<T> forRemoval = new HashSet<>();

	private boolean notifying = false;

	public final void addListener(T listener) {
		listeners.add(listener);
	}

	public final void removeListener(T listener) {
		if (notifying) {
			forRemoval.add(listener);
		} else {
			listeners.remove(listener);
		}
	}

	public final void notifyListeners() {
		notifying = true;
		for (T listener : listeners) {
			notifyListener(listener);
		}
		notifying = false;
		listeners.removeAll(forRemoval);
		forRemoval.clear();
	}
	
	protected abstract void notifyListener(T listener);

}
