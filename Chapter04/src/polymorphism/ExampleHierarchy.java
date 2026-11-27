package polymorphism;

// The two kinds of polymorphism: overloading (compile time) and overriding
// (run time). Animal, Dog, Cat: the shared class hierarchy of the deck.
public class ExampleHierarchy {

	public static class Animal {
		public void makeSound() { System.out.println("Animal sound"); }
		public void run()       { System.out.println("Animal runs"); }
		public void sleep()     { System.out.println("Animal sleeps"); }
	}

	public static class Dog extends Animal {
		@Override public void makeSound() { System.out.println("Woof woof!"); }
		@Override public void run() { System.out.println("Dog runs"); }
		public void bark() { System.out.println("Dog barks"); }
	}

	public static class Cat extends Animal {
		@Override public void makeSound() { System.out.println("Meow!"); }
		public void scratch() { System.out.println("Cat scratches"); }
	}

	static int add(int a, int b) {
		System.out.println("int version");
		return a + b;
	}

	static double add(double a, double b) {
		System.out.println("double version");
		return a + b;
	}

	public static void main(String[] args) {
		add(5, 3);     // int version
		add(3.5, 2.7); // double version

		Animal h1 = new Dog();
		Animal h2 = new Cat();

		h1.makeSound(); // Woof woof!
		h2.makeSound(); // Meow!
	}
}

/* Expected output:
int version
double version
Woof woof!
Meow!
*/
