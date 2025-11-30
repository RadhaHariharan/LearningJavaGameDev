package thinmatrix.lowPolyEngine.utils.containers;

import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.StateSerializer;
import thinmatrix.toolbox.readWrite.Writer;

public class IntContainer implements Container, Exportable {

	private int capacity;
	private int currentContents;

	public IntContainer(int capacity) {
		this.capacity = capacity;
	}

	public void setContents(int contents) {
		this.currentContents = Maths.clamp(contents, 0, capacity);
	}

	public int getCurrentContents() {
		return currentContents;
	}

	public void emptyContents() {
		this.currentContents = 0;
	}

	/**
	 * @return Number between 0-1 indicating how full this container is.
	 */
	@Override
	public float getFullness() {
		return (float)currentContents/capacity;
	}

	@Override
	public void setCapacity(int capacity) {
		this.capacity = capacity;
		this.currentContents = Maths.clamp(currentContents, 0, capacity);
	}

	@Override
	public int getCapacity() {
		return capacity;
	}

	public int getRemainingCapacity() {
		return capacity - currentContents;
	}

	@Override
	public boolean isEmpty() {
		return currentContents == 0;
	}

	@Override
	public boolean isFull() {
		return currentContents == capacity;
	}

	/**
	 * Try to add the given amount to the container. The container will not be overfilled.
	 * @param amount The amount to try to add to this container.
	 * @return The amount by which the contents have actually changed.
	 */
	public int increaseContents(int amount) {
		int oldAmount = currentContents;
		currentContents = Maths.clamp(currentContents + amount, 0, capacity);
		return currentContents - oldAmount;
	}

	//***************************SERIALIZING*************************

	@Override
	public StateSerializer getSerializer() {
		return new IntContainerSerializer();
	}

	private class IntContainerSerializer implements StateSerializer {

		@Override
		public void export(Writer writer) throws Exception {
			writer.writeInt(currentContents);
		}

		@Override
		public void loadState(Reader reader) throws Exception {
			currentContents = reader.readInt();
		}
	}
}
