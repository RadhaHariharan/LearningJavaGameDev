package thinmatrix.toolbox.rng;

import thinmatrix.toolbox.math3d.Easing;
import thinmatrix.toolbox.math3d.Maths;

import java.util.Random;

public class Noise {
	
	private final int seed;
	
	public Noise() {
		this.seed = new Random().nextInt();
	}
	
	public Noise(int seed) {
		this.seed = seed;
	}
	
	/**Returns a random float between 0 and 1 based on the input value.
	 * @param input The input can be any integer.
	 * @return A random float between 0 and 1. The same input will always return the same output.
	 */
	public float noise(int input) {
		return 0.5f * (noiseSigned(input) + 1);
	}

	public float smoothNoise(float input){
		int intInput = (int) input;
		float fracInput = input - intInput;
		float v1 = noise(intInput);
		float v2 = noise(intInput + 1);
		return Maths.mix(v1, v2, Easing.smoothstep2(fracInput));
	}
	
	/**Returns a random float between -1 and 1, based on the input value.
	 * @param input
	 * @return
	 */
	public float noiseSigned(int input) {
		int hash = hashInt(input, seed);
		float minusOneToOne = (float)hash/Integer.MAX_VALUE; 
		return minusOneToOne;
	}
	
	/**
	 * @param x
	 * @param y
	 * @return - A random number between 0 and 1.
	 */
	public float noise(int x, int y) {
		int primeNumber = 198491317;
		return noise(x + primeNumber * y);
	}
	
	/**
	 * @param x
	 * @param y
	 * @return - A random number between -1 and 1.
	 */
	public float noiseSigned(int x, int y) {
		int primeNumber = 198491317;
		return noiseSigned(x + primeNumber * y);
	}
	
	public static int hashInt(int value, int seed) {
		int noise1 = 0xB5297A4D;
		int noise2 = 0x68E31DA4;
		int noise3 = 0x1B56C4E9;
		value *= noise1;
		value += seed;
		value ^= (value >>> 8);
		value += noise2;
		value ^= (value << 8);
		value *= noise3;
		value ^= (value >>> 8);
		return value;
	}

}
