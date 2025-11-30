package thinmatrix.toolbox.dataStructures;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Bundle <T> implements Collection<T> {
	
	protected final Set<Collection<? extends T>> objects;
	
	private int size = 0;
	
	public Bundle() {
		this.objects = new HashSet<>();
	}
	
	public void merge(Bundle<T> bundle) {
		objects.addAll(bundle.objects);
		size += bundle.size;
	}
	
	@Override
	public boolean isEmpty() {
		return size == 0;
	}
	
	@Override
	public Iterator<T> iterator() {
		return new BundleIterator<T>(this);
	}

	@Override
	public boolean add(T arg0) {
		System.err.println("Don't use add method in bunlde");
		return false;
	}

	@Override
	public boolean addAll(Collection<? extends T> newCollection) {
		if(newCollection.isEmpty()) {
			return false;
		}
		objects.add(newCollection);
		size += newCollection.size();
		return true;
	}

	@Override
	public void clear() {
		objects.clear();
		this.size = 0;
	}

	@Override
	public boolean contains(Object o) {
		for(Collection<? extends T> collection : objects) {
			boolean found = collection.contains(o);
			if(found) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean remove(Object arg0) {
		for(Collection<? extends T> collection : objects) {
			boolean removed = collection.remove(arg0);
			if(removed) {
				size--;
				return true;
			}
		}
		return false;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public Object[] toArray() {
		Object[] array = new Object[size];
		int pointer = 0;
		for(Collection<? extends T> collection : objects) {
			for(T item : collection) {
				array[pointer] = item;
			}
		}
		return array;
	}

	@SuppressWarnings("unchecked")
	@Override
	public <S> S[] toArray(S[] array) {
		int pointer = 0;
		for(Collection<? extends T> collection : objects) {
			for(T item : collection) {
				array[pointer] = (S) item;
			}
		}
		return array;
	}

	@Override
	public boolean containsAll(Collection<?> arg0) {
		System.err.println("No implementation for containsAll in Bundle");
		return false;
	}
	
	@Override
	public boolean removeAll(Collection<?> arg0) {
		System.err.println("No implementation for removeAll in Bundle");
		return false;
	}

	@Override
	public boolean retainAll(Collection<?> arg0) {
		System.err.println("No implementation for retainAll in Bundle");
		return false;
	}

}
