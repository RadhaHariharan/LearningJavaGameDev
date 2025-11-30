package thinmatrix.lowPolyEngine.resourceManagement.requestProcessing;

public class GeneralRequestProcessor extends Thread {

	private final RequestQueue requestQueue = new RequestQueue();
	
	private boolean running = true;
	private boolean resting = true;
	
	protected GeneralRequestProcessor() {
		this.start();
	}

	public void run() {
		while (running || requestQueue.hasRequests()) {
			resting = false;
			if (requestQueue.hasRequests()) {
				requestQueue.acceptNextRequest().execute();
			} else {
				rest();
			}
		}
	}

	private synchronized void rest(){
		try {
			resting = true;
			wait();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	protected boolean isBusy() {
		return !resting;
	}

	protected void sendRequest(Request request) {
		requestQueue.addRequest(request);
		indicateNewRequests();
	}

	protected void kill() {
		running = false;
		indicateNewRequests();
	}

	private synchronized void indicateNewRequests() {
		notify();
	}

}
