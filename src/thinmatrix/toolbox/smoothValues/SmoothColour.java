package thinmatrix.toolbox.smoothValues;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class SmoothColour {

	private final float agility;

	private final Colour currentColour;
	private final Colour targetColour;

	public SmoothColour(Colour initialColour, float agility){
		this.currentColour = new Colour(initialColour);
		this.targetColour = new Colour(initialColour);
		this.agility = agility;
	}

	public Colour get(){
		return currentColour;
	}

	public void update(float delta){
		Vector3f toTarget = Vector3f.sub(targetColour.getVector(), currentColour.getVector(), Vec3Pool.get());
		float factor = delta * agility;
		if (factor > 1) {
			currentColour.set(targetColour);
		} else {
			toTarget.scale(factor);
			Vector3f.add(currentColour.getVector(), toTarget, toTarget);
			currentColour.set(toTarget.x, toTarget.y, toTarget.z);
		}
		Vec3Pool.release(toTarget);
	}

	public void setTarget(Colour target){
		this.targetColour.set(target);
	}

	public void setTarget(float r, float g, float b){
		this.targetColour.set(r, g, b);
	}

	public void force(Colour newColour){
		this.currentColour.set(newColour);
		this.targetColour.set(newColour);
	}

	public void force(float r, float g, float b){
		this.currentColour.set(r, g, b);
		this.targetColour.set(r, g, b);
	}


}
