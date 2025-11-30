package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

public interface MemoryManagerCreator <T>{

	public VboMemoryManager<T> create();
	
}
