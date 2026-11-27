package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Dynamic binding: which method runs is decided at run time by looking at the
// actual type of the object; the search goes from the subclass upward.
public class DynamicBinding {

	public static void main(String[] args) {
		// Dynamic Binding
		Animal h = new Dog();
		h.run();        // Dog runs       (the method of class Dog)
		h.makeSound();  // Woof woof!     (the method of class Dog)
		h.sleep();      // Animal sleeps  (not in Dog -> Animal's)

		// Method Lookup: Bottom Up
		Animal h3 = new Dog();
		h3.run();     // Dog runs
		h3.sleep();   // Animal sleeps
		System.out.println(h3.toString());
		// polymorphism.ExampleHierarchy$Dog@6b884d57   (on the slide Dog@6b884d57; the hash can change)
		// h3.bark(); -> compile error

		// Polymorphic Array: Trace
		Animal[] animals = new Animal[3];
		animals[0] = new Dog();
		animals[1] = new Cat();
		animals[2] = new Animal();
		for (int i = 0; i < animals.length; i++) {
			animals[i].makeSound();
		}
		// Woof woof!
		// Meow!
		// Animal sound

		// Behind the Scenes: Method Table (javap -c output, the compiler writes the type Animal)
		// 47: invokevirtual #15  // Method Animal.run:()V
		// 52: invokevirtual #18  // Method Animal.makeSound:()V

		// Call Through the Method Table: Code Tracing
		Animal[] d = {new Dog(), new Cat()};
		for (Animal x : d) {
			x.run();
			x.makeSound();
		}
		// Dog runs
		// Woof woof!
		// Animal runs
		// Meow!
	}
}

/* Expected output:
Dog runs
Woof woof!
Animal sleeps
Dog runs
Animal sleeps
polymorphism.ExampleHierarchy$Dog@5305068a
Woof woof!
Meow!
Animal sound
Dog runs
Woof woof!
Animal runs
Meow!
*/
