package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Rotation;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.nio.ByteBuffer;

public class RoadVertex {
	
	private final Vector3f position;
	private final Vector3f normal;
	private final Colour colour;
	
	protected RoadVertex(Vector3f position, Vector3f normal, Colour colour) {
		this.position = position;
		this.normal = normal;
		this.colour = colour;
	}
	
	public void storeInstanceData(ByteBuffer buffer, int gridX, int gridZ, Rotation rotation) {
		Vector3f gridPosition = Vec3Pool.get(gridX, 0, gridZ);
		Vector3f newPosition = transformPosition(position, gridPosition, rotation);
		Vector3f newNormal = Vec3Pool.get(normal);
		rotation.applyRotationToVec3(newNormal);
		storeVertex(newPosition, newNormal, colour, buffer);
		Vec3Pool.release(newPosition, newNormal, gridPosition);
	}

	private Vector3f transformPosition(Vector3f pos, Vector3f gridPosition, Rotation rotation) {
		Vector3f newPos = Vec3Pool.get(pos);
		rotation.applyTileRotation(newPos);
		Vector3f.add(newPos, gridPosition, newPos);
		return newPos;
	}

	private void storeVertex(Vector3f pos, Vector3f normal, Colour colour, ByteBuffer data) {
		storePosition(pos, data);
		storeNormal(normal, data);
		data.put(colour.asByteArray());
	}

	private void storePosition(Vector3f vec, ByteBuffer data) {
		data.putFloat(vec.x);
		data.putFloat(vec.y);
		data.putFloat(vec.z);
	}

	private void storeNormal(Vector3f normal, ByteBuffer data) {
		int packedInt = DataUtils.pack_2_10_10_10_REV_int(normal.x, normal.y, normal.z, 0);
		data.putInt(packedInt);
	}

}
