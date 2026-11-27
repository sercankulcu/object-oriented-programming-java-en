import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

// Common mistakes with collections: a primitive type argument, remove(int)
// versus remove(Object), comparing Integers with ==, a fixed-size list,
// for-each over a Map, index out of bounds and sorting with Turkish letters.
public class CommonMistakes {

	// Common Mistakes (1)
	static void mistakes1() {
		// List<int> grades = new ArrayList<>();
		// compile error: unexpected type; required: reference, found: int
		List<Integer> grades = new ArrayList<>();   // fix: wrapper type
		grades.add(90);
		System.out.println(grades);   // [90]

		List<String> names = new ArrayList<>();
		// names.add(42);
		// compile error: incompatible types: int cannot be converted to String
		names.add("42");              // fix: add a String
		System.out.println(names);    // [42]
	}

	// Common Mistakes (2)
	static void mistakes2() {
		List<Integer> list = new ArrayList<>();
		Collections.addAll(list, 10, 20, 30);
		list.remove(1);                   // index 1
		System.out.println(list);         // [10, 30]
		list.remove(Integer.valueOf(10)); // value 10
		System.out.println(list);         // [30]

		List<Integer> a = new ArrayList<>();
		Collections.addAll(a, 1000, 1000);
		System.out.println(a.get(0) == a.get(1));       // false
		System.out.println(a.get(0).equals(a.get(1)));  // true
	}

	// Common Mistakes (3)
	static void mistakes3() {
		List<Integer> fixedSize = Arrays.asList(1, 2, 3);
		try {
			fixedSize.add(4);
		} catch (UnsupportedOperationException e) {
			System.out.println(e);   // java.lang.UnsupportedOperationException
		}

		Map<String, Integer> m = new HashMap<>();
		m.put("x", 1);
		// for (String s : m) {
		// compile error: for-each not applicable to expression type
		//   required: array or java.lang.Iterable, found: Map<String,Integer>
		for (String s : m.keySet()) {   // fix: traverse keySet()
			System.out.println(s);       // x
		}
	}

	// Common Mistakes (4)
	static void mistakes4() {
		List<String> l = new ArrayList<>();
		Collections.addAll(l, "a", "b", "c");
		try {
			System.out.println(l.get(3));
		} catch (IndexOutOfBoundsException e) {
			System.out.println(e);   // java.lang.IndexOutOfBoundsException: Index 3 out of bounds for length 3
		}

		// The names with Turkish letters are written with Unicode escapes: Cagla and Omer
		List<String> names = new ArrayList<>();
		Collections.addAll(names,
				"Zeynep", "Çağla", "Can", "Ömer");
		Collections.sort(names);
		System.out.println(names);   // [Can, Zeynep, Cagla, Omer] (names starting with a Turkish letter go last)
		Locale tr = Locale.forLanguageTag("tr-TR");
		Collections.sort(names, Collator.getInstance(tr));
		System.out.println(names);   // [Can, Cagla, Omer, Zeynep]
	}

	public static void main(String[] args) {
		mistakes1();
		mistakes2();
		mistakes3();
		mistakes4();
	}
}

/* Expected output:
[90]
[42]
[10, 30]
[30]
false
true
java.lang.UnsupportedOperationException
x
java.lang.IndexOutOfBoundsException: Index 3 out of bounds for length 3
[Can, Zeynep, Çağla, Ömer]
[Can, Çağla, Ömer, Zeynep]
*/
