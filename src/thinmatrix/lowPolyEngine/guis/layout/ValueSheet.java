package thinmatrix.lowPolyEngine.guis.layout;

import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;
import thinmatrix.toolbox.misc.Listener;
import thinmatrix.toolbox.misc.ListenerSet;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;

public class ValueSheet implements Registrable {

	private final Id id;
	private DataObject values;
	private final ListenerSet listeners;

	public ValueSheet(Id id, DataObject values, boolean hotLoadingEnabled) {
		this.id = id;
		this.values = values;
		if(hotLoadingEnabled) {
			listeners = new ListenerSet();
		}else {
			listeners = null;
		}
	}

	public void addChangeListener(Listener listener){
		if(listeners == null)
			return;
		listeners.addListener(listener);
		if(listeners.getListenerCount() > 30){
			System.err.println("Check ValueSheet listeners for " + id.name + ", maybe too many: " + listeners.getListenerCount() + " listeners.");
		}
	}

	public void removeChangeListener(Listener listener){
		if(listeners == null)
			return;
		listeners.removeListener(listener);
	}

	public DataObject getValues() {
		return values;
	}

	@Override
	public Id getId() {
		return id;
	}

	public void setDataObject(DataObject values) {
		this.values = values;
		if(listeners == null)
			return;
		listeners.notifyListeners();
	}
}
