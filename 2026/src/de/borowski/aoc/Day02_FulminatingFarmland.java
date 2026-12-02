package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day02_FulminatingFarmland {

	public static char[] waypoints = "roygbv".toCharArray();
	public static char[] program;
	public static int[] colorCount = {0,0,0,0,0,0};

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day02_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day02.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				program = line.toCharArray();
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Part 2 <- komplett auskommentieren, wenn nur Part 1 laufen soll
		countColors();
		int idx = 0;
		if (colorCount[0] > 0) {
			for (int x=0; x<colorCount[0]; x++) program[x + idx] = 'r';
			idx += colorCount[0];
		}
		if (colorCount[1] > 0) {
			for (int x=0; x<colorCount[1]; x++) program[x + idx] = 'v';
			idx += colorCount[1];
		}
		if (colorCount[2] > 0) {
			for (int x=0; x<colorCount[2]; x++) program[x + idx] = 'b';
			idx += colorCount[2];
		}
		if (colorCount[3] > 0) {
			for (int x=0; x<colorCount[3]; x++) program[x + idx] = 'g';
			idx += colorCount[3];
		}
		if (colorCount[4] > 0) {
			for (int x=0; x<colorCount[4]; x++) program[x + idx] = 'y';
			idx += colorCount[4];
		}
		if (colorCount[5] > 0) {
			for (int x=0; x<colorCount[5]; x++) program[x + idx] = 'o';
			idx += colorCount[5];
		}
		// <- bis hierher auskommentieren

		// Part 1
		int distance = 0;
		for (int pc=0; pc<program.length; pc++) {
			for (int wc=1; wc<=waypoints.length; wc++) {
				if (waypoints[(wc + distance) % 6] == program[pc]) {
					distance += wc;
					break;
				}
			}
		}

		System.out.println("--------------------------------");
		System.out.println("Distance : " + distance);
	}

	private static void countColors() {
        for (char c : program) {
            switch (c) {
                case 'r' -> colorCount[0]++;
                case 'o' -> colorCount[1]++;
                case 'y' -> colorCount[2]++;
                case 'g' -> colorCount[3]++;
                case 'b' -> colorCount[4]++;
                case 'v' -> colorCount[5]++;
            }
        }
	}

}
