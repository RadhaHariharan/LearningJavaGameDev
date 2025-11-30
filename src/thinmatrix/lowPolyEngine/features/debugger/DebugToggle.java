package thinmatrix.lowPolyEngine.features.debugger;

import java.util.HashSet;
import java.util.Set;

public class DebugToggle {

	private boolean active = false;
	private Set<DebugListener> listeners = new HashSet<>();
	
	public boolean isActive() {
		return active;
	}
	
	public void addListener(DebugListener listener) {
		listeners.add(listener);
	}
	
	public void removeListener(DebugListener listener) {
		listeners.remove(listener);
	}
	
	public void toggle() {
		this.active = !active;
		for(DebugListener listener : listeners) {
			listener.debugToggle(active);
		}
	}
	
}
