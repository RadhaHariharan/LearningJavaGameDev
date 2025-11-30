package thinmatrix.toolbox.dataStructures;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A single-threaded list wrapper that safely defers modifications performed
 * while iterating until the current iteration completes.
 *
 * <p>Example: iterate while adding and removing without causing
 * {@link java.util.ConcurrentModificationException}:</p>
 *
 * <pre>{@code
 * SafeList<String> names = new SafeList<>();
 * names.add("tomato");
 * names.add("pumpkin");
 *
 * for (String name : names) {
 *     if (name.startsWith("p")) {
 *         names.remove(name); // deferred until after iteration
 *     }
 *     names.add(name + " soup"); // also deferred
 * }
 *
 * // After the loop completes, the pending changes are applied automatically.
 * // names now contains: ["tomato", "tomato soup", "pumpkin soup"]
 * }</pre>
 *
 * <p>Always iterate only once at a time and let the iterator finish so that
 * pending changes are flushed back into the backing list.</p>
 */
public class SafeList<T> implements Iterable<T> {

        private List<T> list = new ArrayList<T>();
        private List<T> addWaitingList = new ArrayList<T>();
        private List<T> removeWaitingList = new ArrayList<T>();

        private boolean iterating = false;

        /**
         * Adds an item to the list, deferring the insertion if an iteration is in
         * progress.
         *
         * <pre>{@code
         * SafeList<Integer> ids = new SafeList<>();
         * ids.add(1);
         * ids.add(2);
         *
         * for (Integer id : ids) {
         *     ids.add(id + 10); // queued until iteration ends
         * }
         * }</pre>
         *
         * @param item element to add
         */
        public void add(T item) {
                if (iterating) {
                        addWaitingList.add(item);
                } else {
                        list.add(item);
                }
        }

        /**
         * Removes an item from the list, queuing the removal if the list is
         * currently being iterated.
         *
         * <pre>{@code
         * SafeList<String> tasks = new SafeList<>();
         * tasks.add("harvest");
         * tasks.add("water");
         *
         * for (String task : tasks) {
         *     if (task.equals("harvest")) {
         *         tasks.remove(task); // removal occurs after iteration
         *     }
         * }
         * }</pre>
         *
         * @param item element to remove
         */
        public void remove(T item) {
                if (iterating) {
                        removeWaitingList.add(item);
                } else {
                        list.remove(item);
                }
        }

        /**
         * Applies queued additions and removals and resets the iteration state.
         * Normally called automatically when an iterator reaches the end.
         */
        public void updateLists() {
                list.removeAll(removeWaitingList);
                list.addAll(addWaitingList);
                addWaitingList.clear();
                removeWaitingList.clear();
                iterating = false;
        }

        @Override
        public Iterator<T> iterator() {
                return new UpdateListIterator();
        }

        private class UpdateListIterator implements Iterator<T> {

                private int index = 0;

                private UpdateListIterator() {
                        iterating = true;
                }

                @Override
                public boolean hasNext() {
                        boolean hasNext = index < list.size();
                        if (!hasNext) {
                                updateLists();
                        }
                        return hasNext;
                }

                @Override
                public T next() {
                        return list.get(index++);
                }
        }

}
