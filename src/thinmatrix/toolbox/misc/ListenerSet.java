package thinmatrix.toolbox.misc;

import java.util.HashSet;
import java.util.Set;

public class ListenerSet {
	
	private final Set<Listener> listeners = new HashSet<>();
	private Set<Listener> toAdd;
	private Set<Listener> toRemove;
	private boolean isNotifying = false;
	
	public void addListener(Listener listener) {
		if(isNotifying) {
			if(toAdd == null) {
				toAdd = new HashSet<>();
			}
			if(toRemove != null) {
				toRemove.remove(listener);
			}
			toAdd.add(listener);
		}else {
			listeners.add(listener);
		}
	}
	
	public void removeListener(Listener listener) {
		if(isNotifying) {
			if(toRemove == null) {
				toRemove = new HashSet<>();
			}
			if(toAdd != null) {
				toAdd.remove(listener);
			}
			toRemove.add(listener);
		}else {
			listeners.remove(listener);
		}
	}

	public int getListenerCount(){
		return listeners.size();
	}
	
	public void notifyListeners() {
		isNotifying = true;
		for(Listener listener : listeners) {
			listener.eventOccurred();
		}
		isNotifying = false;
		if(toAdd != null) {
			listeners.addAll(toAdd);
			toAdd.clear();
		}
		if(toRemove != null) {
			listeners.removeAll(toRemove);
			toRemove.clear();
		}
	}

}
