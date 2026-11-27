import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

// Lottery example: shuffle the list 1..49 and draw the first 6 numbers.
// To be repeatable, shuffle uses a fixed-seed Random(42).
public class Lottery {
	// Draws the lottery numbers
	public static Integer[] draw(int total, int count) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		for (int i = 0; i < total; i++) {
			numbers.add(i + 1);          // 1 ... total
		}
		Collections.shuffle(numbers, new Random(42));    // shuffle
		Integer[] drawn = new Integer[count];
		for (int i = 0; i < count; i++) {
			drawn[i] = numbers.get(i);
		}
		return drawn;
	}

	public static void main(String[] args) {
		Integer[] result = draw(49, 6);   // 6 out of 49
		for (Integer item : result) {
			System.out.print(item + " ");
		}
		System.out.println();   // 4 34 8 24 26 40 (seed 42; without a seed, as on the slides: 46 18 22 11 20 10)
	}
}

/* Expected output:
4 34 8 24 26 40
*/
