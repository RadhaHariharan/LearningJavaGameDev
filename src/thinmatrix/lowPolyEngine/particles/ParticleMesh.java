package thinmatrix.lowPolyEngine.particles;

import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

public class ParticleMesh implements Registrable{
	
	private final Id id;
	public final MeshData meshData;
	public final boolean opaque;
	
	public ParticleMesh(Id id, MeshData mesh, boolean opaque) {
		this.id = id;
		this.meshData = mesh;
		this.opaque = opaque;
	}

	@Override
	public Id getId() {
		return id;
	}
	
}
