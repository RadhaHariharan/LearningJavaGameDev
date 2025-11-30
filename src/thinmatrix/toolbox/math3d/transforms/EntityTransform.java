package thinmatrix.toolbox.math3d.transforms;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Serializer;
import thinmatrix.toolbox.readWrite.Writer;

import java.util.HashSet;
import java.util.Set;

public class EntityTransform extends Transform implements Exportable{
	//TODO needs rethinking, especially scale stuff
	
	private final Vector3f mainScale = new Vector3f(1,1,1);
	private boolean uniformScale = true;
	private float animationScale = 1;//TODO could use a modifier system
	//NOTE that animationScale isn't serialized
	
	private Set<TransformListener> listeners = null;

	public EntityTransform() {
		super();
	}

	public EntityTransform(float x, float y, float z, float scale) {
		super(x, y, z, scale);
		this.mainScale.set(scale, scale, scale);
	}
	
	public EntityTransform(float x, float y, float z, float rot, float scale) {
		super(x, y, z, rot, scale);
		this.mainScale.set(scale, scale, scale);
	}

	public EntityTransform(Vector3f pos, float rot, float scale) {
		super(pos, rot, scale);
		this.mainScale.set(scale, scale, scale);
	}

	public EntityTransform(float x, float y, float z) {
		super(x, y, z);
	}

	public EntityTransform(float x, float z) {
		super(x, z);
	}
	
	public EntityTransform(Transform transform) {
		super(transform);
		this.mainScale.set(transform.getScaleVector());
		this.uniformScale = transform.isUniformScale();
	}
	
	public float getMainScale() {
		if(uniformScale)
			return mainScale.x;
		return Math.max(mainScale.x, Math.max(mainScale.y, mainScale.z));
	}
	
	public float getAnimationScale() {
		return animationScale;
	}
	
	public void setAnimationScale(float scale) {
		this.animationScale = scale;
		super.setScale(mainScale, animationScale);
		fireEvent(TransformChangeEvent.newAnimScaleChange());
	}

	@Override
	public void setScale(Vector3f scale) {
		this.mainScale.set(scale);
		this.uniformScale = scale.x == scale.y && scale.y == scale.z;
		super.setScale(scale, animationScale);
		fireEvent(TransformChangeEvent.newMainScaleChange());
	}

	@Override
	public void setScale(float scale) {
		this.uniformScale = true;
		this.mainScale.set(scale, scale, scale);
		super.setScale(mainScale.x * animationScale);
		fireEvent(TransformChangeEvent.newMainScaleChange());
	}
	
	@Override
	public void setPitch(float pitch) {
		super.setPitch(pitch);
		fireEvent(TransformChangeEvent.newRotChange());
	}

	@Override
	public void setRoll(float roll) {
		super.setRoll(roll);
		fireEvent(TransformChangeEvent.newRotChange());
	}

	@Override
	public void setRotation(float rotX, float rotY, float rotZ) {
		super.setRotation(rotX, rotY, rotZ);
		fireEvent(TransformChangeEvent.newRotChange());
	}

	@Override
	public void setPosition(float x, float y, float z) {
		super.setPosition(x, y, z);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setScaleX(float scaleX) {
		this.mainScale.x = scaleX;
		this.uniformScale = false;
		super.setScaleX(scaleX * animationScale);
		fireEvent(TransformChangeEvent.newMainScaleChange());
	}

	@Override
	public void setScaleY(float scaleY) {
		this.mainScale.y = scaleY;
		this.uniformScale = false;
		super.setScaleY(scaleY * animationScale);
		fireEvent(TransformChangeEvent.newMainScaleChange());
	}

	@Override
	public void setScaleZ(float scaleZ) {
		this.mainScale.z = scaleZ;
		this.uniformScale = false;
		super.setScaleZ(scaleZ * animationScale);
		fireEvent(TransformChangeEvent.newMainScaleChange());
	}

	@Override
	public void setPosition(Vector3f pos) {
		super.setPosition(pos);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void increasePosition(float dx, float dy, float dz) {
		super.increasePosition(dx, dy, dz);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void reset() {
		super.reset();
		this.mainScale.set(1, 1, 1);
		this.animationScale = 1;
		this.uniformScale = true;
		fireEvent(TransformChangeEvent.newFullChange());
	}

	@Override
	public void setPosRotScale(float x, float y, float z, float rotY, float scale) {
		super.setPosition(x, y, z);
		super.setRotation(rotY);
		this.mainScale.set(scale, scale, scale);
		this.uniformScale = true;
		super.setScale(mainScale.x * animationScale);
		fireEvent(TransformChangeEvent.newPosRotScaleChange());
	}

	@Override
	public void increasePosition(Vector2f velocity, float deltaTime) {
		super.increasePosition(velocity, deltaTime);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setPosition(float x, float z) {
		super.setPosition(x, z);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setPosRot(float x, float z, float rotY) {
		super.setPosRot(x, z, rotY);
		fireEvent(TransformChangeEvent.newPosRotChange());
	}

	@Override
	public void setX(float x) {
		super.setX(x);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setY(float y) {
		super.setY(y);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setZ(float z) {
		super.setZ(z);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setHeight(float y) {
		super.setHeight(y);
		fireEvent(TransformChangeEvent.newPosChange());
	}

	@Override
	public void setRotation(float rotation) {
		super.setRotation(rotation);
		fireEvent(TransformChangeEvent.newRotChange());
	}

	@Override
	public void copyPosRotScale(Transform transform) {
		super.copyPosRotScale(transform);
		this.mainScale.set(transform.getScaleVector());
		this.uniformScale = transform.isUniformScale();
		super.setScale(mainScale, animationScale);
		fireEvent(TransformChangeEvent.newFullChange());
	}

	public void addChangeListener(TransformListener listener) {
		if(listeners == null) {
			listeners = new HashSet<>();
		}
		listeners.add(listener);
	}
	
	public void removeListener(TransformListener listener) {
		if(listeners == null)
			return;
		listeners.remove(listener);
	}
	
	private void fireEvent(TransformChangeEvent event) {
		if(listeners == null)
			return;
		for(TransformListener listener : listeners) {
			listener.onTransformChange(event);
		}
	}
	
	@Override
	public Serializer getSerializer() {
		return new EntityTransformSerializer(this);
	}
	
	public static class EntityTransformSerializer implements Serializer{

		private final EntityTransform transform;
		
		private EntityTransformSerializer(EntityTransform transform) {
			this.transform = transform;
		}
		
		@Override
		public void export(Writer writer) throws Exception {
			writer.writeVec3(transform.getPosition());
			writer.writeFloat(transform.getRotY());
			writer.writeFloat(transform.mainScale.x);
			if(!transform.uniformScale){
				System.err.println("Warning: EntityTransform has non-uniform scale. This is not supported by the EntityTransformSerializer.");
			}
		}
		
		public static EntityTransform load(Reader reader)throws Exception{
			Vector3f position = reader.readVec3();
			float rotY = reader.readFloat();
			float scale = reader.readFloat();
			return new EntityTransform(position, rotY, scale);
		}
		
	}
	
	public interface TransformListener{
		
		void onTransformChange(TransformChangeEvent event);
		
	}

	
}
