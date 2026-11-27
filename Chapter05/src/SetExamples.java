import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

// Sets: HashSet, LinkedHashSet, TreeSet; why equals/hashCode matter,
// the mutated-key problem, TreeSet range methods and set operations.
public class SetExamples {

	// Our Own Classes and HashSet: the version with equals/hashCode
	static class Point {
		int x, y;
		Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
		@Override
		public boolean equals(Object o) {
			if (!(o instanceof Point)) return false;
			Point n = (Point) o;
			return x == n.x && y == n.y;
		}
		@Override
		public int hashCode() {
			return Objects.hash(x, y);
		}
	}

	// For comparison: the version without equals/hashCode
	static class PointA {
		int x, y;
		PointA(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}

	// The Set Interface
	static void setInterface() {
		Set<String> fruits = new HashSet<>();
		System.out.println(fruits.add("Apple"));        // true
		System.out.println(fruits.add("Pear"));         // true
		System.out.println(fruits.add("Apple"));        // false
		System.out.println(fruits.size());              // 2
		System.out.println(fruits.contains("Pear"));    // true
		fruits.remove("Pear");
		System.out.println(fruits);                     // [Apple]
	}

	// The LinkedHashSet Class
	static void linkedHashSetClass() {
		LinkedHashSet<Integer> numbers =
				new LinkedHashSet<>();
		numbers.add(5);
		numbers.add(10);
		numbers.add(5);         // duplicate: not added
		numbers.add(1);
		System.out.println(numbers);   // [5, 10, 1]
	}

	// The Order of the Three Sets
	static void orderOfThreeSets() {
		String[] words = {"salt", "egg", "milk", "egg", "coffee"};
		Set<String> h = new HashSet<>();
		Set<String> l = new LinkedHashSet<>();
		Set<String> t = new TreeSet<>();
		for (String k : words) {
			h.add(k);
			l.add(k);
			t.add(k);
		}
		System.out.println("HashSet:       " + h);   // [salt, egg, coffee, milk]
		System.out.println("LinkedHashSet: " + l);   // [salt, egg, milk, coffee]
		System.out.println("TreeSet:       " + t);   // [coffee, egg, milk, salt]
	}

	// Our Own Classes and HashSet
	static void ownClasses() {
		Set<PointA> s1 = new HashSet<>();
		s1.add(new PointA(1, 2));
		s1.add(new PointA(1, 2));
		System.out.println(s1.size());   // 2

		Set<Point> s2 = new HashSet<>();
		s2.add(new Point(1, 2));
		s2.add(new Point(1, 2));
		System.out.println(s2.size());   // 1
	}

	// Modifying an Object in a Set: Code Trace
	static void mutatedKey() {
		Set<Point> set = new HashSet<>();
		Point p = new Point(1, 2);
		set.add(p);
		System.out.println(set.contains(p));                 // true
		p.x = 5;              // field changed
		System.out.println(set.contains(p));                 // false
		System.out.println(set.contains(new Point(1, 2)));   // false
		set.add(p);
		System.out.println(set.size());                      // 2
	}

	// TreeSet Example
	static void treeSetExample() {
		TreeSet<Integer> grades = new TreeSet<>();
		grades.add(70);
		grades.add(50);
		grades.add(90);
		grades.add(60);
		grades.add(80);
		System.out.println(grades);                               // [50, 60, 70, 80, 90]
		System.out.println(grades.first() + " " + grades.last()); // 50 90
		System.out.println(grades.headSet(70));     // [50, 60] (70 excluded)
		System.out.println(grades.tailSet(70));     // [70, 80, 90] (70 included)
		System.out.println(grades.subSet(60, 90));  // [60, 70, 80] ([60, 90))
		System.out.println(grades.comparator());    // null (natural order)

		TreeSet<String> fruits = new TreeSet<>();
		fruits.add("Pear");
		fruits.add("Apple");
		System.out.println(fruits);                 // [Apple, Pear]
	}

	// Set Operations
	static void setOperations() {
		Set<Integer> a = new TreeSet<>(Arrays.asList(1, 2, 3, 4));
		Set<Integer> b = new TreeSet<>(Arrays.asList(3, 4, 5));

		Set<Integer> union = new TreeSet<>(a);
		union.addAll(b);
		Set<Integer> inter = new TreeSet<>(a);
		inter.retainAll(b);
		Set<Integer> diff = new TreeSet<>(a);
		diff.removeAll(b);

		System.out.println("A union B = " + union);  // A union B = [1, 2, 3, 4, 5]
		System.out.println("A inter B = " + inter);  // A inter B = [3, 4]
		System.out.println("A - B = " + diff);       // A - B = [1, 2]
		System.out.println(a.containsAll(inter));    // true
	}

	public static void main(String[] args) {
		setInterface();
		linkedHashSetClass();
		orderOfThreeSets();
		ownClasses();
		mutatedKey();
		treeSetExample();
		setOperations();
	}
}

/* Expected output:
true
true
false
2
true
[Apple]
[5, 10, 1]
HashSet:       [salt, egg, coffee, milk]
LinkedHashSet: [salt, egg, milk, coffee]
TreeSet:       [coffee, egg, milk, salt]
2
1
true
false
false
2
[50, 60, 70, 80, 90]
50 90
[50, 60]
[70, 80, 90]
[60, 70, 80]
null
[Apple, Pear]
A union B = [1, 2, 3, 4, 5]
A inter B = [3, 4]
A - B = [1, 2]
true
*/
