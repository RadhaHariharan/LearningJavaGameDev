package thinmatrix.farmGame.main.configs;

public class BuildConfigs extends GameConfigs {

    public BuildConfigs(){
        super(GlobalConfigs.VERSION);
        super.windowWidth = 1280;
        super.windowHeight = 720;
        super.windowTitle = "MarketLand " + version;
        super.cheats = true;

        //super.uiSize = 1.5f;
        super.fullscreen = false;
    }
}
