package thinmatrix.lowPolyEngine.engineMain.splashScreen;

import thinmatrix.lowPolyEngine.engineMain.master.LoadingProcess;
import thinmatrix.lowPolyEngine.guis.constraints.ConstraintUtils;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.inputsOutputs.timing.FrameTimer;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.resourceManagement.requestProcessing.BackgroundLoader;

/**
 * A minimal version engine that has the ability to show and update the splash screen while the rest of the engine loads.
 */
public class SplashScreenEngine {

	public final SplashScreen splashScreen;
	public final Window window;
	private final FrameTimer timer;

	private SplashScreenEngine(SplashScreen splashScreen, Window window, FrameTimer timer) {
		this.window = window;
		this.timer = timer;
		this.splashScreen = splashScreen;
		Ui.getContainer().add(splashScreen, ConstraintUtils.fill());
	}

	public void updateUntilLoaded(LoadingProcess loader) {
		while (!loader.updateLoading()) {
			update();
		}
	}

	private void update() {
		OpenglUtils.prepareFrameBuffer(window.getPixelWidth(), window.getPixelHeight());
		Ui.update(timer.getDelta());
		BackgroundLoader.doTopGlRequests();
		window.update();
		timer.update();
	}

	private void showUp() {
		while (!splashScreen.isReadyForLoading()) {
			update();
		}
	}

	/**
	 * Shows the splash screen and allows it to update until it has reached a suitable point to load the engine.
	 *
	 * @param splashScreenCreator Creates the splash screen.
	 * @param window       The window.
	 * @param timer        The frame timer.
	 * @return The splash screen engine.
	 */
	public static SplashScreenEngine init(SplashScreenCreator splashScreenCreator, Window window, FrameTimer timer) {
		SplashScreen splashScreen = splashScreenCreator.createSplashScreen();
		SplashScreenEngine engine = new SplashScreenEngine(splashScreen, window, timer);
		engine.showUp();
		return engine;
	}

}
