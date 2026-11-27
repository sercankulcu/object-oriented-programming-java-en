import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Introduction to collections: the fixed size of an array, how an ArrayList grows,
// the three elements of the framework, generic types and the first List/Map examples.
public class WhyCollections {

	// Why Collections?
	static void whyCollections() {
		int[] arr = new int[3];      // size fixed: 3
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		try {
			arr[3] = 40;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("arr[3] = 40 -> " + e);
		}

		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);       // no problem: it grows
		System.out.println(list);                    // [10, 20, 30, 40]
		System.out.println("size: " + list.size());  // size: 4
	}

	// The Three Elements of the Framework
	static void threeElements() {
		List<String> list = new ArrayList<>();  // interface <- class
		list.add("Blue");
		list.add("Red");
		Collections.sort(list);                  // algorithm
		System.out.println(list);                // [Blue, Red]
	}

	// Generic Types and Type Safety
	static void genericTypes() {
		List<String> names = new ArrayList<>();
		names.add("Ali");
		// names.add(42);           // compile error
		String first = names.get(0);  // no cast needed

		List<Integer> grades = new ArrayList<>();  // no List<int>
		grades.add(85);               // boxing: int -> Integer
		int n = grades.get(0);        // unboxing -> int
		System.out.println(first + " " + n);       // Ali 85
	}

	// First Examples
	static void firstExamples() {
		// List of names (ArrayList)
		List<String> nameList = new ArrayList<>();
		nameList.add("Ahmet");
		nameList.add("Ayse");
		System.out.println(nameList);           // [Ahmet, Ayse]

		// Phone book (HashMap)
		Map<String, String> phoneBook = new HashMap<>();
		phoneBook.put("Ahmet", "555-1234");
		phoneBook.put("Ayse", "555-9876");
		System.out.println(phoneBook.get("Ahmet"));  // 555-1234
	}

	public static void main(String[] args) {
		whyCollections();
		threeElements();
		genericTypes();
		firstExamples();
	}
}

/* Expected output:
arr[3] = 40 -> java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
[10, 20, 30, 40]
size: 4
[Blue, Red]
Ali 85
[Ahmet, Ayse]
555-1234
*/
