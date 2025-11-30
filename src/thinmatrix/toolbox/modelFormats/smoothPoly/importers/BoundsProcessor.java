package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.BoundingInfo;

public class BoundsProcessor {
	
	private float radiusSquared = 0;
	private float maxHeight = 0;
	//private final Aabb aabb = new Aabb();

	private final BoundingInfo providedBounds;

	public BoundsProcessor() {
		this.providedBounds = null;
	}

	public BoundsProcessor(BoundingInfo providedBounds) {
		this.providedBounds = providedBounds;
	}
	
	public void processVertex(Vector3f position) {
		if(providedBounds != null)
			return;
		this.maxHeight = Math.max(maxHeight, position.y);
		float newRadiusSquared = Maths.lengthSquaredVec2(position.x, position.z);
		this.radiusSquared = Math.max(newRadiusSquared, radiusSquared);
		//aabb.includeVertex(position);
	}
	
	public BoundingInfo getBounds() {
		if(providedBounds != null)
			return providedBounds;
		float radius = (float) Math.sqrt(radiusSquared);
		return new BoundingInfo(radius, maxHeight);
	}

}
