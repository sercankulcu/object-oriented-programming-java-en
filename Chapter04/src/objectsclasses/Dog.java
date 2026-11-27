package objectsclasses;

// Initializer order: the static block runs once when the class is
// loaded, the instance initializer runs before the constructor for every object.
public class Dog {
	String name;                // field
	Dog(String name) {          // constructor
		this.name = name;
		System.out.println(name);
	}
	String bark() {             // instance method
		return name + " woof woof!";
	}
	static {                    // static initializer
		System.out.println("Dogs!");
	}
	{                           // instance initializer
		System.out.println("Creating a dog.");
	}
	public static void main(String... strings) {
		var d1 = new Dog("Kara");
		var d2 = new Dog("Gece");
		d2.bark();              // the returned value is not used
		// Dogs!
		// Creating a dog.
		// Kara
		// Creating a dog.
		// Gece
		System.out.println(d1.bark());   // Kara woof woof!
	}
}

/* Expected output:
Dogs!
Creating a dog.
Kara
Creating a dog.
Gece
Kara woof woof!
*/
