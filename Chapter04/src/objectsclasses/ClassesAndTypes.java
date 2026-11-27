package objectsclasses;

import java.io.Serializable;

// Classes and types: an object has the type of its class, of its
// superclasses and of every interface it implements.
public class ClassesAndTypes {

	interface Printable {
		void print();
	}

	interface Runner {
		void run();
	}

	static class Animal implements Printable, Serializable {
		private static final long serialVersionUID = 1L;
		String name;
		Animal(String name) {
			this.name = name;
		}
		public void print() {
			System.out.println("Animal: " + name);
		}
	}

	static class Dog extends Animal implements Runner {
		private static final long serialVersionUID = 1L;
		Dog(String name) {
			super(name);
		}
		public void run() {
			System.out.println(name + " is running.");
		}
	}

	public static void main(String[] args) {
		var winner = new Dog("Karabaş");
		winner.print();      // Animal: Karabaş
		winner.run();        // Karabaş is running.
		System.out.println(winner instanceof Animal);        // true
		System.out.println(winner instanceof Printable);     // true
		System.out.println(winner instanceof Runner);        // true
		System.out.println(winner instanceof Serializable);  // true
	}
}

/* Expected output:
Animal: Karabaş
Karabaş is running.
true
true
true
true
*/
