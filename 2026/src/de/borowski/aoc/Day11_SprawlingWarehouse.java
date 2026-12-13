package de.borowski.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day11_SprawlingWarehouse {

	static long acc = 2026;
	static List<Operation> operations = new ArrayList<>();

	public static void main(String[] args) {
		BufferedReader reader;

		try {
			// reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day11_testset.txt"));
			reader = new BufferedReader(new FileReader("/home/christoph/Projects/IdeaProjects/AdventOfCode/2026/input/input_day11.txt"));
			String line = reader.readLine();
			
			while (line != null) {
				System.out.println(line);
				String[] parts = line.split(" ");
				Condition con = null;
				if (parts.length > 5) {
					// Extract condition
					long value = Long.parseLong(parts[8]);
					con = new Condition(value, parts[7].equals(">"));
				}
				// Extract operation
				Operation op = null;
				if (parts[3].equals("+")) {
					long value = Long.parseLong(parts[4]);
					op = new Operation(value, true, con);
				} else {
					long value = Long.parseLong(parts[2]);
					op = new Operation(value, false, con);
				}
				operations.add(op);
				// read next line
				line = reader.readLine();
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		for (Operation op : operations) {
			acc = op.execute(acc);
		}

		System.out.println("--------------------------------");
		System.out.println("Location : " + acc);
	}

	static class Operation {
		long value;
		boolean isAddition;
		Condition con;

		public Operation(long value, boolean isAddition, Condition con) {
			this.value = value;
			this.isAddition = isAddition;
			this.con = con;
		}

		public long execute(long acc) {
			if (isAddition)
				return con == null ? acc + value : con.ifTrue(acc) ? acc + value : acc;
			else
				return con == null ? value - acc : con.ifTrue(acc) ? value - acc : acc;
		}
	}

	static class Condition {
		long value;
		boolean isGreaterAsCondition;

		public Condition(long value, boolean isGreaterAsCondition) {
			this.value = value;
			this.isGreaterAsCondition = isGreaterAsCondition;
		}

		public boolean ifTrue(long acc) {
			return isGreaterAsCondition ? acc > value : acc < value;
		}
	}
}
