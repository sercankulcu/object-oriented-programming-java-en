package objectsclasses;

// Constructor chaining with this(...): a constructor calls another
// constructor of the same class as its first statement; the initial
// values are given in one place.
public class ConstructorChaining {

	static class Employee {
		private String name;
		private double salary;
		Employee(String name) {
			this(name, 20000.0);   // same-class constructor
		}
		Employee(String name, double salary) {
			this.name = name;      // init in one place
			this.salary = salary;
		}
		// Employee(String name) {
		//     System.out.println(name);
		//     this(name, 20000.0);
		// }
		// compile error: call to this must be first statement in constructor
		//
		// Employee(int a) { this(a, 0); }
		// Employee(int a, int b) { this(a); }
		// compile error: recursive constructor invocation
	}

	static class Book {
		String name;
		String author;
		int pageCount;
		public Book(String name) {
			this.name = name;
		}
		public Book(String name, String author) {
			this(name);  // constructor chaining
			this.author = author;
		}
	}

	public static void main(String[] args) {
		Employee e1 = new Employee("Ali");
		Employee e2 = new Employee("Ayşe", 30000.0);
		System.out.println(e1.name + " " + e1.salary);   // Ali 20000.0
		System.out.println(e2.name + " " + e2.salary);   // Ayşe 30000.0

		// in main:
		Book k2 = new Book("Nutuk", "Atatürk");
		System.out.println(k2.name + " / "
				+ k2.author + " / " + k2.pageCount);   // Nutuk / Atatürk / 0
	}
}

/* Expected output:
Ali 20000.0
Ayşe 30000.0
Nutuk / Atatürk / 0
*/
