package polymorphism;

// What is not dynamically bound? Fields and static methods are chosen by the
// declared type of the reference (hiding); only instance methods are overridden.
public class NotDynamicallyBound {

	static class Animal {
		String kind = "mammal";

		static void info() {
			System.out.println("Animal.info()");
		}

		void introduce() {
			System.out.println("I am a " + kind);
		}
	}

	static class Dog extends Animal {
		String kind = "dog"; // hides, does not override

		static void info() {
			System.out.println("Dog.info()");
		}

		@Override
		void introduce() {
			System.out.println("I am a " + kind);
		}
	}

	// Field Hiding and static: Code Tracing
	static class Trace {
		static class Animal {
			String kind = "mammal";
			static String info() { return "Animal.info"; }
			String introduce() { return "I am a " + kind; }
		}
		static class Dog extends Animal {
			String kind = "dog";             // hides
			static String info() { return "Dog.info"; }
			String introduce() { return "I am a " + kind; }
		}
	}

	// h.info(): calling a static method through an object is the trap the slide shows
	@SuppressWarnings("static")
	public static void main(String[] args) {
		Animal h = new Dog();
		System.out.println(h.kind);  // mammal
		h.info();                    // Animal.info()
		h.introduce();               // I am a dog

		Trace.Animal h2 = new Trace.Dog();
		System.out.println(h2.kind);                   // mammal
		System.out.println(h2.info());                 // Animal.info
		System.out.println(h2.introduce());            // I am a dog
		System.out.println(((Trace.Dog) h2).kind);     // dog
	}
}

/* Expected output:
mammal
Animal.info()
I am a dog
mammal
Animal.info
I am a dog
dog
*/
