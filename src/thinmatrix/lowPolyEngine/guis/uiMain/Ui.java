package thinmatrix.lowPolyEngine.guis.uiMain;

import thinmatrix.lowPolyEngine.guis.customCursor.CursorManager;
import thinmatrix.lowPolyEngine.guis.text.rendering.FontRenderer;
import thinmatrix.lowPolyEngine.guis.uiComponent.RenderLevelData;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiRenderBundle;
import thinmatrix.lowPolyEngine.guis.uiRendering.UiRenderer;
import thinmatrix.lowPolyEngine.guis.uiResources.UiResourceManager;
import thinmatrix.lowPolyEngine.guis.uiResources.UiResources;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Keyboard;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;

public class Ui {

	private static final UiContainer CONTAINER = new UiContainer();
	
	private static UiRenderer uiRenderer;
	private static FontRenderer fontRenderer;

	private static int displayWidthPixels;
	private static int displayHeightPixels;
	private static float displayAspect;
	private static boolean displaySizeUpdated = false;

	private static UiScalingAlgorithm uiScalingAlgorithm;

	private static float manualUiSize = 1f;
	private static float uiSizeFactor = 1f;

	public static UiResources res;
	private static UiResourceManager resourceManager;
	public static CursorManager cursorManager;

	private static Mouse currentMouse;
	private static Keyboard keyboard;
	
	private static boolean mouseInteractionEnabled = true;
	
	private static float currentDelta;
	private static UiConfigs uiConfigs;

	public static void init(Window window, Mouse mouse, Keyboard theKeyboard, UiConfigs configs) {
		uiConfigs = configs;
		res = new UiResources();
		resourceManager = new UiResourceManager(res, configs.enableHotloading);
		uiRenderer = new UiRenderer();
		fontRenderer = new FontRenderer();
		displayWidthPixels = window.getPixelWidth();
		displayHeightPixels = window.getPixelHeight();
		cursorManager = CursorManager.init(window);
		manualUiSize = configs.manualUiSize;
		uiScalingAlgorithm = configs.uiScalingAlgorithm;
		currentMouse = mouse;
		keyboard = theKeyboard;
		displayAspect = (float) displayWidthPixels / displayHeightPixels;
		adjustUiSize();
		window.addSizeChangeListener(Ui::notifyScreenSizeChange);
	}
	
	public static void loadResources() {
		//temp, update for mod loading
		resourceManager.loadResourceRepository(uiConfigs.style);
	}
	
	public static void enableMouseInteraction(boolean enable) {
		mouseInteractionEnabled = enable;
	}
	
	public static boolean isMouseEnabled() {
		return mouseInteractionEnabled;
	}

	public static UiContainer getContainer() {
		return CONTAINER;
	}

	public static Mouse getMouse() {
		return currentMouse;
	}
	
	public static Keyboard getKeyboard() {
		return keyboard;
	}

	public static float getManualUiSize() {
		return manualUiSize;
	}

	public static int getDisplayWidth() {//maybe rename to getDisplayWidthInUiUnits
		return (int) (displayWidthPixels / uiSizeFactor);
	}

	public static int getDisplayHeight() {
		return (int) (displayHeightPixels / uiSizeFactor);
	}
	
	public static int getActualDisplayWidthPixels() {
		return displayWidthPixels;
	}

	public static int getActualDisplayHeightPixels() {
		return displayHeightPixels;
	}

	public static float getDisplayAspectRatio() {
		return displayAspect;
	}
	
	public static boolean isMouseInUi() {
		return CONTAINER.isMouseOver();
	}
	
	public static float getDelta() {
		return currentDelta;
	}

	public static void update(float delta) {
		resourceManager.update();
		currentDelta = delta;
		checkDisplaySizeChange();
		UiRenderBundle renderData = new UiRenderBundle();
		CONTAINER.update(getDelta(), true);
		CONTAINER.getRenderDataFromUi(renderData);
		for (RenderLevelData levelData : renderData.getRenderData()) {
			uiRenderer.render(levelData.getUiElements(), displayWidthPixels, displayHeightPixels, uiSizeFactor, 0);
			fontRenderer.render(levelData.getTexts(), getDisplayWidth(), getDisplayHeight());
		}
	}

	public static void notifyScreenSizeChange(int width, int height) {
		displaySizeUpdated = true;
		displayWidthPixels = width;
		displayHeightPixels = height;
		displayAspect = (float) displayWidthPixels / displayHeightPixels;
		adjustUiSize();
	}

	public static void setManualUiSize(float size) {
		manualUiSize = size;
		displaySizeUpdated = true;
		adjustUiSize();
	}

	public static void cleanUp() {
		uiRenderer.cleanUp();
		fontRenderer.cleanUp();
		CONTAINER.delete();
		cursorManager.cleanUp();
	}

	private static void adjustUiSize() {
		uiSizeFactor = uiScalingAlgorithm.getScaleFactor(displayWidthPixels, displayHeightPixels);
		uiSizeFactor*= manualUiSize;
	}

	private static void checkDisplaySizeChange() {
		if (!displaySizeUpdated) {
			return;
		}
		for (UiComponent child : CONTAINER.getChildren()) {
			child.notifyDimensionChange(true);
		}
		displaySizeUpdated = false;
	}

}
