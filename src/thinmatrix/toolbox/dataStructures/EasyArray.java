package thinmatrix.toolbox.dataStructures;

public class EasyArray<T> {
	
	private final T[] array;
	
	private int pointer = 0;
	
	public EasyArray(T[] emptyArray) {
		this.array = emptyArray;
	}
	
	public void add(T vec) {
		array[pointer++] = vec;
	}
	
	public boolean isFull() {
		return pointer == array.length;
	}
	
	public T get(int index) {
		return array[index];
	}
	
	public T[] getArray() {
		return array;
	}

}
