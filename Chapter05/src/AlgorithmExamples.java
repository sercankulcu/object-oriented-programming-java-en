import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// Collections algorithms: searching with binarySearch; max, min, frequency;
// composition with copy, reverse, swap and fill.
public class AlgorithmExamples {

	// Searching Algorithms
	static void searchAlgorithms() {
		List<Integer> numbers = Arrays.asList(1, 3, 5, 7, 9, 11);
		System.out.println(Collections.binarySearch(numbers, 7));  // 3
		System.out.println(Collections.binarySearch(numbers, 6));  // -4
		System.out.println(numbers.indexOf(7));    // 3 (linear search)
	}

	// Composition Algorithms
	static void compositionAlgorithms() {
		List<Integer> n = Arrays.asList(4, 9, 2, 9, 5);
		System.out.println(Collections.max(n));           // 9
		System.out.println(Collections.min(n));           // 2
		System.out.println(Collections.frequency(n, 9));  // 2
	}

	// Composition: Code Trace
	static void compositionTrace() {
		List<String> names =
				Arrays.asList("Ahmet", "Ayse", "Cem");
		List<String> target = new ArrayList<>(
				Arrays.asList("X", "Y", "Z", "W"));
		Collections.copy(target, names);
		System.out.println(target);   // [Ahmet, Ayse, Cem, W]
		Collections.reverse(target);
		System.out.println(target);   // [W, Cem, Ayse, Ahmet]
		Collections.swap(target, 0, 2);
		System.out.println(target);   // [Ayse, Cem, W, Ahmet]
		Collections.fill(target, "Java");
		System.out.println(target);   // [Java, Java, Java, Java]
	}

	public static void main(String[] args) {
		searchAlgorithms();
		compositionAlgorithms();
		compositionTrace();
	}
}

/* Expected output:
3
-4
3
9
2
2
[Ahmet, Ayse, Cem, W]
[W, Cem, Ayse, Ahmet]
[Ayse, Cem, W, Ahmet]
[Java, Java, Java, Java]
*/
