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
					int nachbar = Integer.parseInt(s);
					node.addNachbar(nachbar);
					createNachbar(nachbar, nodeNr);
				}
				nodes.put(nodeNr, node);
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		Integer middleNodeNr = findMiddleNode();
		System.out.println("--------------------------------");
		System.out.println(middleNodeNr); // 907 too low
	}

	private static Integer findMiddleNode() {
		while (nodes.size()>1) {
			List<Integer> keys = new ArrayList<>(nodes.keySet());
			for (Integer k : keys) {
				if (nodes.get(k).nachbarn.size() <= 2) {
					// Mark node
					nodes.get(k).toRemove = true;
				}
			}
			for (int x=0; x<keys.size(); x++) {
				Integer k = keys.get(x);
				if (nodes.get(k).toRemove) {
					for (Integer nachbarKey : nodes.get(k).nachbarn) {
						nodes.get(nachbarKey).nachbarn.remove(k);
					}
					nodes.remove(k);
				}
			}
		}
		return new ArrayList<>(nodes.keySet()).getFirst();
	}

	private static void createNachbar(int nodeNr, int nachbar) {
		Node node = nodes.get(nodeNr);
		if (node == null) {
			node = new Node(nodeNr);
			nodes.put(nodeNr, node);
		}
		node.addNachbar(nachbar);
	}

}

class Node {
	boolean toRemove = false;
	int nodeNr;
	List<Integer> nachbarn = new ArrayList<>();

	public Node(int nodeNr) {
		this.nodeNr = nodeNr;
	}

	public void addNachbar(int n) {
		if (!nachbarn.contains(n)) nachbarn.add(n);
	}
}
