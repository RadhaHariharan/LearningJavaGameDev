package thinmatrix.lowPolyEngine.engineMain.splashScreen;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;

public abstract class SplashScreen extends UiComponent {

	public SplashScreen() {
		super.setLevel(100);
	}

	public abstract boolean isReadyForLoading();

}
