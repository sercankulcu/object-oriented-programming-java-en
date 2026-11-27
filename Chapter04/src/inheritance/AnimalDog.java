package inheritance;

// Animal and Dog: Dog takes the common attributes from Animal, overrides
// speak() and adds only its own playBall().
public class AnimalDog {

	public static class Animal {
		private String name;     // common attributes
		private int age;
		private double health;

		public Animal(String name, int age) {
			this.name = name;
			this.age = age;
			this.health = 100.0;
		}
		public String getName() { return name; }   // access to private name
		public int getAge() { return age; }
		public void speak() {
			System.out.println("This animal speaks.");
		}
		public void sleep() {
			health += 5;
			System.out.println(name + " slept. Health: " + health);
		}
	}

	public static class Dog extends Animal {
		public Dog(String name, int age) {
			super(name, age);   // the superclass constructor fills the fields
		}
		@Override
		public void speak() {   // changes the inherited behavior
			System.out.println(getName() + " barks.");
		}
		public void playBall() { // behavior only Dog has
			System.out.println(getName() + " is playing ball!");
		}
	}

	public static void main(String[] args) {
		Dog dog = new Dog("Karabaş", 4);
		dog.speak();      // Karabaş barks.                  (Dog's version)
		dog.playBall();   // Karabaş is playing ball!        (Dog only)
		dog.sleep();      // Karabaş slept. Health: 105.0    (inherited from Animal)

		new Animal("Pamuk", 2).speak();   // This animal speaks.
	}
}

/* Expected output:
Karabaş barks.
Karabaş is playing ball!
Karabaş slept. Health: 105.0
This animal speaks.
*/
