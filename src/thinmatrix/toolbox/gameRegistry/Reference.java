package thinmatrix.toolbox.gameRegistry;

import thinmatrix.toolbox.hashIds.Id;

/**
 * A reference to a game resource (e.g. item, entity, etc.) that may not be loaded yet. When the resource is loaded the
 * reference can be completed via the listener. Useful during the loading of game resources that reference other
 * resources, that may not yet be loaded. <br />E.g. itemRepository.getReference("game:shovel").whenAvailable(o -> this.shovel
 * = o);
 *
 * @param <T> The type of game resource being referenced.
 */
public class Reference<T> {

	public final Id itemId;
	private T item;
	private ReferenceListener<T> listener;

	public Reference(Id itemId) {
		this.itemId = itemId;
	}

	public void setItem(T item) {
		this.item = item;
		if (listener != null) {
			listener.onAvailable(item);
		}
	}

	public void onAvailable(ReferenceListener<T> listener) {
		if (item != null) {
			listener.onAvailable(item);
		} else {
			this.listener = listener;
		}
	}

	public static <T> T[] referenceArray(Reference<T>[] references, T[] itemArray) {
		if (references.length != itemArray.length)
			throw new IllegalArgumentException("Reference array and item array must be the same length");
		for (int i = 0; i < references.length; i++) {
			final int finalI = i;
			references[i].onAvailable(item -> itemArray[finalI] = item);
		}
		return itemArray;
	}

}
