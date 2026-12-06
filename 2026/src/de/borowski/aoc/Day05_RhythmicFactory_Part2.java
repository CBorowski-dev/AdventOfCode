package de.borowski.aoc;

import java.util.ArrayList;
import java.util.List;

public class Day05_RhythmicFactory_Part2 {

	static List<FancyButton> buttons = new ArrayList<>();
	static List<Integer> results = new ArrayList<>();

	public static void main(String[] args) throws InterruptedException {
		// Testdata: [9] [*9] [/2] [1->9] [oct] [bksp]
		/**
		buttons.add(new SimpleFancyButton2(9));
		buttons.add(new MultiplicationFancyButton2(9));
		buttons.add(new DivisionFancyButton(2));
		buttons.add(new SwapFancyButton('1', '9'));
		buttons.add(new OctalFancyButton2());
		buttons.add(new BackspaceFancyButton());

		Thread.ofVirtual().name("Thread 1").start(() -> simulateButtonPress(buttons.get(0), 0, 1)).join();
		 */

		// Data: [*5] [oct] [7] [0->9] [bksp] [8] [1->9] [/3] [*6]
		buttons.add(new MultiplicationFancyButton2(5));
		buttons.add(new OctalFancyButton2());
		buttons.add(new SimpleFancyButton2(7));
		buttons.add(new SwapFancyButton('0', '9'));
		buttons.add(new BackspaceFancyButton());
		buttons.add(new SimpleFancyButton2(8));
		buttons.add(new SwapFancyButton('1', '9'));
		buttons.add(new DivisionFancyButton(3));
		buttons.add(new MultiplicationFancyButton2(6));

		Thread vt0 = Thread.ofVirtual().name("Thread 0").start(() -> simulateButtonPress(0, 0, 1));
		Thread vt1 = Thread.ofVirtual().name("Thread 1").start(() -> simulateButtonPress(1, 0, 1));
		Thread vt2 = Thread.ofVirtual().name("Thread 2").start(() -> simulateButtonPress(2, 0, 1));
		Thread vt3 = Thread.ofVirtual().name("Thread 3").start(() -> simulateButtonPress(3, 0, 1));
		Thread vt4 = Thread.ofVirtual().name("Thread 4").start(() -> simulateButtonPress(4, 0, 1));
		Thread vt5 = Thread.ofVirtual().name("Thread 5").start(() -> simulateButtonPress(5, 0, 1));
		Thread vt6 = Thread.ofVirtual().name("Thread 6").start(() -> simulateButtonPress(6, 0, 1));
		Thread vt7 = Thread.ofVirtual().name("Thread 7").start(() -> simulateButtonPress(7, 0, 1));
		Thread vt8 = Thread.ofVirtual().name("Thread 8").start(() -> simulateButtonPress(8, 0, 1));

		vt0.join();
		vt1.join();
		vt2.join();
		vt3.join();
		vt4.join();
		vt5.join();
		vt6.join();
		vt7.join();
		vt8.join();

		int result = 0;
		for (int r : results) result += r;
		System.out.println("--------------------------------");
		System.out.println(result);
	}

	private static void simulateButtonPress(int buttonIdx, int value, int depth) {
		int nextValue = buttons.get(buttonIdx).performOperation(value);
		if (nextValue == value || depth > 12) return;
		if (!results.contains(nextValue)) results.add(nextValue);
        for (int x=0; x<buttons.size(); x++) {
            simulateButtonPress((x+buttonIdx)%9, nextValue, depth+1);
        }
	}

}

// =====================================================================================
// [A]
class SimpleFancyButton2 implements FancyButton {
	int value;
	public SimpleFancyButton2(int value) {
		this.value = value;
	}

	@Override
	public int performOperation(int currentValue) {
		return (currentValue==0) ? value : (currentValue*10+value)>9999 ? currentValue : currentValue*10+value;
	}
}

// [*A]
class MultiplicationFancyButton2 implements FancyButton {
	int value;
	public MultiplicationFancyButton2(int value) {
		this.value = value;
	}

	@Override
	public int performOperation(int currentValue) {
		return (currentValue==0) ? 0 : (currentValue*value)>9999 ? currentValue : currentValue*value;
	}
}

// [oct]
class OctalFancyButton2 implements FancyButton {
	@Override
	public int performOperation(int currentValue) {
		int octalValue = Integer.parseInt(Integer.toOctalString(currentValue));
		return (octalValue>9999) ? currentValue : octalValue;
	}
}
