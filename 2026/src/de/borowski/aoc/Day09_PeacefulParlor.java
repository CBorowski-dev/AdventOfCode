package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day09_PeacefulParlor {

	static int size = 140;
	static GridPart[][] mainboard= new GridPart[size+2][size+2];

	public static void main(String[] args) {
		BufferedReader reader;

		initArray();
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day09_testset.txt"));
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day09_testset2.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day09.txt"));
			String line = reader.readLine();
			int row = 1;
			while (line != null) {
				char[] c = line.toCharArray();
				for (int i=0; i<size; i++) {
					mainboard[row][i+1] = switch(c[i]) {
						case ('#') -> GridPart.GP_HASH;
						case ('.') -> GridPart.GP_EMPTY;
						case ('|') -> GridPart.GP_VER;
						case ('-') -> GridPart.GP_HOR;
						case ('F') -> GridPart.GP_F;
						case ('L') -> GridPart.GP_L;
						case ('J') -> GridPart.GP_J;
						case ('7') -> GridPart.GP_7;
                        default -> throw new IllegalStateException("Unexpected value: " + c[i]);
                    };
				}
				row++;
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		fillMainboard();
		System.out.println("--------------------------------");
		System.out.println("Print time : " + countMicroseconds());
	}

	private static long countMicroseconds() {
		long microseconds = 0;
		for (int y = 1; y < size+1; y++) {
			for (int x = 1; x < size+1; x++) {
				if (mainboard[y][x] != GridPart.GP_EMPTY || mainboard[y][x] != GridPart.GP_HASH) {
					microseconds += (1 + (y-1) + (x-1)* 1000L) * mainboard[y][x].printTime;
				}
			}
		}
		return microseconds;
	}

	private static void initArray() {
		for (int i=0; i<size+2; i++) {
			mainboard[0][i] = GridPart.GP_HASH;
			mainboard[size+1][i] = GridPart.GP_HASH;
			mainboard[i][0] = GridPart.GP_HASH;
			mainboard[i][size+1] = GridPart.GP_HASH;
		}
	}

	private static void fillMainboard() {
		boolean mainboardWasModified;
		do {
			mainboardWasModified = false;
			for (int y = 1; y < size+1; y++) {
				for (int x = 1; x < size+1; x++) {
					if (mainboard[y][x] == GridPart.GP_EMPTY && fillGridPosition(y, x)) mainboardWasModified = true;
				}
			}
			// ptintMainboard();
		} while (mainboardWasModified);
	}

	private static boolean fillGridPosition(int y, int x) {
		int possibilitiesCount = 0;
		GridPart gp = null;
		for (GridPart val : GridPart.values()) {
			if (val != GridPart.GP_EMPTY && val != GridPart.GP_HASH && getConnectionCount(val, y, x)) {
				possibilitiesCount++;
				gp = val;
			}
		}
		if (possibilitiesCount==1) {
			mainboard[y][x] = gp;
			return true;
		}
		return false;
	}

	private static boolean getConnectionCount(GridPart gp, int y, int x) {
		int connectionCountPositive = 0;
		connectionCountPositive += (gp.u && mainboard[y -1][x].d && mainboard[y -1][x] != GridPart.GP_EMPTY) ? 1 : 0;
		connectionCountPositive += (gp.r && mainboard[y][x +1].l && mainboard[y][x +1] != GridPart.GP_EMPTY) ? 1 : 0;
		connectionCountPositive += (gp.d && mainboard[y +1][x].u && mainboard[y +1][x] != GridPart.GP_EMPTY) ? 1 : 0;
		connectionCountPositive += (gp.l && mainboard[y][x -1].r && mainboard[y][x -1] != GridPart.GP_EMPTY) ? 1 : 0;

		int connectionCountNegative = 0;
		connectionCountNegative += (!gp.u && !mainboard[y -1][x].d) ? 1 : 0;
		connectionCountNegative += (!gp.r && !mainboard[y][x +1].l) ? 1 : 0;
		connectionCountNegative += (!gp.d && !mainboard[y +1][x].u) ? 1 : 0;
		connectionCountNegative += (!gp.l && !mainboard[y][x -1].r) ? 1 : 0;

		return connectionCountPositive >= 2 || connectionCountNegative >= 2;
	}

	private static void ptintMainboard() {
		for (int y = 1; y < size+1; y++) {
			for (int x = 1; x < size+1; x++) {
				System.out.print(mainboard[y][x].c);
			}
			System.out.println();
		}
		System.out.println("----------------------------------------------");
	}

	enum GridPart {
		GP_HASH(false, false, false, false, '#', 0),
		GP_HOR(false, true, false, true, '-', 3),
		GP_VER(true, false, true, false, '|', 2),
		GP_F(false, true, true, false,'F', 5),
		GP_L(true, true, false, false,'L', 11),
		GP_7(false, false, true, true,'7', 7),
		GP_J(true, false, false, true,'J', 13),
		GP_EMPTY(true, true, true, true,'.', 0);

		boolean u, r, d, l;
		char c;
		int printTime;
		GridPart(boolean u, boolean r, boolean d, boolean l, char c, int printTime) {
			this.u = u;
			this.r = r;
			this.d = d;
			this.l = l;
			this.c = c;
			this.printTime = printTime;
		}

		public boolean canConnectToLeft(GridPart gp) {
			return gp.r && this.l;
		}
		public boolean canConnectToRight(GridPart gp) {
			return gp.l && this.r;
		}
		public boolean canConnectToUp(GridPart gp) {
			return gp.d && this.u;
		}
		public boolean canConnectToDown(GridPart gp) {
			return gp.u && this.d;
		}
	}
}
