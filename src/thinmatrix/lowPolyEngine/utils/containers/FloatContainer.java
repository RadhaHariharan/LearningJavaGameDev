package thinmatrix.lowPolyEngine.utils.containers;

import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public class FloatContainer implements Container, Exportable {

	private float capacity;
	private float contents;

	public FloatContainer(float capacity) {
		this.capacity = capacity;
	}

	public float getContents() {
		return contents;
	}

	@Override
	public boolean isEmpty() {
		return contents == 0;
	}

	@Override
	public boolean isFull() {
		return contents == capacity;
	}

	public void setContents(float newContents) {
		this.contents = Maths.clamp(newContents, 0, capacity);
	}

	@Override
	public float getFullness() {
		return contents / capacity;
	}

	@Override
	public void setCapacity(int capacity) {
		this.capacity = capacity;
		this.contents = Maths.clamp(contents, 0, capacity);
	}

	@Override
	public int getCapacity() {
		return (int) capacity;
	}

	/**
	 * Fills the container up to its capacity.
	 *
	 * @return The amount by which the container was filled up.
	 */
	public float fillUp() {
		float oldContents = contents;
		this.contents = capacity;
		return contents - oldContents;
	}

	public void emptyContents() {
		this.contents = 0;
	}

	/**
	 * @param amount - The amount to try to add to this container.
	 * @return The amount by which the contents have changed.
	 */
	public float increaseContents(float amount) {
		float oldAmount = contents;
		contents = Maths.clamp(contents + amount, 0, capacity);
		return contents - oldAmount;
	}

	/**
	 * Attempts to decrease the contents of the container by the specified amount. If the amount is greater than the
	 * current contents, the contents will be set to 0.
	 *
	 * @param amount the amount to try and decrease the contents by.
	 * @return the amount by which the contents have actually decreased (e.g. returning 4.5 means the contents decreased by 4.5).
	 */
	public float decreaseContents(float amount) {
		return -increaseContents(-amount);
	}

	public StateSerializer getSerializer() {
		return new FloatContainerSerializer();
	}

	private class FloatContainerSerializer implements StateSerializer {

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeFloat(contents);
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			contents = reader.readFloat();
		}
	}

}
