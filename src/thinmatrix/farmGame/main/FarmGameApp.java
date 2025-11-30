package thinmatrix.farmGame.main;

import thinmatrix.farmGame.main.configs.BuildConfigs;
import thinmatrix.farmGame.main.configs.GameConfigs;

public class FarmGameApp {
    public static void main(String[] args) {
        System.out.println("Farm Game App");

        GameManager.init(new BuildConfigs());

        while (!GameManager.readyToClose()) {
            GameManager.update();
        }

        GameManager.cleanUp();
    }
}
