package inheritance;

// Constructor chain: a subclass constructor first runs the superclass constructor.
// If super() is not written the compiler adds it silently; super(...) must be the first statement.
public class ConstructorChain {

	static class Animal {
		private String name;
		private double health;
		Animal(String name) {
			super();   // Object() is called
			this.name = name;
			health = 100.0;
			System.out.println("Animal constructor");
		}
		String getName() { return name; }
		double getHealth() { return health; }
	}

	static class Cat extends Animal {
		private boolean indoor;
		Cat(String name, boolean indoor) {
			super(name);
			this.indoor = indoor;
			System.out.println("Cat constructor");
		}
		boolean isIndoor() { return indoor; }
	}

	// The Implicit super() and Errors
	static class Hidden {
		static class Animal {
			private String name;
			Animal(String name) { this.name = name; }
			String getName() { return name; }
		}
		static class Cat extends Animal {
			// Faulty version:
			// Cat(String name) {
			//     // the compiler inserts super(); here
			//     System.out.println("Cat");
			// }
			// compile error: constructor Animal in class Animal
			//   cannot be applied to given types;
			//   required: String
			//   found:    no arguments
			//
			// Cat(String name) {
			//     System.out.println("Cat");
			//     super(name);
			// }
			// compile error: call to super must be first
			//   statement in constructor

			// Fixed version: super(name) is the first statement
			Cat(String name) {
				super(name);
				System.out.println("Cat");
			}
		}
	}

	public static void main(String[] args) {
		Cat cat = new Cat("Mavi", true);
		System.out.println("Object ready");
		// Animal constructor
		// Cat constructor
		// Object ready
		System.out.println(cat.getName() + " " + cat.getHealth() + " " + cat.isIndoor());   // Mavi 100.0 true

		Hidden.Cat k = new Hidden.Cat("Tekir");   // Cat
		System.out.println(k.getName());          // Tekir
	}
}

/* Expected output:
Animal constructor
Cat constructor
Object ready
Mavi 100.0 true
Cat
Tekir
*/
