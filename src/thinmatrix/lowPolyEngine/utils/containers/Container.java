package thinmatrix.lowPolyEngine.utils.containers;

public interface Container {

	float getFullness();

	void setCapacity(int capacity);

	/**
	 * Returns the capacity of the container.
	 *
	 * @return the capacity of the container
	 */
	int getCapacity();

	/**
	 * Checks if the container is full.
	 *
	 * @return true if the container is full, false otherwise
	 */
	boolean isFull();

	/**
	 * Checks if the container is empty.
	 *
	 * @return true if the container is empty, false otherwise
	 */
	boolean isEmpty();


}
