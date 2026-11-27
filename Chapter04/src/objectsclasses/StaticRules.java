package objectsclasses;

// static rules: a static method cannot use an instance method or field
// without an object; an object must be created first.
public class StaticRules {

	static class Greeter {
		private String name = "Ali";
		public void greet() {
			System.out.println("Hello " + name);
		}
		public static void main(String[] args) {
			// greet();
			// compile error: non-static method greet() cannot be
			// referenced from a static context
			new Greeter().greet();   // Hello Ali
		}
	}

	static class Greeter2 {
		private String name = "Ali";
		public static void print() {
			// System.out.println(name);
			// compile error: non-static variable name cannot be
			// referenced from a static context
			System.out.println(new Greeter2().name);
		}
	}

	public static void main(String[] args) {
		Greeter.main(args);   // Hello Ali
		Greeter2.print();     // Ali
	}
}

/* Expected output:
Hello Ali
Ali
*/
