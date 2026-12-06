package de.borowski.aoc;

import java.util.ArrayList;
import java.util.List;

public class Day05_RhythmicFactory {

	static final FancyButton PLACEBO_BUTTON = new PlaceboFancyButton();

	static List<FancyButton> buttons = new ArrayList<>();
	static List<Integer> results = new ArrayList<>();

	public static void main(String[] args) {
		// Testdata: [9] [*9] [/2] [1->9] [oct] [bksp]
		/**buttons.add(new SimpleFancyButton(9));
		buttons.add(new MultiplicationFancyButton(9));
		buttons.add(new DivisionFancyButton(2));
		buttons.add(new SwapFancyButton('1', '9'));
		buttons.add(new OctalFancyButton());
		buttons.add(new BackspaceFancyButton());
		*/
		// Data: [*5] [oct] [7] [0->9] [bksp] [8] [1->9] [/3] [*6]
		buttons.add(new MultiplicationFancyButton(5));
		buttons.add(new OctalFancyButton());
		buttons.add(new SimpleFancyButton(7));
		buttons.add(new SwapFancyButton('0', '9'));
		buttons.add(new BackspaceFancyButton());
		buttons.add(new SimpleFancyButton(8));
		buttons.add(new SwapFancyButton('1', '9'));
		buttons.add(new DivisionFancyButton(3));
		buttons.add(new MultiplicationFancyButton(6));


		int buttonCount = buttons.size();
		List<FancyButton> selectedButtons = new ArrayList<>(3);
		// 333333 -> 4095
		// 333333333 -> 262143
		for (int i = 0; i < 262144; i++) {
			String s = toQuaternary(i);
			if (countButtonPress(s) <= 3) {
				s = new StringBuilder(s).reverse().toString();
				char[] cv = s.toCharArray();
				selectedButtons.clear();
				for (int x = 0; x < cv.length; x++) {
					if (cv[x] != '0') {
						int count = Character.getNumericValue(cv[x]);
						for (int y = 0; y < count; y++) {
							selectedButtons.add(buttons.get(x));
						}
					}
				}
				if (!(cv.length==1 && cv[0]=='0')) {
					// Auffüllen auf 3 Einträge
					if (selectedButtons.size() < 3) {
						selectedButtons.add(PLACEBO_BUTTON);
						selectedButtons.add(PLACEBO_BUTTON);
					}
					// Permutationen durchlaufen
					int value = 0;
					value = selectedButtons.get(0).performOperation(value);
					value = selectedButtons.get(1).performOperation(value);
					value = selectedButtons.get(2).performOperation(value);
					if (!results.contains(value)) results.add(value);

					value = 0;
					value = selectedButtons.get(0).performOperation(value);
					value = selectedButtons.get(2).performOperation(value);
					value = selectedButtons.get(1).performOperation(value);
					if (!results.contains(value)) results.add(value);

					value = 0;
					value = selectedButtons.get(1).performOperation(value);
					value = selectedButtons.get(0).performOperation(value);
					value = selectedButtons.get(2).performOperation(value);
					if (!results.contains(value)) results.add(value);

					value = 0;
					value = selectedButtons.get(1).performOperation(value);
					value = selectedButtons.get(2).performOperation(value);
					value = selectedButtons.get(0).performOperation(value);
					if (!results.contains(value)) results.add(value);

					value = 0;
					value = selectedButtons.get(2).performOperation(value);
					value = selectedButtons.get(0).performOperation(value);
					value = selectedButtons.get(1).performOperation(value);
					if (!results.contains(value)) results.add(value);

					value = 0;
					value = selectedButtons.get(2).performOperation(value);
					value = selectedButtons.get(1).performOperation(value);
					value = selectedButtons.get(0).performOperation(value);
					if (!results.contains(value)) results.add(value);
				}
			}
		}
		int result = 0;
		for (int r : results) result += r;
		System.out.println("--------------------------------");
		System.out.println(result);
	}

	private static int countButtonPress(String s) {
		int btnPressCount = 0;
		char[] cv = s.toCharArray();
		for (char c : cv) {
			btnPressCount += Character.getNumericValue(c);
		}
		return btnPressCount;
	}

	public static String toQuaternary(int number) {
		if (number == 0) return "0";
		StringBuilder sb = new StringBuilder();
		while (number > 0) {
			sb.append(number % 4);
			number >>>= 2; // Unsigned right shift by 2
		}
		return sb.reverse().toString();
	}
}

// =====================================================================================
interface FancyButton {
	int performOperation(int currentValue);
}

// [A]
class SimpleFancyButton implements FancyButton {
	int value;
	public SimpleFancyButton(int value) {
		this.value = value;
	}

	@Override
	public int performOperation(int currentValue) {
		return (currentValue==0) ? value : (currentValue*10+value);
	}
}

// [*A]
class MultiplicationFancyButton implements FancyButton {
	int value;
	public MultiplicationFancyButton(int value) {
		this.value = value;
	}

	@Override
	public int performOperation(int currentValue) {
		return (currentValue==0) ? 0 : (currentValue*value);
	}
}

// [/A]
class DivisionFancyButton implements FancyButton {
	int value;
	public DivisionFancyButton(int value) {
		this.value = value;
	}

	@Override
	public int performOperation(int currentValue) {
		return (currentValue==0) ? 0 : (currentValue/value);
	}
}

// [A->B]
class SwapFancyButton implements FancyButton {
	char valueSrc;
	char valueDes;
	public SwapFancyButton(char valueSrc, char valueDes) {
		this.valueSrc = valueSrc;
		this.valueDes = valueDes;
	}

	@Override
	public int performOperation(int currentValue) {
		char[] cv = Integer.toString(currentValue).toCharArray();
		for (int i=0; i<cv.length; i++)
			if (cv[i]==valueSrc) cv[i]=valueDes;
		return Integer.parseInt(String.valueOf(cv));
	}
}

// [oct]
class OctalFancyButton implements FancyButton {
	@Override
	public int performOperation(int currentValue) {
		return Integer.parseInt(Integer.toOctalString(currentValue));
	}
}

// [bksp]
class BackspaceFancyButton implements FancyButton {
	@Override
	public int performOperation(int currentValue) {
		if (currentValue==0) return 0;
		String cv = Integer.toString(currentValue);
		if (cv.length()==1) return 0;
		return Integer.parseInt(cv.substring(0, cv.length()-1));
	}
}

// [oct]
class PlaceboFancyButton implements FancyButton {
	@Override
	public int performOperation(int currentValue) {
		return currentValue;
	}
}
