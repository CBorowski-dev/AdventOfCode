package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day07_LavaFlows {

	public static Map<String, CoordinateNode> nodes = new HashMap<>();

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day07_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day07.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				addToNodes(line);
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("--------------------------------");
		System.out.println("SHOVEL is at " + nodes.get("SHOVEL").getCoordinate());

	}

	private static void addToNodes(String line) {
		if (line.indexOf("is at") > 0) {
			// AbsolutCoordinateNode
			// A is at 10606,13707
			String[] parts = line.split(" ");
			String name = parts[0];
			parts = parts[3].split(",");
			CoordinateNode cn = new AbsolutCoordinateNode(new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
			nodes.put(name, cn);
			return;
		}
		if (line.indexOf("between") > 0) {
			// MiddleCoordinateNode
			// D is between E and B
			String[] parts = line.split(" ");
			String name = parts[0];
			String cnId1 = parts[3];
			String cnId2 = parts[5];
			CoordinateNode cn = new MiddleCoordinateNode(cnId1, cnId2);
			nodes.put(name, cn);
			return;
		}
		if (line.indexOf("is") > 0) {
			// AdditionCoordinateNode
			// B is +17,-161 from A
			String[] parts = line.split(" ");
			String name = parts[0];
			String cnId = parts[4];
			parts = parts[2].split(",");
			int x = Integer.parseInt(parts[0]);
			int y = Integer.parseInt(parts[1]);
			CoordinateNode cn = new AdditionCoordinateNode(cnId, x, y);
			nodes.put(name, cn);
		}
	}

	static record Coordinate(int x, int y) {
		@Override
		public String toString() {
			return "Coordinate : " + x + "," + y;
		}
	}

	interface CoordinateNode {
		Coordinate getCoordinate();
	}

	static class AbsolutCoordinateNode implements CoordinateNode {
		Coordinate c;

		public AbsolutCoordinateNode(Coordinate c) {
			this.c = c;
		}

		@Override
		public Coordinate getCoordinate() {
			return c;
		}
	}

	static class MiddleCoordinateNode implements CoordinateNode {
		String cnOneId;
		String cnTwoId;
		public MiddleCoordinateNode(String cnOneId, String cnTwoId) {
			this.cnOneId = cnOneId;
			this.cnTwoId = cnTwoId;
		}

		@Override
		public Coordinate getCoordinate() {
			Coordinate c1 = nodes.get(cnOneId).getCoordinate();
			Coordinate c2 = nodes.get(cnTwoId).getCoordinate();
			return new Coordinate((c1.x+c2.x)/2, (c1.y+c2.y)/2);
		}
	}

	static class AdditionCoordinateNode implements CoordinateNode {
		String cnId;
		int x, y;
		public AdditionCoordinateNode(String cnId, int x, int y) {
			this.cnId = cnId;
			this.x = x;
			this.y = y;
		}

		@Override
		public Coordinate getCoordinate() {
			Coordinate c1 = nodes.get(cnId).getCoordinate();
			return new Coordinate(c1.x+x, c1.y+y);
		}
	}

}
