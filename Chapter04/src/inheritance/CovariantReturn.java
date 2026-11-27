package inheritance;

// Covariant return type: an overriding method may return a subtype.
// private methods are not overridden: a method with the same name in the subclass is a new method.
public class CovariantReturn {

	static class Animal {
		Animal reproduce() { return new Animal(); }
		public String toString() { return "Animal"; }
	}

	static class Cat extends Animal {
		@Override
		Cat reproduce() { return new Cat(); }  // subtype
		void meow() { System.out.println("meow"); }
		public String toString() { return "Cat"; }

		// String reproduce() { ... }
		// compile error: reproduce() in Cat cannot override
		//   reproduce() in Animal
		//   return type String is not compatible with Animal
	}

	// private Methods Are Not Overridden
	static class Parent {
		private void greet() { System.out.println("Parent.greet"); }
		void call() { greet(); }
	}

	static class Child extends Parent {
		void greet() { System.out.println("Child.greet"); } // new
	}

	public static void main(String[] args) {
		Cat k = new Cat();
		k.reproduce().meow();   // meow   (no cast needed)
		Animal h = k;
		System.out.println(h.reproduce());   // Cat

		Child a = new Child();
		a.call();    // Parent.greet
		a.greet();   // Child.greet
	}
}

/* Expected output:
meow
Cat
Parent.greet
Child.greet
*/
