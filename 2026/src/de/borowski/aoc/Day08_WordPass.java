package de.borowski.aoc;

public class Day08_WordPass {

	// Test values
	/*
	static String seed = "abcde";
	static int passwordStart = 60;
	static int passwordLength = 8;
	 */

	// Values
	static String seed = "kjfvqbtp";
	static int passwordStart = 1506;
	static int passwordLength = 16;

	public static void main(String[] args) {

		int minLength = passwordStart + passwordLength;
		StringBuilder sb = new StringBuilder(seed);
		int idx = 1;
		do {
			String app = new StringBuilder(sb.substring(idx-1, 2*idx-1)).reverse().toString();
			sb.append(app);
			idx++;
		} while (sb.length() <= minLength);
		System.out.println("--------------------------------");
		System.out.println("Password : " + sb.substring(passwordStart-1, minLength-1));
	}

}
