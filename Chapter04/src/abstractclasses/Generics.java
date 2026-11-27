package abstractclasses;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Generics: a type parameter moves casts and run-time errors to compile
// time. Generic method, bounded types, wildcards and type erasure.
public class Generics {

	// Why Generics?
	static class ObjBox {
		private Object content;
		void put(Object o) { content = o; }
		Object get() { return content; }
	}

	static class Box<T> {                     // T: type parameter
		private T content;
		void put(T x) { content = x; }
		T get() { return content; }
		// T create() { return new T(); }   does not compile
	}

	static <T> void print(T item) {    // generic method
		System.out.println("Item: " + item);
	}

	// Bounded Type Parameter
	static <T extends Number> double twice(T x) {
		return x.doubleValue() * 2;   // a method of Number
	}

	static <T extends Comparable<T>> T largest(T[] array) {
		T max = array[0];
		for (int i = 1; i < array.length; i++) {
			if (array[i].compareTo(max) > 0) {
				max = array[i];
			}
		}
		return max;
	}

	// Wildcard Types and Invariance
	static double sum(List<? extends Number> list) {
		double t = 0;
		for (Number n : list) t += n.doubleValue();  // reading
		return t;
	}

	static void fill(List<? super Integer> list) {
		list.add(1);                                 // writing
		list.add(2);
	}

	public static void main(String[] args) {
		{
			ObjBox k = new ObjBox();
			k.put("Hello");
			String s = (String) k.get(); // cast required
			System.out.println(s);       // Hello
			k.put(42);                   // no complaint
			try {
				String t = (String) k.get(); // error at run time
				System.out.println(t);
			} catch (ClassCastException e) {
				System.out.println("java.lang.ClassCastException");   // java.lang.ClassCastException
			}
		}
		{
			Box<String> k = new Box<>();
			k.put("Hello");
			String s = k.get();          // no cast
			System.out.println(s);       // Hello
			// k.put(42);                   // does not compile
			// compile error: incompatible types:
			//   int cannot be converted to String
		}

		// Generic Class and Generic Method
		Box<String> k1 = new Box<>();
		k1.put("Hello");
		Box<Integer> k2 = new Box<>();
		k2.put(42);
		int n = k2.get() + 1;                    // unboxing
		System.out.println(k1.get() + " " + n);  // Hello 43
		print(3.14);                       // Item: 3.14
		print('A');                        // Item: A

		// Bounded Type Parameter
		System.out.println(twice(21));      // 42.0   (T = Integer)
		System.out.println(twice(1.5));     // 3.0    (T = Double)
		// System.out.println(twice("ten")); // does not compile
		// compile error: method twice in class Main cannot be
		//   applied to given types; ... inference variable T
		//   has incompatible bounds (upper: Number, lower: String)

		// Bounded Generic Method: Code Tracing
		Integer[] numbers = {7, 12, 5};
		String[] names = {"apple", "pear", "banana"};
		System.out.println(largest(numbers));   // 12
		System.out.println(largest(names));     // pear

		// Wildcard Types and Invariance
		List<Integer> ints = Arrays.asList(1, 2, 3);
		List<Number> numberList = new ArrayList<>();
		fill(numberList);
		numberList.add(2.5);
		System.out.println(sum(ints) + " " + numberList);   // 6.0 [1, 2, 2.5]
		// List<Number> x = ints;   does not compile

		// Type Erasure
		Box<String> a = new Box<>();
		Box<Integer> b = new Box<>();
		System.out.println(a.getClass() == b.getClass());   // true
		System.out.println(a.getClass().getName());
		// abstractclasses.Generics$Box   (on the slide: Box; the package and outer class name are added)
	}
}

/* Expected output:
Hello
java.lang.ClassCastException
Hello
Hello 43
Item: 3.14
Item: A
42.0
3.0
12
pear
6.0 [1, 2, 2.5]
true
abstractclasses.Generics$Box
*/
