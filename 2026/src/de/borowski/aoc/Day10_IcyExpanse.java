package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day10_IcyExpanse {

	static List<char[]> region = new ArrayList<>();
	static List<Cooridinate> coordinates = new ArrayList<>();
	static int x_size, y_size;
	static int instructionCount = Integer.MAX_VALUE;

	public static void main(String[] args) {
		BufferedReader reader;
		long instructionsMult = 1;

		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day10_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day10.txt"));
			String line = reader.readLine();
			do {
				int instructions = 0;
				while (line != null && line.trim().length() > 1) {
					char[] c = line.toCharArray();
					region.add(c);
					// read next line
					line = reader.readLine();
				}
				y_size = region.size();
				x_size = region.getFirst().length;
				extractRobotCoordinates();
				for (Cooridinate c : coordinates) {
					searchShelter(c, 0);
					instructions += instructionCount;
					instructionCount = Integer.MAX_VALUE;
				}
				System.out.println(coordinates.size() + " -> " + instructions);
				instructionsMult *= instructions;
				// Clear all data
				region.clear();
				coordinates.clear();
				line = reader.readLine();
			} while(line != null);
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println("--------------------------------");
		System.out.println("Instructions count : " + instructionsMult); // 195035136 too low
	}

	private static void searchShelter(Cooridinate c, int instCount) {
		// System.out.println(c.y + "|"+c.x);
		if (region.get(c.y)[c.x] == 'X') return;
		if (foundShelter(c) && instructionCount>instCount) {
			instructionCount = instCount;
			return;
		}
		region.get(c.y)[c.x] = 'X';
		if (c.y>1 && isPossibleWay(c.y-1, c.x)) searchShelter(new Cooridinate(c.y-1, c.x), instCount+1);
		if (c.x<x_size-1 && isPossibleWay(c.y, c.x+1)) searchShelter(new Cooridinate(c.y, c.x+1), instCount+1);
		if (c.y<y_size-1 && isPossibleWay(c.y+1, c.x)) searchShelter(new Cooridinate(c.y+1, c.x), instCount+1);
		if (c.x>1 && isPossibleWay(c.y, c.x-1)) searchShelter(new Cooridinate(c.y, c.x-1), instCount+1);
		region.get(c.y)[c.x] = '.';
	}

	private static boolean isPossibleWay(int y, int x) {
		return region.get(y)[x] != '#';
	}

	private static boolean foundShelter(Cooridinate c) {
		return region.get(c.y)[c.x] == 'S';
	}

	private static void extractRobotCoordinates() {
		int y = 0;
		for (char[] line : region) {
			for (int x=0; x<line.length; x++) {
				if (line[x] == '@') {
					coordinates.add(new Cooridinate(y, x));
					line[x] = '.';
				}
			}
			y++;
		}
	}

	record Cooridinate(int y, int x) {}
}
