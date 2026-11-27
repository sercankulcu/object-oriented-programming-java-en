package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Overloading is chosen at compile time: the declared type of the argument is
// looked at, and the most specific of the matching versions is taken.
public class OverloadingCompileTime {

	static void print(Animal h) {
		System.out.println("print(Animal)");
	}

	static void print(Dog k) {
		System.out.println("print(Dog)");
	}

	// Overloading: The Most Specific Version
	static void show(Object o) { System.out.println("show(Object)"); }
	static void show(Animal h) { System.out.println("show(Animal)"); }
	static void show(String s) { System.out.println("show(String)"); }

	public static void main(String[] args) {
		Dog dog = new Dog();
		Animal animal = dog;
		print(dog);               // print(Dog)
		print(animal);            // print(Animal)
		print((Dog) animal);      // print(Dog)

		show(new Cat());          // show(Animal)
		show("a");                // show(String)
		Object o = "a";
		show(o);                  // show(Object)
		show((Animal) null);      // show(Animal)
		// show(null);
		// compile error: reference to show is ambiguous
		//   both method show(Animal) in Main and
		//   method show(String) in Main match
	}
}

/* Expected output:
print(Dog)
print(Animal)
print(Dog)
show(Animal)
show(String)
show(Object)
show(Animal)
*/
