import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

// Sorting: Collections.sort, reverseOrder, reverse; natural ordering with
// Comparable, another order with Comparator; shuffling with shuffle.
public class SortingExamples {

	// Comparable: Natural Ordering
	static class Student implements Comparable<Student> {
		String name;
		int score;

		Student(String name, int score) {
			this.name = name;
			this.score = score;
		}

		// ascending by score
		@Override
		public int compareTo(Student other) {
			return Integer.compare(score, other.score);
		}

		@Override
		public String toString() {
			return name + ":" + score;
		}
	}

	// Sorting Methods
	static void sortingMethods() {
		List<String> names = new ArrayList<>(
				Arrays.asList("Cem", "Ayse", "Banu", "Ali"));
		Collections.sort(names);
		System.out.println(names);   // [Ali, Ayse, Banu, Cem]
		Collections.sort(names, Collections.reverseOrder());
		System.out.println(names);   // [Cem, Banu, Ayse, Ali]
		Collections.reverse(names);
		System.out.println(names);   // [Ali, Ayse, Banu, Cem]
	}

	// Comparable: Natural Ordering and Comparator: Another Order
	static void comparableComparator() {
		List<Student> roster = new ArrayList<>();
		roster.add(new Student("Cem", 72));
		roster.add(new Student("Ayse", 95));
		roster.add(new Student("Banu", 60));

		Collections.sort(roster);
		System.out.println(roster);   // [Banu:60, Cem:72, Ayse:95]

		Collections.sort(roster, new Comparator<Student>() {
			@Override
			public int compare(Student a, Student b) {
				return a.name.compareTo(b.name);   // by name
			}
		});
		System.out.println(roster);   // [Ayse:95, Banu:60, Cem:72]

		// Java 8+: the same, shorter
		roster.sort(Comparator.comparing(o -> o.score));
		System.out.println(roster);   // [Banu:60, Cem:72, Ayse:95]
	}

	// Shuffling (fixed seed so the result is repeatable: new Random(42))
	static void shuffling() {
		List<String> students = new ArrayList<>(
				Arrays.asList("Ali", "Banu", "Cem", "Deniz"));
		Collections.shuffle(students, new Random(42));
		System.out.println(students);   // [Deniz, Banu, Ali, Cem] (seed 42)
	}

	public static void main(String[] args) {
		sortingMethods();
		comparableComparator();
		shuffling();
	}
}

/* Expected output:
[Ali, Ayse, Banu, Cem]
[Cem, Banu, Ayse, Ali]
[Ali, Ayse, Banu, Cem]
[Banu:60, Cem:72, Ayse:95]
[Ayse:95, Banu:60, Cem:72]
[Banu:60, Cem:72, Ayse:95]
[Deniz, Banu, Ali, Cem]
*/
