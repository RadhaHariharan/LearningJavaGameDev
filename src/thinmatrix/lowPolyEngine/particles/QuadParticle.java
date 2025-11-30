package thinmatrix.lowPolyEngine.particles;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEmitter;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec2Pool;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class QuadParticle extends Particle{
	
	public final ParticleTexture texture;
	//TODO I still feel like I could just store texture index (float) here, instead of the 3 variables below
	public final Vector2f texOffset1;
	public final Vector2f texOffset2;
	public float blendFactor;
	public float rotation;
	private final Matrix4f modelViewMatrix = new Matrix4f();//TODO maybe don't store here, just do calc in renderer
	
	public float rotationZ;//rotates while facing camera
	public float rotationX;//breaks billboard effect

	public QuadParticle(ParticleTexture texture, ParticleEmitter effect) {
		super(effect);
		this.texture = texture;
		this.texOffset1 = Vec2Pool.get();
		this.texOffset2 = Vec2Pool.get();
		ParticleMaster.instance().registerQuadParticle(this);
	}
	
	@Override
	public void cleanUp() {
		super.cleanUp();
		Vec2Pool.releaseAll(texOffset1, texOffset2);
	}
	
	public Matrix4f calcModelViewMatrix(Matrix4f viewMatrix) {
		modelViewMatrix.setIdentity();
		Matrix4f.translate(super.position, modelViewMatrix, modelViewMatrix);
		modelViewMatrix.m00 = viewMatrix.m00;
		modelViewMatrix.m01 = viewMatrix.m10;
		modelViewMatrix.m02 = viewMatrix.m20;
		modelViewMatrix.m10 = viewMatrix.m01;
		modelViewMatrix.m11 = viewMatrix.m11;
		modelViewMatrix.m12 = viewMatrix.m21;
		modelViewMatrix.m20 = viewMatrix.m02;
		modelViewMatrix.m21 = viewMatrix.m12;
		modelViewMatrix.m22 = viewMatrix.m22;
		Matrix4f.mul(viewMatrix, modelViewMatrix, modelViewMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotationZ), Maths.Z_AXIS, modelViewMatrix,
				modelViewMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotationX), Maths.Y_AXIS, modelViewMatrix, modelViewMatrix);
		float scale =super.getSize();
		Vector3f scaleVec = Vec3Pool.get(scale, scale, scale);
		Matrix4f.scale(scaleVec, modelViewMatrix, modelViewMatrix);
		Vec3Pool.release(scaleVec);
		return modelViewMatrix;
	}

}
