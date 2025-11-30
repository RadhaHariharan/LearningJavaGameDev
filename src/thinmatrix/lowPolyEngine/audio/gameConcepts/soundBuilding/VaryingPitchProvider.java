package thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding;

import thinmatrix.toolbox.math3d.Maths;

public class VaryingPitchProvider implements PitchProvider{

	private final float averagePitch;
	private final float variance;

	VaryingPitchProvider(float averagePitch, float variance) {
		this.averagePitch = averagePitch;
		this.variance = variance;
	}

	@Override
	public float getPitch() {
		return Maths.RAND.varyFloat(averagePitch, variance);
	}
}
