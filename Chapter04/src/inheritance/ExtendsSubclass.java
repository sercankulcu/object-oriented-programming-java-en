package inheritance;

// Subclass with extends: Rectangle derives from Shape.
// The object of a subclass also contains the superclass part.
public class ExtendsSubclass {

	// Base class (superclass)
	public static class Shape {
		// Attributes and methods of the base class
		// ...
	}

	// New class (subclass), derives from Shape
	public static class Rectangle extends Shape {
		// Attributes and methods of the new class
		// ...
	}

	// Structure of a subclass object: the Animal() constructor also runs for a Cat object
	static class Animal {
		Animal() {
			System.out.println("Inside Animal(): "
				+ getClass().getSimpleName());
		}
	}

	static class Cat extends Animal { }

	public static void main(String[] args) {
		Shape s = new Rectangle();
		System.out.println(s instanceof Rectangle);   // true

		new Cat();      // Inside Animal(): Cat
		new Animal();   // Inside Animal(): Animal
	}
}

/* Expected output:
true
Inside Animal(): Cat
Inside Animal(): Animal
*/
