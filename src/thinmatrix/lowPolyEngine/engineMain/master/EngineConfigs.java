package thinmatrix.lowPolyEngine.engineMain.master;

import thinmatrix.lowPolyEngine.audio.core.globalVolume.VolumeModType;
import thinmatrix.lowPolyEngine.engineMain.splashScreen.DefaultSplashScreenUi;
import thinmatrix.lowPolyEngine.engineMain.splashScreen.SplashScreenCreator;
import thinmatrix.lowPolyEngine.features.debugSystem.EngineDebug;
import thinmatrix.lowPolyEngine.guis.uiMain.UiConfigs;
import thinmatrix.lowPolyEngine.inputsOutputs.stateControl.EmptyState;
import thinmatrix.lowPolyEngine.inputsOutputs.stateControl.State;
import thinmatrix.toolbox.colours.Colour;

import java.util.Locale;

public class EngineConfigs {
	
	public int windowWidth = 1280;
	public int windowHeight = 720;

	public Colour backgroundColour = Colour.hex("#c8dfdc");
	
	public UiConfigs uiConfigs = new UiConfigs();
	
	public boolean fullscreen = false;
	public String windowTitle = "The Game";
	public int fps = 100;
	public boolean vsync = true;
	public boolean msaa = true;
	public boolean hotLoading = false;
	public Locale locale = Locale.forLanguageTag("en");

	public SplashScreenCreator splashScreenCreator = DefaultSplashScreenUi::new;
	
	public State initialState = new EmptyState();
	public State defaultState = new EmptyState();

	public EngineDebug debug = new EngineDebug();
	public VolumeModType[] volumeModifierTypes = EngineVolumeControls.values();
	
	
	public static EngineConfigs getDefaultConfigs(){
		return new EngineConfigs();
	}
	
	protected EngineConfigs() {

	}
}
