package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day03_FoggyForest {

	public static int size = 141; // 141
	public static char[][] forest = new char[size][size];

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day03_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day03.txt"));
			String line = reader.readLine();

			int row = 0;
			while (line != null) {
				// System.out.println(line);
				char[] col = line.toCharArray();
				forest[row] = col;
				row++;
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		int squareCount = 0;
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				int length = size - row;
				if (col > row) {
					length = size - col;
				}
				if (forest[row][col]=='#') {
					// Part 1
					for (int l=length-1; l>0; l--) {
						squareCount += (checkSquare(row, col, l) ? 1 : 0);
					}
					// Part 2
					squareCount += checkRotationSquares(row, col);
				}
			}
		}

		System.out.println("--------------------------------");
		System.out.println("Count : " + squareCount);
	}

	private static boolean checkSquare(int row, int col, int l) {
		return  forest[row][col+l]=='#' &&
				forest[row+l][col+l]=='#' &&
				forest[row+l][col]=='#';
	}

	private static int checkRotationSquares(int row, int col) {
		int rotationSquareCount = 0;

		for (int y=row+1; y<size; y++) {
			for (int x=col+1; x<size; x++) {
				int x_diff = x-col; int y_diff = y-row;
				int col2 = x-y_diff; int row2 = y+x_diff;
				if (col2<0 || row2 >= size) continue;
				int col3 = col-y_diff; int row3 = row+x_diff;
				if (col3<0 || row3>=size) continue;
				rotationSquareCount += (forest[y][x]=='#' && forest[row2][col2]=='#'&& forest[row3][col3]=='#') ? 1 : 0;
			}
		}

		return rotationSquareCount;
	}

}
