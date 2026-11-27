import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

// Maps: HashMap, TreeMap, LinkedHashMap, Hashtable; traversing a Map,
// counting words and the TreeMap range methods.
public class MapExamples {

	// The HashMap Class
	static void hashMapClass() {
		HashMap<String, Double> prices = new HashMap<>();
		prices.put("Tablet", 2000.0);
		prices.put("Headphones", 350.0);
		prices.put("Case", 120.0);
		Double old = prices.put("Tablet", 1800.0);
		System.out.println(old);                              // 2000.0
		System.out.println(prices.get("Tablet"));             // 1800.0
		System.out.println(prices.get("Laptop"));             // null
		System.out.println(prices.containsKey("Case"));       // true
		prices.remove("Case");
		System.out.println(prices.size());                    // 2

		prices.put(null, 0.0);         // a single null key
		prices.put("Pen", null);       // null value
		System.out.println(prices.size());                    // 4
	}

	// Traversing a Map
	static void traversingMap() {
		Map<String, Integer> grades = new TreeMap<>();
		grades.put("Cem", 72);
		grades.put("Ayse", 95);
		grades.put("Banu", 60);

		for (String name : grades.keySet()) {
			System.out.print(name + " ");
		}
		System.out.println();   // Ayse Banu Cem
		for (Integer g : grades.values()) {
			System.out.print(g + " ");
		}
		System.out.println();   // 95 60 72
		for (Map.Entry<String, Integer> g : grades.entrySet()) {
			System.out.println(g.getKey() + " -> " + g.getValue());  // Ayse -> 95  Banu -> 60  Cem -> 72
		}
	}

	// Counting Words: Code Trace
	static void countingWords() {
		String text = "egg coffee egg milk coffee egg";
		Map<String, Integer> counter = new TreeMap<>();
		for (String k : text.split(" ")) {
			if (counter.containsKey(k)) {
				counter.put(k, counter.get(k) + 1);
			} else {
				counter.put(k, 1);
			}
		}
		System.out.println(counter);   // {coffee=2, egg=3, milk=1}
	}

	// The LinkedHashMap Class
	static void linkedHashMapClass() {
		Map<String, String> contacts = new LinkedHashMap<>();
		contacts.put("Zeynep", "555-1111");
		contacts.put("Ahmet", "555-1234");
		contacts.put("Mert", "555-2222");
		Map<String, String> h = new HashMap<>(contacts);
		Map<String, String> t = new TreeMap<>(contacts);
		System.out.println("LinkedHashMap: " + contacts);  // {Zeynep=555-1111, Ahmet=555-1234, Mert=555-2222}
		System.out.println("HashMap:       " + h);         // {Ahmet=555-1234, Mert=555-2222, Zeynep=555-1111}
		System.out.println("TreeMap:       " + t);         // {Ahmet=555-1234, Mert=555-2222, Zeynep=555-1111}
	}

	// The Hashtable Class
	static void hashtableClass() {
		Hashtable<String, String> phoneBook = new Hashtable<>();
		phoneBook.put("Ahmet", "555-1234");
		System.out.println(phoneBook.get("Ahmet"));        // 555-1234
		System.out.println(phoneBook.containsKey("Ayse")); // false
		try {
			phoneBook.put(null, "x");  // -> NullPointerException
		} catch (NullPointerException e) {
			System.out.println(e);  // java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "key" is null
		}
	}

	// TreeMap Example
	static void treeMapExample() {
		TreeMap<String, Double> prices = new TreeMap<>();
		prices.put("Tablet", 2000.0);
		prices.put("Pen", 15.0);
		prices.put("Notebook", 40.0);
		prices.put("Ruler", 5.0);
		System.out.println(prices);                         // {Notebook=40.0, Pen=15.0, Ruler=5.0, Tablet=2000.0}
		System.out.println(prices.firstKey());              // Notebook
		System.out.println(prices.lastKey());               // Tablet
		System.out.println(prices.headMap("Pen"));          // {Notebook=40.0}
		System.out.println(prices.tailMap("Pen"));          // {Pen=15.0, Ruler=5.0, Tablet=2000.0}
		System.out.println(prices.subMap("Notebook", "Ruler")); // {Notebook=40.0, Pen=15.0}
	}

	public static void main(String[] args) {
		hashMapClass();
		traversingMap();
		countingWords();
		linkedHashMapClass();
		hashtableClass();
		treeMapExample();
	}
}

/* Expected output:
2000.0
1800.0
null
true
2
4
Ayse Banu Cem
95 60 72
Ayse -> 95
Banu -> 60
Cem -> 72
{coffee=2, egg=3, milk=1}
LinkedHashMap: {Zeynep=555-1111, Ahmet=555-1234, Mert=555-2222}
HashMap:       {Ahmet=555-1234, Mert=555-2222, Zeynep=555-1111}
TreeMap:       {Ahmet=555-1234, Mert=555-2222, Zeynep=555-1111}
555-1234
false
java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "key" is null
{Notebook=40.0, Pen=15.0, Ruler=5.0, Tablet=2000.0}
Notebook
Tablet
{Notebook=40.0}
{Pen=15.0, Ruler=5.0, Tablet=2000.0}
{Notebook=40.0, Pen=15.0}
*/
