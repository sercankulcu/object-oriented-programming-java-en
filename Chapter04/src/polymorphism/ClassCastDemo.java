package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// ClassCastException: a downcast compiles, but if the object is not of that type
// it fails at run time. Check the type with instanceof first.
public class ClassCastDemo {

	public static void main(String[] args) {
		// ClassCastException
		try {
			Animal h4 = new Cat();
			Dog k4 = (Dog) h4; // compiles!
			k4.bark();
		} catch (ClassCastException e) {
			System.out.println("java.lang.ClassCastException: " + e.getMessage());
			// class polymorphism.ExampleHierarchy$Cat cannot be cast to class polymorphism.ExampleHierarchy$Dog ...
		}
		try {
			Dog k5 = (Dog) new Animal(); // compiles!
			k5.bark();
		} catch (ClassCastException e) {
			System.out.println("java.lang.ClassCastException: " + e.getMessage());
			// class polymorphism.ExampleHierarchy$Animal cannot be cast to class polymorphism.ExampleHierarchy$Dog ...
		}

		// ClassCastException: Code Tracing
		// On the slide, an uncaught error stops the program, "Done" is not printed.
		try {
			Animal h1 = new Dog();
			Animal h2 = new Cat();
			Dog k1 = (Dog) h1;
			k1.bark();                        // Dog barks
			Dog k2 = (Dog) h2;                // ClassCastException
			k2.bark();
			System.out.println("Done");
		} catch (ClassCastException e) {
			System.out.println("Exception in thread \"main\"");
			System.out.println("java.lang.ClassCastException");
		}

		// Safe Cast with instanceof
		Animal[] animals = {new Dog(), new Cat(), new Animal()};
		for (Animal x : animals) {
			if (x instanceof Dog) {
				Dog kk = (Dog) x;
				kk.bark();
			} else if (x instanceof Cat) {
				((Cat) x).scratch();
			} else {
				System.out.println("No special behavior");
			}
		}
		// Dog barks
		// Cat scratches
		// No special behavior

		for (Animal x : animals) {
			if (x instanceof Dog kk) {
				kk.bark(); // the cast is automatic
			}
		}
		// Dog barks

		// Safe Cast with instanceof: Code Tracing
		Animal[] array = {new Cat(), new Animal(), new Dog()};
		for (Animal x : array) {
			if (x instanceof Dog) {
				((Dog) x).bark();
			} else if (x instanceof Cat) {
				((Cat) x).scratch();
			} else {
				System.out.println("No special behavior");
			}
		}
		// Cat scratches
		// No special behavior
		// Dog barks
	}
}

/* Expected output:
java.lang.ClassCastException: class polymorphism.ExampleHierarchy$Cat cannot be cast to class polymorphism.ExampleHierarchy$Dog (polymorphism.ExampleHierarchy$Cat and polymorphism.ExampleHierarchy$Dog are in unnamed module of loader 'app')
java.lang.ClassCastException: class polymorphism.ExampleHierarchy$Animal cannot be cast to class polymorphism.ExampleHierarchy$Dog (polymorphism.ExampleHierarchy$Animal and polymorphism.ExampleHierarchy$Dog are in unnamed module of loader 'app')
Dog barks
Exception in thread "main"
java.lang.ClassCastException
Dog barks
Cat scratches
No special behavior
Dog barks
Cat scratches
No special behavior
Dog barks
*/
