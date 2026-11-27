package inheritance;

// The super keyword: super(...) calls the superclass constructor, super.method()
// calls the superclass version. super chain: each class calls the one above it.
public class SuperKeyword {

	static class Animal {
		private String name;
		private double health;
		Animal(String name) {
			this.name = name;
			health = 100.0;
		}
		@Override
		public String toString() {
			return "Name: " + name + ", Health: " + health;
		}
	}

	static class Cat extends Animal {
		private boolean indoor;

		Cat(String name, boolean indoor) {
			super(name);         // Animal(String)
			this.indoor = indoor;  // its own data
		}

		@Override
		public String toString() {
			return super.toString()   // Animal's
				   + ", Indoor: " + indoor;
		}
	}

	// super Chain: Code Tracing
	static class Chain {
		static class LivingThing {
			void introduce() { System.out.println("I'm alive"); }
		}
		static class Animal extends LivingThing {
			void introduce() {
				super.introduce();
				System.out.println("I'm an animal");
			}
		}
		static class Cat extends Animal {
			void introduce() {
				super.introduce();
				System.out.println("I'm a cat");
			}
		}
	}

	public static void main(String[] args) {
		System.out.println(new Cat("Mavi", true));   // Name: Mavi, Health: 100.0, Indoor: true

		new Chain.Cat().introduce();
		// I'm alive
		// I'm an animal
		// I'm a cat
	}
}

/* Expected output:
Name: Mavi, Health: 100.0, Indoor: true
I'm alive
I'm an animal
I'm a cat
*/
