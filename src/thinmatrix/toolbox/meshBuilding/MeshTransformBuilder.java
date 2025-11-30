package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Rotation;

public class MeshTransformBuilder extends MeshBuilder{
	
	private final Vector3f globalPos;
	private final Rotation globalRot;
	
	public MeshTransformBuilder(Vector3f globalPos, Rotation globalRot) {
		this.globalPos = globalPos;
		this.globalRot = globalRot;
	}

	@Override
	protected VertexByteArrayBuilder initByteArrayBuilder() {
		return VertexTransformByteArrayBuilder.createEmpty(getVertexCount(), globalPos, globalRot);
	}

}
