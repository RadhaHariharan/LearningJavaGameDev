package thinmatrix.toolbox.objectPools;

import org.lwjgl.util.vector.ReadableVector4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class Vec4Pool {

	private static final int SIZE = 100;

	private static final ObjectPool<Vector4f> pool=new ObjectPool<Vector4f>(SIZE){

	@Override protected Vector4f createNewObject(){return new Vector4f();}

	};

	public static Vector4f get(float x, float y, float z, float w) {
		Vector4f vec = pool.get();
		vec.set(x, y, z, w);
		return vec;
	}
	
	public static Vector4f get(Vector3f vec3, float w) {
		Vector4f vec = pool.get();
		vec.set(vec3.x, vec3.y, vec3.z, w);
		return vec;
	}

	public static Vector4f get(ReadableVector4f duplicate) {
		Vector4f vec = pool.get();
		vec.set(duplicate);
		return vec;
	}

	public static Vector4f get() {
		Vector4f vec = pool.get();
		vec.set(0, 0, 0, 0);
		return vec;
	}

	public static void release(Vector4f old){
		pool.release(old);
	}

	public static void releaseAll(Vector4f... old){
		for(Vector4f vec : old) {
		pool.release(vec);
		}
	}

}
