package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Day06_ObscuredAirfield {

	public static Map<Integer, Node> nodes = new HashMap<>();

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day06_testset.txt"));
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day06.txt"));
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

		// Part 1
		Integer middleNodeNr = findMiddleNode();
		System.out.println("--------------------------------");
		System.out.println("Result : " + middleNodeNr);
	}

	private static Integer findMiddleNode() {
		while (nodes.size()>1) {
			List<Integer> keys = new ArrayList<>(nodes.keySet());
			for (Integer k : keys) {
				if (nodes.get(k).neighborNodeIds.size() <= 3) {
					// Mark node
					nodes.get(k).toRemove = true;
				}
			}
            for (Integer k : keys) {
                if (nodes.get(k).toRemove) {
                    for (Integer nachbarKey : nodes.get(k).neighborNodeIds) {
                        nodes.get(nachbarKey).neighborNodeIds.remove(k);
                    }
                    nodes.remove(k);
                }
            }
		}
		return new ArrayList<>(nodes.keySet()).getFirst();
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
		boolean toRemove = false;
		int id;
		List<Integer> neighborNodeIds = new ArrayList<>();

		public Node(int id) {
			this.id = id;
		}

		public void addNeighborId(int n) {
			if (!neighborNodeIds.contains(n)) neighborNodeIds.add(n);
		}
	}

}

