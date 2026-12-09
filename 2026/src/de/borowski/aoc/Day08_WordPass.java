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
		long minLength = passwordStart + passwordLength + 100000000000000l;
		StringBuilder sbFrom = new StringBuilder(seed);
		String sbTo = null, sbToPrev;

		int idx = 1;
		long currentStartIndex = 0;
		do {
			currentStartIndex += idx;
			String app = new StringBuilder(sbFrom.substring(0, idx)).reverse().toString();
			if (sbFrom.length() < (14142136 + seed.length())) {
				sbFrom.append(app);
			}
			sbFrom.deleteCharAt(0);
			sbToPrev = sbTo;
			sbTo = app;
			// System.out.println(sbTo);
			idx++;
			if (currentStartIndex % 1000 == 0) System.out.println(currentStartIndex);
		} while ((currentStartIndex+seed.length() )<= minLength);
		String strBuffer = sbToPrev + sbTo;
		System.out.println("--------------------------------");
		int startPassword = passwordStart - seed.length();
		int startSbTo = (int) (currentStartIndex - (long)idx + 1);
		System.out.println("Password : " + sbTo.substring(startPassword-startSbTo-1, startPassword-startSbTo+passwordLength-1));
	}

}
