package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day02_FulminatingFarmland {

	public static char[] waypoints = "roygbv".toCharArray();
	public static char[] program;

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day02_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day02.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				System.out.println(line);
				program = line.toCharArray();
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		int distance = 0;

		// Part 1
		for (int pc=0; pc<program.length; pc++) {
			for (int wc=1; wc<=waypoints.length; wc++) {
				if (waypoints[(wc + distance) % 6] == program[pc]) {
					distance += wc;
					break;
				}
			}
		}

		// Part 2

		System.out.println("--------------------------------");
		System.out.println("Distance : " + distance);
	}

}
