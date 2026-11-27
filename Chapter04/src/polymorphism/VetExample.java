package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Polymorphic parameter and return value: examine() accepts every Animal
// subclass; adopt() returns an Animal and hides the actual type.
public class VetExample {

	static class Vet {
		void examine(Animal h) {     // any subclass
			System.out.print("Exam: ");
			h.makeSound();
		}
		static Animal adopt(String kind) { // hidden
			if (kind.equals("cat")) return new Cat();
			return new Dog();
		}
	}

	public static void main(String[] args) {
		Vet v = new Vet();
		v.examine(new Cat());                   // Exam: Meow!
		Animal h = Vet.adopt("dog");
		v.examine(h);                           // Exam: Woof woof!
		System.out.println(h.getClass().getSimpleName());   // Dog
	}
}

/* Expected output:
Exam: Meow!
Exam: Woof woof!
Dog
*/
