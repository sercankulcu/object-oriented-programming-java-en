package abstractclasses;

// Multiple interfaces: Duck extends one class and implements two interfaces.
// Different interface references see different aspects of the same object.
public class MultipleInterfaces {

	static class Animal {
		String name;
		Animal(String name) { this.name = name; }
	}

	interface Flyable { void fly(); }
	interface Swimmable { void swim(); }

	static class Duck extends Animal implements Flyable, Swimmable {
		Duck(String name) { super(name); }
		public void fly() { System.out.println(name + " is flying"); }
		public void swim() { System.out.println(name + " is swimming"); }
	}

	// Which One to Choose? Shared state in the abstract class, abilities in interfaces
	static class Choice {
		interface Noisy { String sound(); }
		abstract static class Animal implements Noisy {
			String name;
			Animal(String name) { this.name = name; }
		}
		static class Duck extends Animal implements Flyable, Swimmable {
			Duck(String name) { super(name); }
			public String sound() { return "quack"; }
			public void fly() { System.out.println(name + " is flying"); }
			public void swim() { System.out.println(name + " is swimming"); }
		}
	}

	public static void main(String[] args) {
		Duck o = new Duck("Donald");
		Flyable u = o;
		Swimmable y = o;
		u.fly();                       // Donald is flying
		y.swim();                      // Donald is swimming
		// u.swim();   compile error!
		System.out.println(o.name);    // Donald
		System.out.println(u == o);    // true

		Choice.Animal h = new Choice.Duck("Daisy");
		System.out.println(h.name + ": " + h.sound());   // Daisy: quack
	}
}

/* Expected output:
Donald is flying
Donald is swimming
Donald
true
Daisy: quack
*/
