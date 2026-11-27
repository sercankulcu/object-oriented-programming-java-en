package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Overloading and overriding together: first the compiler chooses the version by the
// declared type, then at run time the method of the object's actual type runs.
public class OverloadingAndOverriding {

	static void print(Animal h) {
		System.out.print("print(Animal): ");
		h.makeSound();
	}

	static void print(Dog k) {
		System.out.print("print(Dog): ");
		k.makeSound();
	}

	public static void main(String[] args) {
		Animal animal = new Dog();
		Animal other = new Cat();
		print(animal);            // print(Animal): Woof woof!
		print(other);             // print(Animal): Meow!
		print((Dog) animal);      // print(Dog): Woof woof!
	}
}

/* Expected output:
print(Animal): Woof woof!
print(Animal): Meow!
print(Dog): Woof woof!
*/
