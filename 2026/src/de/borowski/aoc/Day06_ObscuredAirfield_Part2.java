package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Day06_ObscuredAirfield_Part2 {

	public static Map<Integer, Node> nodes = new HashMap<>();
	public static Map<Integer, Position> positions;

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day06_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day06.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				String[] parts = line.split("-");
				int nodeNr = Integer.parseInt(parts[0]);
				parts = parts[1].split(",");
				Node node = nodes.get(nodeNr);
				if (node == null) {
					node = new Node(nodeNr);
				}
				for (String s : parts) {
					int neighborId = Integer.parseInt(s);
					node.addNeighborId(neighborId);
					createNeighborNodes(neighborId, nodeNr);
				}
				nodes.put(nodeNr, node);
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Part 2
		positions = computeGridPositions(nodes, findCornerID(), 41, 41);

		System.out.println("--------------------------------");
		Position pos = positions.get(1);
		System.out.println("Knoten 1: [" + pos.row() + ", " + pos.col() + "]");
		pos = positions.get(2);
		System.out.println("Knoten 2: [" + pos.row() + ", " + pos.col() + "]");
		pos = positions.get(3);
		System.out.println("Knoten 3: [" + pos.row() + ", " + pos.col() + "]");
		pos = positions.get(2026);
		System.out.println("Knoten 2026: [" + pos.row() + ", " + pos.col() + "]");
	}

	public static Map<Integer, Position> computeGridPositions(
			Map<Integer, Node> nodes, int cornerId, int rows, int cols) {

		Node cornerNode = nodes.get(cornerId);
		if (cornerNode == null) {
			throw new IllegalArgumentException("Eckknoten nicht gefunden: " + cornerId);
		}
		if (cornerNode.neighborNodeIds.size() != 2) {
			throw new IllegalArgumentException(
					"Knoten " + cornerId + " ist kein Eckknoten (hat " + cornerNode.neighborNodeIds.size() + " Nachbarn)."
			);
		}

		Map<Integer, Position> idToPos = new HashMap<>();
		Position[][] grid = new Position[rows][cols];
		int[][] gridIds = new int[rows][cols];

		// 1. Ecke auf (0, 0) und ihre zwei Nachbarn auf (0, 1) und (1, 0) legen
		place(0, 0, cornerId, idToPos, grid, gridIds);

		List<Integer> cornerNeighbors = new ArrayList<>(cornerNode.neighborNodeIds);
		Collections.sort(cornerNeighbors);
		place(0, 1, cornerNeighbors.get(0), idToPos, grid, gridIds);
		place(1, 0, cornerNeighbors.get(1), idToPos, grid, gridIds);

		// 2. Oberste Zeile (r = 0) und linke Spalte (c = 0) fortschreiben
		for (int c = 1; c < cols - 1; c++) {
			int curr = gridIds[0][c];
			int prev = gridIds[0][c - 1];

			// Falls (1, c) noch nicht gesetzt ist, über gemeinsames Quadrat (0,c-1)-(0,c)-(1,c-1)-(1,c) bestimmen
			Integer below = (gridIds[1][c] != 0) ? gridIds[1][c] : null;
			if (below == null && gridIds[1][c - 1] != 0) {
				below = findCommonNeighbor(nodes, curr, gridIds[1][c - 1], Set.of(prev));
				if (below != null) {
					place(1, c, below, idToPos, grid, gridIds);
				}
			}

			Set<Integer> excluded = new HashSet<>();
			excluded.add(prev);
			if (below != null) {
				excluded.add(below);
			}

			int nextRight = findSingleNeighborExcluding(nodes, curr, excluded);
			place(0, c + 1, nextRight, idToPos, grid, gridIds);
		}

		for (int r = 1; r < rows - 1; r++) {
			int curr = gridIds[r][0];
			int prev = gridIds[r - 1][0];

			// Falls (r, 1) noch nicht gesetzt ist, über gemeinsames Quadrat (r-1,0)-(r,0)-(r-1,1)-(r,1) bestimmen
			Integer right = (gridIds[r][1] != 0) ? gridIds[r][1] : null;
			if (right == null && gridIds[r - 1][1] != 0) {
				right = findCommonNeighbor(nodes, curr, gridIds[r - 1][1], Set.of(prev));
				if (right != null) {
					place(r, 1, right, idToPos, grid, gridIds);
				}
			}

			Set<Integer> excluded = new HashSet<>();
			excluded.add(prev);
			if (right != null) {
				excluded.add(right);
			}

			int nextDown = findSingleNeighborExcluding(nodes, curr, excluded);
			place(r + 1, 0, nextDown, idToPos, grid, gridIds);
		}

		// 3. Alle übrigen Knoten über 4er-Zyklen (Quadrate) bestimmen
		for (int r = 0; r < rows - 1; r++) {
			for (int c = 0; c < cols - 1; c++) {
				if (gridIds[r + 1][c + 1] == 0) {
					int topRight = gridIds[r][c + 1];
					int bottomLeft = gridIds[r + 1][c];
					Set<Integer> excluded = new HashSet<>();
					if (gridIds[r][c] != 0) {
						excluded.add(gridIds[r][c]);
					}
					Integer bottomRight = findCommonNeighbor(nodes, topRight, bottomLeft, excluded);
					if (bottomRight == null) {
						throw new IllegalStateException("Konnte Knoten bei (" + (r + 1) + "," + (c + 1) + ") nicht eindeutig bestimmen.");
					}
					place(r + 1, c + 1, bottomRight, idToPos, grid, gridIds);
				}
			}
		}

		return idToPos;
	}

	private static void place(
			int r, int c, int nodeId,
			Map<Integer, Position> idToPos, Position[][] grid, int[][] gridIds) {
		Position pos = new Position(r, c);
		idToPos.put(nodeId, pos);
		grid[r][c] = pos;
		gridIds[r][c] = nodeId;
	}

	private static int findSingleNeighborExcluding(
			Map<Integer, Node> nodes, int nodeId, Set<Integer> excluded) {
		for (int neighborId : nodes.get(nodeId).neighborNodeIds) {
			if (!excluded.contains(neighborId)) {
				return neighborId;
			}
		}
		throw new IllegalStateException("Kein eindeutiger Nachbar für Knoten " + nodeId + " gefunden.");
	}

	private static Integer findCommonNeighbor(
			Map<Integer, Node> nodes, int nodeA, int nodeB, Set<Integer> excluded) {
		Set<Integer> neighborsA = new HashSet<>(nodes.get(nodeA).neighborNodeIds);
		for (int neighborId : nodes.get(nodeB).neighborNodeIds) {
			if (neighborsA.contains(neighborId) && !excluded.contains(neighborId)) {
				return neighborId;
			}
		}
		return null;
	}

	private static int findCornerID() {
		for (Node n : nodes.values()) {
			if (n.neighborNodeIds.size() == 2) return n.id;
		}
		return -1;
	}

	private static void createNeighborNodes(int nodeNr, int neighbor) {
		Node node = nodes.get(nodeNr);
		if (node == null) {
			node = new Node(nodeNr);
			nodes.put(nodeNr, node);
		}
		node.addNeighborId(neighbor);
	}

	static class Node {
		int id;
		List<Integer> neighborNodeIds = new ArrayList<>();

		public Node(int id) {
			this.id = id;
		}

		public void addNeighborId(int n) {
			if (!neighborNodeIds.contains(n)) neighborNodeIds.add(n);
		}
	}

	record Position(int row, int col) {}
}
