package thinmatrix.lowPolyEngine.guis.constraints;

public class CappedPixelConstraint extends PixelConstraint{

	private final float maxRel;
	
	public CappedPixelConstraint(int pixelValue, float maxRel) {
		super(pixelValue);
		this.maxRel = maxRel;
	}

	@Override
	public float getRelativeValue() {
		//FIXME doesn't work due to PixelConstraint optimization
		return Math.min(super.getRelativeValue(), maxRel);
	}
	
	

}
