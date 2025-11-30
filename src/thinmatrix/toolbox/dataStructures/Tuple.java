package thinmatrix.toolbox.dataStructures;

public class Tuple <T,S> {
	
	private final T key;
	private final S value;
	
	public Tuple(T key, S value) {
		this.key = key;
		this.value = value;
	}

	public T getKey() {
		return key;
	}
	
	public S getValue() {
		return value;
	}
	
	
	
}
