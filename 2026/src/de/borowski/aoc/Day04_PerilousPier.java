package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day04_PerilousPier {

	static List<String> barcodes = new ArrayList<>();

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day04_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day04.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				barcodes.add(line);
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// Part 1
		int totalNumberOfInstructions = 0;
		for (String bc: barcodes) {
			totalNumberOfInstructions += determineInstructionCount(bc.toCharArray());
		}
		System.out.println("--------------------------------");
		System.out.println("Part 1: Total number of instructions : " + totalNumberOfInstructions);

		// Part 2
		StringBuffer barcode = new StringBuffer();
		for (String bc : barcodes) barcode.append(bc);
		System.out.println("--------------------------------");
		System.out.println("Part 2: Total number of instructions : " + determineInstructionCount(barcode.toString().toCharArray()));

	}

	private static int determineInstructionCount(char[] bc) {
		int instructionCount = 1;
		boolean found;

		loop1: for (int ic = 1; ic <= bc.length; ic++) { // bestimmt die Länge des Musters: 2, 3, ...
			found = true;
			loop2: for (int idx = 0; idx < ic; idx++) {
				int idxt = idx;
				char testChar = '?';
				while (idxt < bc.length) {
					if (testChar=='?' && bc[idxt]!='?') testChar = bc[idxt];
					if (testChar!='?' && bc[idxt]!='?' && testChar!=bc[idxt]) {
						found = false;
						break loop2;
					}
					idxt += ic;
				}
			}
			if (found) {
				instructionCount = ic;
				break loop1;
			}
		}
		return instructionCount;
	}

}
