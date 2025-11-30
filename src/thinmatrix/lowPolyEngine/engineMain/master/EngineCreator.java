package thinmatrix.lowPolyEngine.engineMain.master;

import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.audio.core.AudioMaster;
import thinmatrix.lowPolyEngine.engineMain.splashScreen.SplashScreenEngine;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.inputsOutputs.stateControl.StateManager;
import thinmatrix.lowPolyEngine.inputsOutputs.timing.FrameTimer;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Keyboard;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.IconLoader;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.lowPolyEngine.particles.ParticleMaster;
import thinmatrix.lowPolyEngine.resourceManagement.languageSystem.GameText;
import thinmatrix.lowPolyEngine.resourceManagement.requestProcessing.BackgroundLoader;
import thinmatrix.toolbox.errors.ErrorManager;

public class EngineCreator {

	private Window window;
	private Keyboard keyboard;
	private Mouse mouse;
	private AudioMaster audioMaster;
	private StateManager stateManager;
	private FrameTimer timer;

	/**
	 * Initializes an instance of the Engine. A splash screen will be shown while this method is running. At the end of
	 * this method the engine and its resources are guaranteed to be fully loaded. The splash screen will still be
	 * showing, allowing the user to continue loading the game while the splash screen shows.
	 *
	 * @param configs The engine settings.
	 * @param mods The active mods.
	 * @return The engine.
	 */
	protected Engine init(EngineConfigs configs, EngineMod[] mods) {
		checkResFolderExists();
		initEssentialSystems(configs);
		SplashScreenEngine splashScreenEngine = SplashScreenEngine.init(configs.splashScreenCreator, window, timer);
		initEngineSystems(configs, mods);
		splashScreenEngine.updateUntilLoaded(BackgroundLoader::isDoneProcessing);//perhaps check something more specific than this
		return new Engine(configs, mods, window, mouse, keyboard, timer, stateManager, configs.debug, audioMaster, splashScreenEngine.splashScreen);
	}

	private void checkResFolderExists() {
		if (EngineFiles.RES_FOLDER.exists())
			return;
		System.err.println("Can't init engine - res folder not found.");
		System.exit(-1);
	}

	/**
	 * Init the systems that are needed to show the splash screen.
	 *
	 * @param configs Engine configs.
	 */
	private void initEssentialSystems(EngineConfigs configs) {
		ErrorManager.init(EngineFiles.ERROR_FOLDER);
		BackgroundLoader.init();
		this.window = setUpWindow(configs);
		initOpenGl(window.getPixelWidth(), window.getPixelHeight());
		this.timer = new FrameTimer(configs.vsync ? 60 : window.getFps());
		this.keyboard = new Keyboard(window.getId());
		this.mouse = new Mouse(window);
		Ui.init(window, mouse, keyboard, configs.uiConfigs);
	}

	/**
	 * Init the rest of the engine systems. The splash screen will be showing while this is happening.
	 *
	 *@param mods The active mods.
	 * @param configs Engine configs.
	 */
	private void initEngineSystems(EngineConfigs configs, EngineMod[] mods) {
		GameText.init(configs.locale, mods);
		Ui.loadResources();
		this.stateManager = new StateManager(configs.defaultState, configs.initialState);
		this.audioMaster = AudioMaster.init(configs.volumeModifierTypes, EngineFiles.SOUND_FOLDER);
		ParticleMaster.init(configs.hotLoading);
	}

	private Window setUpWindow(EngineConfigs configs) {
		Buffer buffer = loadWindowIcon();
		Window window = Window.newWindow(configs.windowWidth, configs.windowHeight, configs.windowTitle)
				.setVsync(configs.vsync).fullscreen(configs.fullscreen).withIcon(buffer).setMSAA(configs.msaa)
				.setFps(configs.fps).create();
		window.addSizeChangeListener((width, height) -> GL11.glViewport(0, 0, width, height));// TODO shouldn't this be
		// default in window
		// class?
		return window;
	}

	private Buffer loadWindowIcon() {
		Buffer buffer = null;
		if (EngineFiles.ICON_FOLDER.exists()) {
			buffer = IconLoader.loadIcon(EngineFiles.ICON_FOLDER.listFiles());
		}
		return buffer;
	}

	private void initOpenGl(int pixelWidth, int pixelHeight) {
		GL.createCapabilities();//this in windows class too?
		GL11.glViewport(0, 0, pixelWidth, pixelHeight);
	}


}
