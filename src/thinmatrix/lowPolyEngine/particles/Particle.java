package thinmatrix.lowPolyEngine.particles;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEmitter;
import thinmatrix.lowPolyEngine.renderData.instancing.RenderInstance;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public abstract class Particle implements Comparable<Particle>, RenderInstance{
	
	private final ParticleEmitter emitter;
	public final Vector3f position;
	public float baseScale = 1;//only set in init
	public float baseAlpha = 1;//only set in init
	public Vector3f velocity;
	public float timeAlive;
	public float lifeLength;
	private float distance;
	
	public float scaleModifier = 1;//multiply with this during update
	public float alphaModifier = 1;//multiply with this during update
	
	public boolean dead = false;
	
	public Particle(ParticleEmitter effect) {
		this.emitter = effect;
		this.position = Vec3Pool.get();
		this.velocity = Vec3Pool.get();
	}
	
	public void update(Camera camera) {
		scaleModifier = 1;
		alphaModifier = 1;
		emitter.updateParticle(this);
		calculateDistanceFromCamera(camera);
	}
	
	public boolean isVisible() {
		return true;
	}
	
	public boolean isDead() {
		return dead;
	}
	
	public float getSize() {
		return baseScale * scaleModifier;
	}
	
	public float getAlpha() {
		return baseAlpha * alphaModifier;
	}
	
	public float getProgress() {
		return Maths.clamp(timeAlive / lifeLength, 0, 1);
	}
	
	public void cleanUp() {
		Vec3Pool.release(position, velocity);
	}

	public void applyTranslation(Vector3f offset){
		Vector3f.add(position, offset, position);
	}

	@Override
	public int compareTo(Particle otherParticle) {
		float diff = distance - otherParticle.distance;
		return diff < 0 ? -1 : (diff > 0 ? 1 : 0);
	}
	
	private void calculateDistanceFromCamera(Camera camera) {
		Vector3f temp = Vec3Pool.get();
		this.distance = Vector3f.sub(camera.getPosition(), position, temp).lengthSquared();
		Vec3Pool.release(temp);
	}


}
