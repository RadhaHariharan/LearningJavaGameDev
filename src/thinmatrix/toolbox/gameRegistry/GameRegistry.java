package thinmatrix.toolbox.gameRegistry;

import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GameRegistry<T extends Registrable> extends HashRegistry<T> {

	private final Map<Id, Set<Reference<T>>> waitingReferences = new HashMap<>();

	public GameRegistry() {
		super();
	}

	public GameRegistry(String name){
		super(name);
	}

	public Reference<T> getReference(String stringId){
		return getReference(Id.gen(stringId));
	}

	public Reference<T> getReference(Id id){
		Reference<T> reference = new Reference<>(id);
		T item = super.get(id);
		if(item != null) {
			reference.setItem(item);
		}else{
			addWaitingReference(id, reference);
		}
		return reference;
	}

	@Override
	public void register(T item) {
		super.register(item);
		Set<Reference<T>> references = waitingReferences.remove(item.getId());
		if(references != null) {
			for(Reference<T> reference : references) {
				reference.setItem(item);
			}
		}
	}

	public void completeLoading(){
		for(Id id : waitingReferences.keySet()){
			System.err.println("Reference couldn't be made - No entry found in hash registry with ID: "+id);
		}
		waitingReferences.clear();
	}

	private void addWaitingReference(Id id, Reference<T> reference){
		Set<Reference<T>> references = waitingReferences.get(id);
		if(references == null) {
			references = new HashSet<>();
			waitingReferences.put(id, references);
		}
		references.add(reference);
	}
}
