package thinmatrix.lowPolyEngine.features.movement;

import org.lwjgl.util.vector.Vector2f;

public interface MoveAnimation {

	void update(Vector2f velocity, float delta);

}
