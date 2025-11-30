package thinmatrix.toolbox.hashIds;

import thinmatrix.toolbox.errors.ProgramError;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SimpleHashRegistry <T>{
	
	private final Map<Id, T> map = new HashMap<>();

	private final String name;

	public SimpleHashRegistry() {
		this.name = "UNNAMED";
	}

	public SimpleHashRegistry(String name) {
		this.name = name;
	}
	
	public void register(Id id, T item) {
		if(map.containsKey(id)) {
			throw new ProgramError("REGISTRY OVERWRITE - " + name + ": "+id.name);
		}
		map.put(id, item);
	}

	public Set<Id> getIds() {
		return map.keySet();
	}
	
	public T get(String stringId) {
		Id id = Id.genForAccess(stringId);
		return map.get(id);
	}
	
	public T get(Id id) {
		return map.get(id);
	}

	public T getNotNull(String stringId) {
		T object = get(stringId);
		if(object == null)
			throw new ProgramError("No entry found in " + name + " registry with ID: "+stringId);
		return object;
	}

	public T getNotNull(Id id) {
		T object = get(id);
		if(object == null)
			throw new ProgramError("No entry found in " + name + " registry with ID: "+id);
		return object;
	}

}
