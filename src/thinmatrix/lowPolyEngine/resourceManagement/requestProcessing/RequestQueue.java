package thinmatrix.lowPolyEngine.resourceManagement.requestProcessing;

import java.util.LinkedList;
import java.util.Queue;

public class RequestQueue {
	
	private final Queue<Request> requestQueue = new LinkedList<>();
	
	public synchronized void addRequest(Request request){
		requestQueue.add(request);
	}

	public int size(){
		return requestQueue.size();
	}
	
	public synchronized Request acceptNextRequest(){
		return requestQueue.poll();
	}
	
	public synchronized boolean hasRequests(){
		return !requestQueue.isEmpty();
	}

}
