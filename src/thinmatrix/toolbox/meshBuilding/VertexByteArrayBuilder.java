package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.mesh3d.IndexedMesh;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class VertexByteArrayBuilder extends ByteArrayBuilder {
	
	public static final int BYTES_PER_VERTEX = 12 + 4 + 4;

	protected VertexByteArrayBuilder(ByteBuffer buffer) {
		super(buffer);
	}
	
	public int getVertexCapacity() {
		return super.getTotalCapacity()/BYTES_PER_VERTEX;
	}
	
	public int getCurrentVertexCount() {
		return super.getCurrentSize()/BYTES_PER_VERTEX;
	}
	
	public void storeVertex(Vector3f position, Vector3f normal, Colour colour) {
		super.storeFloatVector(position);
		super.store_10_10_10_2_Vector(normal, 0);
		super.storeColour(colour, colour.getAlphaByte());
	}
	
	public void storeVertex(Vertex vertex) {
		storeVertex(vertex.position, vertex.normal, vertex.colour);
	}
	
	public void storeIndexedMesh(IndexedMesh mesh) {
		for(Integer index : mesh.indices) {
			storeVertex(mesh.vertices.get(index));
		}
	}
	
	public static VertexByteArrayBuilder createEmpty(int vertexCount) {
		ByteBuffer buffer = ByteBuffer.allocate(vertexCount * BYTES_PER_VERTEX).order(ByteOrder.nativeOrder());
		return new VertexByteArrayBuilder(buffer);
	}

}
