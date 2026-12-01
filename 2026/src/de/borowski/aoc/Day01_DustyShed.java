package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01_DustyShed {

	public static Map<Integer, Entity> ids = new HashMap<>();

	public static void main(String[] args) {
		BufferedReader reader;
		
		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day01_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day01.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				System.out.println(line);
				int id = Integer.valueOf(line);
				if (ids.containsKey(id)) {
					ids.get(id).value++;
				} else {
					ids.put(id, new Entity(id, 1));
				}
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// part 1
		List<Entity> ids_sorted = new ArrayList<>(ids.values().stream().toList());
		ids_sorted.sort(Entity::compareTo);
		System.out.println("--------------------------------");
		int size = ids_sorted.size();
		int first = ids_sorted.get(size-1).key;
		int second = ids_sorted.get(size-2).key;
		int third = ids_sorted.get(size-3).key;
		System.out.println("Solution : " + (first * second * third));
	}

}

class Entity implements Comparable<Entity> {
	int value;
	int key;

	public Entity(int key, int value) {
		this.value = value;
		this.key = key;
	}

	@Override
	public int compareTo(Entity o) {
		if (this.value > o.value) return -1; // for part 1) return 1; for part 2) return -1
		else if (this.value < o.value) return 1; // for part 1) return -1; for part 2) return 1
		return 0;
	}
}
