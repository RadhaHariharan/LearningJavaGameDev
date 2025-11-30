package thinmatrix.lowPolyEngine.audio.core.openAlObjects;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;

public interface AudioListener {

	Vector3f getPosition();

	Vector3f getForwardVector();

	Vector3f getUpVector();

	class DefaultListener implements AudioListener {

		private static final Vector3f NULL_POS = new Vector3f();

		@Override
		public Vector3f getPosition() {
			return NULL_POS;
		}

		@Override
		public Vector3f getForwardVector() {
			return Maths.Z_AXIS;
		}

		@Override
		public Vector3f getUpVector() {
			return Maths.Y_AXIS;
		}
	}

}
