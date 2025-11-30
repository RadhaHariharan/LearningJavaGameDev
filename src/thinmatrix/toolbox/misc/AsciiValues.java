package thinmatrix.toolbox.misc;

public class AsciiValues {
	
	public static final int ENTER = 13;
	public static final int BACK = 8;
	public static final int SPACE = 32;

	public static boolean isLetter(int ascii) {
		return (ascii >= 65 && ascii <= 90) || (ascii >= 97 && ascii <= 122);
	}

	public static boolean isNumber(int ascii) {
		return (ascii >= 48 && ascii <= 57);
	}

}
