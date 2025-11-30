package thinmatrix.toolbox.hashIds;

import thinmatrix.toolbox.errors.ProgramError;

import java.util.*;
import java.util.function.Predicate;

public class HashRegistry <T extends Registrable> implements Iterable<T>{
	
	private final String registryName;
	
	private final Map<Id, T> map = new HashMap<>();
	
	public HashRegistry() {
		this.registryName = "hash";
	}
	
	public HashRegistry(String registryName) {
		this.registryName = registryName;
	}

	public String getName(){
		return registryName;
	}
	
	public void register(T item) {
		if(map.containsKey(item.getId())) {
			throw new ProgramError(registryName+" REGISTRY OVERWRITE: "+item.getId().name);
		}
		map.put(item.getId(), item);
	}
	
	@SuppressWarnings("unchecked")
	public void registerAll(T... items) {
		for(T item : items) {
			register(item);
		}
	}
	
	public T get(String stringId) {
		Id id = Id.genForAccess(stringId);
		T object = map.get(id);
		if(object == null)
			System.err.println("No entry found in " + registryName + " registry with ID: "+stringId);
		return object;
	}

	public T getNotNull(String stringId) {
		T object = get(stringId);
		if(object == null)
			throw new ProgramError("No entry found in " + registryName + " registry with ID: "+stringId);
		return object;
	}

	public T getNotNull(Id id) {
		T object = get(id);
		if(object == null)
			throw new ProgramError("No entry found in \"" + registryName + "\" registry with ID: "+id);
		return object;
	}

	public List<T> getAll(Predicate<T> filter){
		List<T> list = new ArrayList<>();
		for(T item : this){
			if(filter.test(item)) {
				list.add(item);
			}
		}
		return list;
	}
	
	public T get(Id id) {
		return map.get(id);
	}

	@Override
	public Iterator<T> iterator() {
		return map.values().iterator();
	}

}
