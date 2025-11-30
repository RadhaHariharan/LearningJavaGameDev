package thinmatrix.farmGame.main;

import thinmatrix.farmGame.main.configs.GameConfigs;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.engineMain.master.EngineMod;

public class GameManager {
    public static GameConfigs configs;
    private static Engine engine;

    public static void init(GameConfigs gameConfigs) {
        configs = gameConfigs;
        engine = Engine.init(new EngineMod[0], gameConfigs);
    }

    public static void update() {
        engine.update();
    }

    public static boolean readyToClose() {
        return engine.isCloseRequested();
    }

    public static void cleanUp() {
        engine.closeEngine();
    }
}
