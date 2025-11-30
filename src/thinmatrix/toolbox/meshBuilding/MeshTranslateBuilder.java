package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;

public class MeshTranslateBuilder extends MeshBuilder {
	
	private final Vector3f globalPos;
	
	public MeshTranslateBuilder(Vector3f globalPos) {
		this.globalPos = globalPos;
	}

	@Override
	protected VertexByteArrayBuilder initByteArrayBuilder() {
		return VertexTranslateByteArrayBuilder.createEmpty(getVertexCount(), globalPos);
	}
	
	

}
