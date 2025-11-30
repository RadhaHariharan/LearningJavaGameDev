package thinmatrix.toolbox.math3d.transforms;

public class TransformChangeEvent {

	public final boolean posChange;
	public final boolean rotChange;
	public final boolean mainScaleChange;
	public final boolean animScaleChange;

	public TransformChangeEvent(boolean posChange, boolean rotChange, boolean mainScaleChange,
			boolean animScaleChange) {
		this.posChange = posChange;
		this.rotChange = rotChange;
		this.mainScaleChange = mainScaleChange;
		this.animScaleChange = animScaleChange;
	}
	
	public boolean isAnyScaleChange() {
		return animScaleChange || mainScaleChange;
	}
	
	public static TransformChangeEvent newMainScaleChange() {
		return new TransformChangeEvent(false, false, true, false);
	}
	
	public static TransformChangeEvent newAnimScaleChange() {
		return new TransformChangeEvent(false, false, false, true);
	}
	
	public static TransformChangeEvent newRotChange() {
		return new TransformChangeEvent(false, true, false, false);
	}
	
	public static TransformChangeEvent newPosChange() {
		return new TransformChangeEvent(true, false, false, false);
	}
	
	public static TransformChangeEvent newPosRotChange() {
		return new TransformChangeEvent(true, true, false, false);
	}
	
	public static TransformChangeEvent newPosRotScaleChange() {
		return new TransformChangeEvent(true, true, true, false);
	}
	
	public static TransformChangeEvent newFullChange() {
		return new TransformChangeEvent(true, true, true, true);
	}

}
