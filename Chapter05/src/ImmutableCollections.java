import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Unmodifiable collections: List.of / Set.of / Map.of and
// Collections.unmodifiableList (a read-only view of the underlying list).
public class ImmutableCollections {

	static void ofMethods() {
		List<String> r = List.of("red", "green");
		Set<Integer> primes = Set.of(2, 3, 5);
		Map<String, Integer> score =
				Map.of("Ali", 90, "Banu", 85);
		System.out.println(r);                   // [red, green]
		System.out.println(score.get("Banu"));   // 85
		System.out.println(primes.contains(3));  // true
		try {
			r.add("blue");
		} catch (UnsupportedOperationException e) {
			System.out.println(e);   // java.lang.UnsupportedOperationException
		}
	}

	static void unmodifiableList() {
		List<String> list = new ArrayList<>();
		list.add("a");
		List<String> readOnly =
				Collections.unmodifiableList(list);
		list.add("b");
		System.out.println(readOnly);   // [a, b]
		try {
			readOnly.add("c");
		} catch (UnsupportedOperationException e) {
			System.out.println(e);   // java.lang.UnsupportedOperationException
		}
	}

	public static void main(String[] args) {
		ofMethods();
		unmodifiableList();
	}
}

/* Expected output:
[red, green]
85
true
java.lang.UnsupportedOperationException
[a, b]
java.lang.UnsupportedOperationException
*/
