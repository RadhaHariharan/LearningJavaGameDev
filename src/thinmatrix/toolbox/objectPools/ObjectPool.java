package thinmatrix.toolbox.objectPools;

import java.util.Stack;

public abstract class ObjectPool<T> {

	private final int maxSize;
	private final Stack<T> pool = new Stack<T>();
	
	public ObjectPool(int maxSize){
		this.maxSize = maxSize;
	}
	
	public synchronized T get(){
		if(pool.isEmpty()){
			return createNewObject(); 
		}
		return pool.pop();
	}
	
	public synchronized void release(T unusedObject){
		if(pool.size() >= maxSize){
			return;
		}
		pool.push(unusedObject);
	}
	
	protected abstract T createNewObject();
	
}
