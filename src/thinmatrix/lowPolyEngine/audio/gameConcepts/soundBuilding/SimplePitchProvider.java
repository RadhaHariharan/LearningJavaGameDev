package thinmatrix.lowPolyEngine.audio.gameConcepts.soundBuilding;

public class SimplePitchProvider implements PitchProvider{

	private final float pitch;

	SimplePitchProvider(float pitch) {
		this.pitch = pitch;
	}

	@Override
	public float getPitch() {
		return pitch;
	}
}
