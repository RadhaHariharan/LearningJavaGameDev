package thinmatrix.lowPolyEngine.engineMain.master;

import org.lwjgl.glfw.GLFW;
import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.engineMain.splashScreen.SplashScreen;
import thinmatrix.lowPolyEngine.features.debugSystem.EngineDebug;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.inputsOutputs.stateControl.StateManager;
import thinmatrix.lowPolyEngine.inputsOutputs.timing.FrameTimer;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Keyboard;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.particles.ParticleMaster;
import thinmatrix.lowPolyEngine.resourceManagement.requestProcessing.BackgroundLoader;
import thinmatrix.toolbox.hashIds.Id;

import java.io.File;

public class Engine {

	private static Engine currentInstance;

	private final EngineConfigs configs;
	public final Window window;
	public final Keyboard keyboard;
	public final Mouse mouse;
	public final AudioMaster audioMaster;
	public final StateManager stateManager;
	public final EngineDebug debug;
	public final EngineMod[] mods;

	public final FrameTimer timer;
	private final SplashScreen splashScreen;

	private boolean closeFlag = false;

	public Engine(EngineConfigs configs, EngineMod[] mods, Window window, Mouse mouse, Keyboard keyboard, FrameTimer timer, StateManager stateManager,
	              EngineDebug debug, AudioMaster audioMaster, SplashScreen splashScreen) {
		this.configs = configs;
		this.window = window;
		this.mouse = mouse;
		this.keyboard = keyboard;
		this.timer = timer;
		this.stateManager = stateManager;
		this.debug = debug;
		this.audioMaster = audioMaster;
		this.splashScreen = splashScreen;
		this.mods = mods;
	}

	/**
	 * Waits for the provided loading process to finish. The engine is updated while it waits, so the splash screen can
	 * update.
	 *
	 * @param loadingProcess The loading process to wait for.
	 */
	public void completeSetUpAfterLoading(LoadingProcess loadingProcess) {
		while (!loadingProcess.updateLoading()) {
			update();
		}
		splashScreen.close();
	}

	/**
	 * If there is no loading process to wait for, this method can be called to close the splash screen and finish
	 * engine set-up.
	 */
	public void completeSetUp() {
		splashScreen.close();
	}

	public static Engine instance() {
		if (currentInstance == null)
			throw new IllegalStateException("Engine not initialized yet.");
		return currentInstance;
	}

	public void update() {
		Ui.update(getDelta());
		BackgroundLoader.doTopGlRequests();
		audioMaster.update(getDelta());
		keyboard.update();
		mouse.update();
		window.update();
		timer.update();
		stateManager.updateState();
		debug.fps.set(1f / timer.getDelta());
		debug.endFrame();
		OpenglUtils.clearFrameBuffer(configs.backgroundColour);
	}

	public float getDelta() {
		float multiply = 1;
		if (keyboard.isKeyDown(GLFW.GLFW_KEY_SPACE)&&keyboard.isKeyDown(GLFW.GLFW_KEY_LEFT_ALT)) {//TEMP
			multiply = 10;
		}else if(keyboard.isKeyDown(GLFW.GLFW_KEY_SPACE)){
			multiply = 0.1f;
		}
		return timer.getDelta() * multiply;
	}

	public double getCurrentTime() {
		return timer.getTime();
	}

	public boolean isCloseRequested() {
		return closeFlag || window.closeButtonPressed();
	}

	public void requestClose() {
		this.closeFlag = true;
	}

	public void closeEngine() {
		ParticleMaster.instance().cleanUp();
		BackgroundLoader.cleanUp();
		Ui.cleanUp();
		audioMaster.cleanUp();
		window.destroy();
	}

	// *********************INIT****************************

	/**
	 * Initializes an instance of the Engine. A splash screen will be shown while this method is running. At the end of
	 * this method the engine and its resources are guaranteed to be fully loaded. The splash screen will still be
	 * showing, allowing the user to continue loading the game while the splash screen shows. Default engine settings
	 * are used.
	 *
	 * @return The engine.
	 */
	public static Engine init() {
		EngineMod defaultMod = new EngineMod() {

			@Override
			public File getRootFolder() {
				return EngineFiles.ROOT_FOLDER;
			}

			@Override
			public String getNamespace() {
				return Id.DEFAULT_NAMESPACE;
			}

		};
		return init(new EngineMod[]{defaultMod}, EngineConfigs.getDefaultConfigs());
	}

	/**
	 * Initializes an instance of the Engine. A splash screen will be shown while the engine is setting up. When this
	 * method returns the engine and its resources are guaranteed to be fully loaded. The splash screen will still be
	 * showing, allowing the user to continue loading the game while the splash screen shows.
	 *
	 * @param configs The engine settings.
	 * @param mods    The active mods being used.
	 * @return The engine.
	 */
	public static Engine init(EngineMod[] mods, EngineConfigs configs) {
		if (currentInstance != null) {
			System.err.println("Engine has already been initialized!");
		} else {
			currentInstance = new EngineCreator().init(configs, mods);
		}
		return currentInstance;
	}

}
