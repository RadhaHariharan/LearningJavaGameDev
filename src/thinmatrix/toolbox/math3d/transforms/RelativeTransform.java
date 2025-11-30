package thinmatrix.toolbox.math3d.transforms;

import org.lwjgl.util.vector.Matrix4f;

public class RelativeTransform extends Transform {
	//ASSUM that there's no way to undirty this transform without calling getModelMatrix().

	private final EntityTransform parent;
	private final Matrix4f worldSpaceTransform = new Matrix4f();

	private boolean parentChanged = true;

	public RelativeTransform(EntityTransform parent) {
		this.parent = parent;
		parent.addChangeListener(e -> parentChanged = true);
	}

	@Override
	public Matrix4f getModelMatrix() {
		if (parentChanged || super.isDirty()) {
			Matrix4f.mul(parent.getModelMatrix(), super.getModelMatrix(), worldSpaceTransform);
			this.parentChanged = false;
		}
		return worldSpaceTransform;
	}


}
