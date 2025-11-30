package thinmatrix.lowPolyEngine.particles.batches;

import thinmatrix.lowPolyEngine.particles.Particle;

import java.util.List;


public class InsertionSort {//TODO make this work with comparable

	public static <T extends Particle> void sortHighToLow(List<T> list) {
		for (int i = 1; i < list.size(); i++) {
			if (list.get(i).compareTo(list.get(i - 1)) > 0) {
				sortUpHighToLow(list, i);
			}
		}
	}

	private static <T extends Particle> void sortUpHighToLow(List<T> list, int i) {
		T item = list.get(i);
		int newPosition = findInsertPosition(list, item, i - 1);
		list.remove(i);
		list.add(newPosition, item);
	}

	public static <T extends Particle> int findInsertPosition(List<T> list, T newItem, int max) {
		int low = 0;
		int high = max;

		while (low < high) {
			int mid = low + (high - low) / 2;

			if (newItem.compareTo(list.get(mid)) < 0) {
				low = mid + 1;
			} else {
				high = mid;
			}
		}
		return low;
	}
}
