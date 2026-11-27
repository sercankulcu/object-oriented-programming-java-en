import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

// Traversing with an Iterator; removing inside a for-each throws
// ConcurrentModificationException; the safe ways: Iterator.remove and removeIf.
public class IteratorExamples {

	// Iterator: Code Trace
	static void iteratorTrace() {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(3);
		list.add(8);
		list.add(5);
		Iterator<Integer> iterator = list.iterator();
		while (iterator.hasNext()) {
			Integer num = iterator.next();
			// the element is processed here
			System.out.println(num);   // 3  8  5
		}
	}

	// Removing While Traversing
	static void removeWhileTraversing() {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 7, 10, 13, 16));
		try {
			for (Integer s : numbers) {
				if (s % 2 == 0) {
					numbers.remove(s);
				}
			}
		} catch (java.util.ConcurrentModificationException e) {
			System.out.println(e);   // java.util.ConcurrentModificationException
		}
	}

	// Removing While Traversing: the safe ways
	static void safeRemoval() {
		List<Integer> numbers = new ArrayList<>();
		Collections.addAll(numbers, 4, 7, 10, 13, 16);
		Iterator<Integer> it = numbers.iterator();
		while (it.hasNext()) {
			if (it.next() % 2 == 0) {
				it.remove();         // safe removal
			}
		}
		System.out.println(numbers);   // [7, 13]

		List<Integer> s2 = new ArrayList<>();
		Collections.addAll(s2, 4, 7, 10, 13, 16);
		s2.removeIf(s -> s % 2 == 0);
		System.out.println(s2);        // [7, 13]
	}

	// ConcurrentModificationException: Code Trace
	static void cmeTrace() {
		List<Integer> s = new ArrayList<>();
		Collections.addAll(s, 6, 9, 12);
		try {
			for (Integer x : s) {      // hidden Iterator
				if (x % 2 == 0) {
					s.remove(x);
				}
			}
			System.out.println(s);
		} catch (java.util.ConcurrentModificationException e) {
			System.out.println(e);   // java.util.ConcurrentModificationException
		}
	}

	public static void main(String[] args) {
		iteratorTrace();
		removeWhileTraversing();
		safeRemoval();
		cmeTrace();
	}
}

/* Expected output:
3
8
5
java.util.ConcurrentModificationException
[7, 13]
[7, 13]
java.util.ConcurrentModificationException
*/
