package abstractclasses;

// Sealed interface: only the types in the permits list may implement it.
// Because the Java 21 switch covers all subtypes, no default branch is needed.
public class SealedInterface {

	public sealed interface Animal permits Cat, Dog {
		void move();
	}

	static final class Cat implements Animal {
		public void move() {
			System.out.println("Cat walks silently");
		}
	}

	static non-sealed class Dog implements Animal {
		public void move() {
			System.out.println("Dog runs");
		}
	}

	static class Kangal extends Dog {   // open
		public void move() {
			System.out.println("Kangal guards the flock");
		}
	}

	// Java 21: the switch covers all subtypes,
	// no default branch is needed
	static String kind(Animal h) {
		return switch (h) {
			case Cat k -> "cat";
			case Dog k -> "dog";
		};
	}

	public static void main(String[] args) {
		Animal[] animals =
			{ new Cat(), new Dog(), new Kangal() };
		for (Animal h : animals) {
			h.move();
			System.out.println(kind(h));
		}
		// Cat walks silently
		// cat
		// Dog runs
		// dog
		// Kangal guards the flock
		// dog
	}
}

/* Expected output:
Cat walks silently
cat
Dog runs
dog
Kangal guards the flock
dog
*/
