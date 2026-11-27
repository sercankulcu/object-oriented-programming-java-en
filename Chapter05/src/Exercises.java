import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

// Exercises: the most frequent word (HashMap counter), a lottery draw without
// repeats using a TreeSet, a TreeMap that keeps a list of grades per student.
public class Exercises {

	// Exercises (1)
	static String mostFrequent(String[] words) {
		Map<String, Integer> counter = new HashMap<>();
		for (String k : words) {
			counter.put(k, counter.getOrDefault(k, 0) + 1);
		}
		String best = null;
		int maxCount = 0;
		for (Map.Entry<String, Integer> g : counter.entrySet()) {
			if (g.getValue() > maxCount) {
				maxCount = g.getValue();
				best = g.getKey();
			}
		}
		return best;
	}

	// Exercises (2): fixed seed so the result is repeatable
	static void lotterySet() {
		Random r = new Random(42);
		Set<Integer> drawn = new TreeSet<>();
		while (drawn.size() < 6) {
			drawn.add(r.nextInt(49) + 1);  // 1 ... 49
		}
		System.out.println(drawn);   // [20, 26, 30, 32, 34, 35] (seed 42)
	}

	// Exercises (3)
	static void gradeAverages() {
		Map<String, List<Integer>> grades = new TreeMap<>();
		grades.put("Ali", new ArrayList<>());
		grades.get("Ali").add(80);
		grades.get("Ali").add(90);
		grades.put("Banu", new ArrayList<>(Arrays.asList(70)));
		for (Map.Entry<String, List<Integer>> g : grades.entrySet()) {
			int total = 0;
			for (int n : g.getValue()) {
				total += n;
			}
			System.out.println(g.getKey() + " avg: " + total / g.getValue().size());  // Ali avg: 85  Banu avg: 70
		}
	}

	public static void main(String[] args) {
		String[] words = {"apple", "pear", "apple", "cherry", "pear", "apple"};
		System.out.println(mostFrequent(words));   // apple
		lotterySet();
		gradeAverages();
	}
}

/* Expected output:
apple
[20, 26, 30, 32, 34, 35]
Ali avg: 85
Banu avg: 70
*/
