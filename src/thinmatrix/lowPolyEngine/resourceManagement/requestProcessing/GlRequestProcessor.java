package thinmatrix.lowPolyEngine.resourceManagement.requestProcessing;

import thinmatrix.toolbox.timing.NanoTimer;

public class GlRequestProcessor {

	// TODO careful, some of the time may be taken up at the end of the frame when
	// updating, and not necessarily when the request is executed.

	private static final long MAX_TIME_MILLIS = 5;
	private static final long MAX_TIME_NANO = MAX_TIME_MILLIS * 1000000;
	
	private final NanoTimer timer = new NanoTimer(MAX_TIME_NANO);
	private final RequestQueue requestQueue = new RequestQueue();

	protected void sendRequest(Request request) {
		requestQueue.addRequest(request);
	}

	protected boolean hasRequests() {
		return requestQueue.hasRequests();
	}

	protected void dealWithTopRequests() {
		if (!requestQueue.hasRequests())
			return;
		timer.restart();
		while (requestQueue.hasRequests()) {
			requestQueue.acceptNextRequest().execute();
			if (timer.check())
				break;
		}
	}

	protected void completeAllRequests() {
		while (requestQueue.hasRequests()) {
			requestQueue.acceptNextRequest().execute();
		}
	}

}
