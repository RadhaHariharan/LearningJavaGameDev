package thinmatrix.toolbox.dataStructures;

import java.util.Collection;
import java.util.Iterator;

public class BundleIterator <T> implements Iterator<T> {
	
	private Iterator<Collection<? extends T>> mainIterator;
	private Iterator<? extends T> currentListIterator;

	public BundleIterator(Bundle<T> bundle) {
		this.mainIterator = bundle.objects.iterator();
		if(mainIterator.hasNext()) {
			this.currentListIterator = mainIterator.next().iterator();
		}
	}
	
	@Override
	public boolean hasNext() {
		return currentListIterator!=null && (mainIterator.hasNext() || currentListIterator.hasNext());
	}

	@Override
	public T next() {
		if (!currentListIterator.hasNext()) {
			currentListIterator = mainIterator.next().iterator();
		}
		return currentListIterator.next();
	}

}
