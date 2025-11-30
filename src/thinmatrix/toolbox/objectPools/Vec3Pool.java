package thinmatrix.toolbox.objectPools;

import org.lwjgl.util.vector.ReadableVector3f;
import org.lwjgl.util.vector.Vector3f;

public class Vec3Pool {

	private static final ObjectPool<Vector3f> pool = new ObjectPool<Vector3f>(100) {

		@Override
		protected Vector3f createNewObject() {
			return new Vector3f();
		}

	};

	public static Vector3f get(float x, float y, float z) {
		Vector3f vec = pool.get();
		vec.set(x, y, z);
		return vec;
	}

	public static Vector3f get(ReadableVector3f duplicate) {
		Vector3f vec = pool.get();
		vec.set(duplicate);
		return vec;
	}

	public static Vector3f get() {
		Vector3f vec = pool.get();
		vec.set(0, 0, 0);
		return vec;
	}

	public static void release(Vector3f... oldVectors) {
		for (Vector3f vec : oldVectors) {
			pool.release(vec);
		}
	}

}
