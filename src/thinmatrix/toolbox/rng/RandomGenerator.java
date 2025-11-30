package thinmatrix.toolbox.rng;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomGenerator {

	private final Random random;

	public RandomGenerator() {
		this.random = new Random();
	}

	public RandomGenerator(int seed) {
		this.random = new Random(seed);
	}

	public <T> T randElement(T[] array) {
		return array[randInt(array.length)];
	}

	public <T> T randElement(List<T> list) {
		return list.get(randInt(list.size()));
	}

	public <T> List<T> randSubset(List<T> list, int subsetSize) {
		if (subsetSize > list.size())
			throw new IllegalArgumentException("Subset size cannot be greater than the list size");
		List<T> copyList = new ArrayList<>(list);
		Collections.shuffle(copyList);
		return copyList.subList(0, subsetSize);
	}

	/**Takes in a list and returns a random subset of that list in a random order in the provided array.
	 * @param list The original list.
	 * @param subsetOutput Where the random subset of the list should be stored. The subset will fill this array. The array cannot be larger than the original list.
	 * @param <T> The type of object stored in the list.
	 * @return The array that was passed in as a parameter, now containing the subset.
	 */
	public <T> T[] randSubset(List<T> list, T[] subsetOutput) {
		if (subsetOutput.length > list.size())
			throw new IllegalArgumentException("Subset size cannot be greater than the list size");
		List<T> shuffledList = new ArrayList<>(list);
		Collections.shuffle(shuffledList);
		for(int i=0;i<subsetOutput.length;i++){
			subsetOutput[i] = shuffledList.get(i);
		}
		return subsetOutput;
	}

	/**
	 * Random integer between 0 and the max (exclusive). Therefore, you can get a random element in an array like this:
	 * <br>
	 * <code>array[randInt(array.length)]</code>
	 * <br>
	 *
	 * @param max The maximum value (excluded).
	 * @return A random integer between 0 and max (exclusive).
	 */
	public int randInt(int max) {
		return random.nextInt(max);
	}

	/**
	 * @param max           The maximum value (excluded). I.e. the number of possible choices.
	 * @param previousValue The previously generated value that will definitely not be generated this time. Should be
	 *                      between 0 and less than max. But if not then it is assumed that the previous value is
	 *                      invalid, and a normal randInt is returned.
	 * @return A new random integer, between 0 and max (exclusive), that is not equal to the previous value.
	 */
	public int randNewInt(int max, int previousValue) {
		if (previousValue < 0 || previousValue >= max) {
			return randInt(max);
		}

		return (previousValue + 1 + randInt(max - 1)) % max;
	}

	/**
	 * @return Random float between 0 and 1 (exclusive).
	 */
	public float randFloat() {
		return random.nextFloat();
	}

	/**
	 * @param averageValue The average value.
	 * @param variance     The maximum distance from the average value.
	 * @return The original value +/- variance.
	 */
	public float varyFloat(float averageValue, float variance) {
		return (averageValue - variance) + randFloat(2 * variance);
	}

	/**
	 * @param averageValue The average value.
	 * @param varianceFactor     The maximum distance from the average value, as a percentage of the average value. e.g. 0.2 means a maximum 20% variance.
	 * @return The original value +/- variance.
	 */
	public float varyFloatByPercent(float averageValue, float varianceFactor) {
		float variance = averageValue * varianceFactor;
		return (averageValue - variance) + randFloat(2 * variance);
	}

	public byte[] randBytes(int count) {
		byte[] bytes = new byte[count];
		random.nextBytes(bytes);
		return bytes;
	}

	public float triangularRand(float lowest, float highest, float mode) {
		float u = random.nextFloat();

		if (u < (mode - lowest) / (highest - lowest)) {
			return (float) (lowest + Math.sqrt(u * (highest - lowest) * (mode - lowest)));
		} else {
			return (float) (highest - Math.sqrt((1 - u) * (highest - lowest) * (highest - mode)));
		}
	}

	public int triangularRandInt(int lowest, int highest, int mode) {
		return Math.round(triangularRand((float) lowest, (float) highest, (float) mode));
	}

	public Colour randomColour() {
		float r = random.nextFloat();
		float g = random.nextFloat();
		float b = random.nextFloat();
		return new Colour(r, g, b);
	}

	/**
	 * Random float between 0 and max.
	 *
	 * @param max
	 * @return
	 */
	public float randFloat(float max) {
		return random.nextFloat() * max;
	}

	public float randDegrees() {
		return randFloat(360);
	}

	/**
	 * The result is capped at 0.
	 *
	 * @param mean                    - The average value.
	 * @param standardDeviationFactor - 70% will be within one std either side of the mean. 95% within 2 and 99.7%
	 *                                within 3.
	 * @return A random float, with a gaussian distribution.
	 */
	public float randomGauss(float mean, float standardDeviationFactor) {
		float gauss = (float) random.nextGaussian();
		float standardDeviation = mean * standardDeviationFactor;
		float value = gauss * standardDeviation + mean;
		return Math.max(value, 0);
	}

	public float randFloatBetween(float min, float max) {
		float range = max - min;
		return min + randFloat(range);
	}

	public Vector2f randUnitVec2() {
		return randUnitVec2(null);
	}

	public Vector2f randUnitVec2(Vector2f result) {
		result = result == null ? new Vector2f() : result;
		float angle = randFloat((float) (2 * Math.PI));
		result.set((float) Math.cos(angle), (float) Math.sin(angle));
		return result;
	}

	public Vector2f randDirectionVec2(float scale) {
		Vector2f vec = randUnitVec2();
		vec.scale(scale);
		return vec;
	}

	/**
	 * @param maxX
	 * @param maxY
	 * @return - A random vec2, where the x value is between 0 and maxX and the y value between 0 and maxY.
	 */
	public Vector2f randVec2(float maxX, float maxY) {
		return new Vector2f(randFloat(maxX), randFloat(maxY));
	}

	public Vector3f generateRandomUnitVector() {
		return generateRandomUnitVector(null);
	}

	public Vector3f generateRandomUnitVector(Vector3f dest) {
		Vector3f result = dest == null ? new Vector3f() : dest;
		float theta = (float) (randFloat() * 2f * Math.PI);
		result.z = (randFloat() * 2) - 1;
		float rootOneMinusZSquared = (float) Math.sqrt(1 - result.z * result.z);
		result.x = (float) (rootOneMinusZSquared * Math.cos(theta));
		result.y = (float) (rootOneMinusZSquared * Math.sin(theta));
		return result;
	}

	public Vector3f randomPointInElipsoid(float xRadius, float yRadius, float zRadius, Vector3f dest) {
		Vector3f point = dest == null ? new Vector3f() : dest;
		point = generateRandomUnitVector(point);
		float disFromCenter = (float) (Math.cbrt(Maths.RAND.randFloat()));
		point.x *= xRadius * disFromCenter;
		point.y *= yRadius * disFromCenter;
		point.z *= zRadius * disFromCenter;
		return point;
	}

	/**
	 * @param x Position of left side
	 * @param y Position of top side
	 * @param width Width of rectangle
	 * @param height Height of rectangle
	 * @return A random position within the rectangle defined by the input parameters.
	 */
	public Vector2f randPosInRectangle(float x, float y, float width, float height) {
		return new Vector2f(randFloatBetween(x, x + width), randFloatBetween(y, y + height));
	}

	/**Returns a random position within a rectangle centered on the input center position.
	 * @param centerX The center x position of the rectangle.
	 * @param centerY The center y position of the rectangle.
	 * @param width The full width of the rectangle.
	 * @param height The full height of the rectangle.
	 * @return A random 2d position within the rectangle.
	 */
	public Vector2f randPosInCenteredRectangle(float centerX, float centerY, float width, float height) {
		float minX = centerX - width / 2f;
		float minY = centerY - height / 2f;
		return randPosInRectangle(minX, minY, width, height);
	}

	public Vector2f randVec2Between(float minX, float maxX, float minY, float maxY) {
		return new Vector2f(randFloatBetween(minX, maxX), randFloatBetween(minY, maxY));
	}

	public boolean randBoolean() {
		return random.nextBoolean();
	}

	public float randFloat(float base, float extra) {
		return base + randFloat(extra);
	}

	/**
	 * Rounds the input number up or down to the nearest integer. The chance of it rounding up is directly proportional
	 * to the decimal part of the input.
	 *
	 * @param input A number.
	 * @return The rounded number, either up or down.
	 */
	public int roundBasedOnChance(float input) {
		int output = (int) input;
		if (Maths.RAND.takeChance(input - output)) {
			output++;
		}
		return output;
	}

	/**
	 * Random integer between a and b (inclusive).
	 *
	 * @param a
	 * @param b
	 * @return
	 */
	public int randIntBetween(int a, int b) {
		if(a > b)
			throw new IllegalArgumentException("The first input cannot be larger than the second.");
		int max = 1 + (b - a);
		return a + random.nextInt(max);
	}

	public boolean takeChance(float chance) {
		return random.nextFloat() < chance;
	}

}
