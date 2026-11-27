import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

// List implementations: ArrayList, LinkedList, Vector and Stack;
// inserting/deleting in the middle and three ways to traverse a list.
public class ListExamples {

	// The ArrayList Class
	static void arrayListClass() {
		ArrayList<String> fruits = new ArrayList<>();
		fruits.add("Apple");
		fruits.add("Pear");
		System.out.println(fruits.get(1));  // Pear
	}

	// ArrayList Methods: Code Trace
	static void arrayListMethods() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Ali");
		names.add("Banu");
		names.add("Cem");
		names.add("Deniz");
		names.add("Ece");
		System.out.println(names);  // [Ali, Banu, Cem, Deniz, Ece]
		names.set(3, "Can");       // replace index 3
		System.out.println(names);  // [Ali, Banu, Cem, Can, Ece]
		names.remove(4);           // remove index 4
		System.out.println(names);  // [Ali, Banu, Cem, Can]
		names.add(2, "Fatma");     // insert at index 2
		System.out.println(names);  // [Ali, Banu, Fatma, Cem, Can]
		int index = names.indexOf("Banu");
		System.out.println("index: " + index);           // index: 1
		boolean hasEce = names.contains("Ece");
		System.out.println("has Ece: " + hasEce);        // has Ece: false
		System.out.println("size: " + names.size());     // size: 5
	}

	// Inserting into and Deleting from the Middle
	static void insertInMiddle() {
		List<Integer> list2 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
		list2.add(1, 15);      // insert: 20, 30, 40 shift right
		System.out.println(list2);   // [10, 15, 20, 30, 40]
		list2.remove(0);       // remove first: all shift left
		System.out.println(list2);   // [15, 20, 30, 40]
	}

	// LinkedList Example and LinkedList: Code Trace (the same code)
	static void linkedListExample() {
		LinkedList<String> fruits = new LinkedList<>();
		fruits.add("Apple");
		fruits.add("Pear");
		fruits.addFirst("Cherry");   // add to front
		fruits.addLast("Banana");      // add to end
		System.out.println(fruits);             // [Cherry, Apple, Pear, Banana]
		System.out.println(fruits.getFirst());  // Cherry
		System.out.println(fruits.getLast());   // Banana
		fruits.removeFirst();
		System.out.println(fruits);             // [Apple, Pear, Banana]
	}

	// The Vector Class
	static void vectorClass() {
		Vector<Integer> v = new Vector<>();   // capacity: 10
		for (int i = 1; i <= 11; i++) {
			v.addElement(i * 10);
		}
		System.out.println(v.size() + " / " + v.capacity());  // 11 / 20
		System.out.println(v.elementAt(0));                     // 10
		v.removeElement(110);    // the element whose value is 110
		System.out.println(v.size() + " / " + v.capacity());  // 10 / 20
	}

	// Stack: Code Trace
	static void stackTrace() {
		Stack<String> stack = new Stack<>();
		stack.push("A");
		stack.push("B");
		stack.push("C");
		System.out.println(stack);              // [A, B, C]
		System.out.println(stack.peek());       // C
		System.out.println(stack.pop());        // C
		System.out.println(stack.search("A"));  // 2
		System.out.println(stack.empty());      // false
	}

	// Traversing a List
	static void traversingList() {
		List<String> courses = new ArrayList<>(
				Arrays.asList("Physics", "Java", "Circuits"));
		// 1) Indexed for
		for (int i = 0; i < courses.size(); i++) {
			System.out.print(courses.get(i) + " ");
		}
		System.out.println();   // Physics Java Circuits
		// 2) Enhanced for (for-each)
		for (String d : courses) {
			System.out.print(d + " ");
		}
		System.out.println();   // Physics Java Circuits
		// 3) forEach + lambda (Java 8+)
		courses.forEach(d -> System.out.print(d + " "));
		System.out.println();   // Physics Java Circuits
	}

	public static void main(String[] args) {
		arrayListClass();
		arrayListMethods();
		insertInMiddle();
		linkedListExample();
		vectorClass();
		stackTrace();
		traversingList();
	}
}

/* Expected output:
Pear
[Ali, Banu, Cem, Deniz, Ece]
[Ali, Banu, Cem, Can, Ece]
[Ali, Banu, Cem, Can]
[Ali, Banu, Fatma, Cem, Can]
index: 1
has Ece: false
size: 5
[10, 15, 20, 30, 40]
[15, 20, 30, 40]
[Cherry, Apple, Pear, Banana]
Cherry
Banana
[Apple, Pear, Banana]
11 / 20
10
10 / 20
[A, B, C]
C
C
2
false
Physics Java Circuits
Physics Java Circuits
Physics Java Circuits
*/
