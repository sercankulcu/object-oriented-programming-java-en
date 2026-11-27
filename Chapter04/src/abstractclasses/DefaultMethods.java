package abstractclasses;

// Default, static and private methods in an interface; a clash of the same
// default method from two interfaces and its solution with Interface.super.method().
public class DefaultMethods {

	interface Collection {
		void add(Object o);
		void remove(Object o);
		int size();
		default boolean isEmpty() {
			return size() == 0;
		}
	}

	static class Cart implements Collection {
		private int count = 0;
		public void add(Object o) { count++; }
		public void remove(Object o) { count--; }
		public int size() { return count; }
		// isEmpty() is not written: the default version is used
	}

	// Default Method: Code Tracing (without remove)
	static class Trace {
		interface Collection {
			void add(Object o);
			int size();
			default boolean isEmpty() {
				return size() == 0;
			}
		}
		static class Cart implements Collection {
			private int count = 0;
			public void add(Object o) { count++; }
			public int size() { return count; }
		}
	}

	// static Methods
	interface Geometry {
		static double circleArea(double r) { return Math.PI * r * r; }
		static double squareArea(double s) { return s * s; }
		static double perimeter(double s) { return s * 4.0; }
		static double boxVolume(double w, double h, double d) {
			return w * h * d;
		}
	}

	// Default Clash
	interface Greeter {
		default void greet() { System.out.println("Hello"); }
	}
	interface Welcomer {
		default void greet() { System.out.println("Welcome"); }
	}
	static class Clerk implements Greeter, Welcomer {
		public void greet() {       // must override
			Greeter.super.greet();
			Welcomer.super.greet();
		}
		// if greet() is not written:
		// compile error: types Greeter and Welcomer are incompatible;
		//   class Clerk inherits unrelated defaults for greet()
		//   from types Greeter and Welcomer
	}

	// Default Clash: Code Tracing
	interface Printer {
		default void work() { System.out.println("Printing"); }
	}
	interface Scanner {
		default void work() { System.out.println("Scanning"); }
	}
	static class OfficeMachine implements Printer, Scanner {
		public void work() {
			Scanner.super.work();
			Printer.super.work();
			System.out.println("Copy ready");
		}
	}

	// Private Interface Methods
	interface Printable {
		String content();
		default void print() {
			System.out.println(title() + ": " + content());
		}
		private String title() {   // Java 9+
			return "Document";
		}
	}
	static class Report implements Printable {
		public String content() { return "Midterm results"; }
	}

	public static void main(String[] args) {
		Cart cart = new Cart();
		System.out.println(cart.isEmpty());                        // true
		cart.add("apple");
		cart.add("cherry");
		System.out.println(cart.size() + " " + cart.isEmpty());    // 2 false
		cart.remove("apple");
		System.out.println(cart.size());                           // 1

		Trace.Collection c = new Trace.Cart();
		System.out.println(c.isEmpty());   // true
		c.add("apple");
		System.out.println(c.isEmpty());   // false

		System.out.println(Geometry.circleArea(2));       // 12.566370614359172
		System.out.println(Geometry.squareArea(3));       // 9.0
		System.out.println(Geometry.perimeter(2.5));      // 10.0
		System.out.println(Geometry.boxVolume(2, 3, 4));  // 24.0

		new Clerk().greet();
		// Hello
		// Welcome

		Printer y = new OfficeMachine();
		y.work();
		// Scanning
		// Printing
		// Copy ready

		new Report().print();   // Document: Midterm results
	}
}

/* Expected output:
true
2 false
1
true
false
12.566370614359172
9.0
10.0
24.0
Hello
Welcome
Scanning
Printing
Copy ready
Document: Midterm results
*/
