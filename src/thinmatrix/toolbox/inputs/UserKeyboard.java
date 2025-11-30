package thinmatrix.toolbox.inputs;

import org.lwjgl.util.vector.Vector3f;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class UserKeyboard {

	private BufferedReader keyboard;

	public UserKeyboard() {
		InputStreamReader in = new InputStreamReader(System.in);
		keyboard = new BufferedReader(in);
	}

	public String getResponse() {
		String response = null;
		try {
			response = keyboard.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return response;
	}

	public String getResponse(String message) {
		System.out.print(message);
		String response = null;
		try {
			response = keyboard.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return response;
	}

	public int getNumber() {
		int number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Integer.parseInt(response);
				break;
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a number: ");
			}
		}
		return number;
	}

	public int getNumber(int maxAcceptableInt) {
		int number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Integer.parseInt(response);
				if (number > maxAcceptableInt) {
					System.out.print("Please enter a number between 0 and " + maxAcceptableInt + ": ");
				} else {
					break;
				}
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a number: ");
			}
		}
		return number;
	}

	public int getNumber(String message) {
		System.out.print(message);
		int number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Integer.parseInt(response);
				break;
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a number: ");
			}
		}
		return number;
	}

	public int getNumberLessThan(int max) {
		int number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Integer.parseInt(response);
				if (number <= max) {
					break;
				} else {
					System.out.print("Enter a number less than " + max + " please: ");
				}
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a number: ");
			}
		}
		return number;
	}

	public float getFloat() {
		float number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Float.parseFloat(response);
				break;
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a float: ");
			}
		}
		return number;
	}

	public float getFloat(String message) {
		System.out.print(message);
		float number;
		while (true) {
			try {
				String response = keyboard.readLine();
				number = Float.parseFloat(response);
				break;
			} catch (NumberFormatException | IOException e) {
				System.out.print("Please just enter a float: ");
			}
		}
		return number;
	}

	public Vector3f getVector() {
		System.out.println("x:");
		float x = getFloat();
		System.out.println("y:");
		float y = getFloat();
		System.out.println("z:");
		float z = getFloat();
		return new Vector3f(x, y, z);
	}

	public boolean getYesOrNo(String message){
		System.out.println(message);
		return getYesOrNo();
	}

	public boolean getYesOrNo() {
		boolean answer;
		while (true) {
			try {
				String response = keyboard.readLine();
				if (response.equals("y")) {
					answer = true;
					break;
				} else if (response.equals("n")) {
					answer = false;
					break;
				} else {
					System.out.print("Just type y or n: ");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return answer;
	}

}
