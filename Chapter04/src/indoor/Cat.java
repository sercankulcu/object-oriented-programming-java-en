package indoor;     // another package

import animals.Animal;

// protected: a subclass in another package uses the inherited name field and
// the heal method; but it cannot reach the protected field of another
// object of type Animal.
public class Cat extends Animal {
	public Cat(String name) { super(name); }
	public void sleep() {
		// protected field: allowed
		System.out.println(name + " is sleeping.");
		// health += 5;  // private: error
		// compile error: health has private access in Animal
		heal(5);   // protected method
		System.out.println("Health: "
						   + getHealth());
	}

	void compare(Cat k, Animal h) {
		System.out.println(name);    // own field
		System.out.println(k.name);  // via Cat
		// System.out.println(h.name);  // via Animal
		// indoor/Cat.java:8: error: name has protected access in Animal
		System.out.println(h.getHealth());
	}

	public static void main(String[] args) {
		Cat cat = new Cat("Mavi");
		cat.sleep();
		// Mavi is sleeping.
		// Health: 105.0
		cat.compare(new Cat("Tekir"), new Animal("Karabaş"));
		// Mavi
		// Tekir
		// 100.0
	}
}

/* Expected output:
Mavi is sleeping.
Health: 105.0
Mavi
Tekir
100.0
*/
