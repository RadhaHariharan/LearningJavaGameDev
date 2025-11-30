package thinmatrix.lowPolyEngine.resourceManagement.requestProcessing;

public class BackgroundLoader {

	private static GlRequestProcessor glRequestProcessor;
	private static GeneralRequestProcessor generalRequestProcessor;
	private static long mainThreadId;

	public static void init() {
		glRequestProcessor = new GlRequestProcessor();
		generalRequestProcessor = new GeneralRequestProcessor();
		mainThreadId = Thread.currentThread().getId();
	}

	/**
	 * Actively completes all gl requests here, while waiting for general requests
	 * to be processed by background thread. Returns after all general and GL
	 * requests have been processed.
	 */
	public static void completeAllRequests() {
		while (generalRequestProcessor.isBusy()) {
			glRequestProcessor.completeAllRequests();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
			}
		}
		glRequestProcessor.completeAllRequests();
	}

	public static boolean isDoneProcessing(){
		return !generalRequestProcessor.isBusy() && !glRequestProcessor.hasRequests();
	}

	public static void doTopGlRequests() {
		glRequestProcessor.dealWithTopRequests();
	}

	public static void addGeneralRequest(Request request) {
		if (!isMainThread()) {
			request.execute();
		} else {
			generalRequestProcessor.sendRequest(request);
		}
	}

	public static void addOpenGlRequest(Request request) {
		if (isMainThread()) {
			request.execute();
		} else {
			glRequestProcessor.sendRequest(request);
		}
	}

	public static void cleanUp() {
		completeAllRequests();
		generalRequestProcessor.kill();
	}

	public static boolean isMainThread() {
		return Thread.currentThread().getId() == mainThreadId;
	}

}
