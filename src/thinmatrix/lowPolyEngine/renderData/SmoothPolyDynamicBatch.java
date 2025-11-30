package thinmatrix.lowPolyEngine.renderData;

import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;

import java.util.Iterator;

public interface SmoothPolyDynamicBatch <T extends SmoothPolyRenderData>{

	Vao getVao();
	boolean isEmpty();
	Iterator<T> getIterator(Camera camera);

}
