package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Reference type and object type: references of several types can point to one object.
// Upcasting is automatic; downcasting is written explicitly.
public class ReferenceTypes {

	public static void main(String[] args) {
		// One Object, Three References
		// Reference to a Dog object
		Dog dog = new Dog();
		// An Animal reference can point to the Dog
		Animal animal = dog;
		// An Object reference can too
		Object object = animal;
		System.out.println(dog == animal);        // true
		System.out.println(animal == object);     // true
		System.out.println(object.getClass());
		// class polymorphism.ExampleHierarchy$Dog   (on the slide: class Dog)

		// Reference Type and Object Type
		Animal h = new Dog();
		// declared type: Animal
		// actual type:   Dog
		h.makeSound();   // Woof woof!
		// animal.bark(); // compile error
		// compile error: cannot find symbol
		//   symbol:   method bark()
		//   location: variable animal of type Animal

		// Reference Rule
		// Dog is a subtype of Animal
		Animal animal2 = new Dog();
		Object object2 = new Cat();
		System.out.println(animal2 instanceof Dog && object2 instanceof Cat);   // true
		// Animal is the superclass of Dog
		// Dog dog = new Animal();
		// compile error: incompatible types:
		//   Animal cannot be converted to Dog

		// Upcasting and Downcasting
		Animal h0 = dog;            // up: automatic
		Animal h1 = (Animal) dog;   // unnecessary
		System.out.println(h0 == h1);   // true
		Dog k = (Dog) h;            // down: explicit
		k.bark();                   // Dog barks

		// Downcasting
		Animal h2 = new Dog();
		Dog k2 = (Dog) h2;
		k2.bark();                  // Dog barks
		((Dog) h2).bark();          // Dog barks   (in one line)
		// (Dog) h2.bark();   // wrong
		// compile error: not a statement
		// String s = (Dog) h2.name();
		// // h2.name() is looked up first -> not in Animal
		// compile error: cannot find symbol
		//   symbol:   method name()
		//   location: variable h2 of type Animal
	}
}

/* Expected output:
true
true
class polymorphism.ExampleHierarchy$Dog
Woof woof!
true
true
Dog barks
Dog barks
Dog barks
*/
