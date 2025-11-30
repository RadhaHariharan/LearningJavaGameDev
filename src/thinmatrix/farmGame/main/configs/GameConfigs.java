package thinmatrix.farmGame.main.configs;

import thinmatrix.lowPolyEngine.engineMain.master.EngineConfigs;
import thinmatrix.toolbox.version.Version;

public class GameConfigs extends EngineConfigs  {
    public final Version version;
    public boolean cheats = false;

    public GameConfigs(Version version) {
        this.version = version;
    }
}
