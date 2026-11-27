package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Arrays are covariant: a Dog[] can be assigned to an Animal[] variable, but writing an
// element of the wrong type throws ArrayStoreException at run time. Generics do not allow this.
public class ArrayStore {

	public static void main(String[] args) {
		try {
			Dog[] dogs = new Dog[2];
			Animal[] animals = dogs;         // compiles
			animals[0] = new Dog();
			System.out.println("first assignment done");   // first assignment done
			animals[1] = new Cat();          // compiles but...
			System.out.println("not reached");
		} catch (ArrayStoreException e) {
			System.out.println("java.lang.ArrayStoreException: " + e.getMessage());
			// java.lang.ArrayStoreException: polymorphism.ExampleHierarchy$Cat   (on the slide: Cat)
		}

		// List<Animal> l = new ArrayList<Dog>();
		// compile error: incompatible types: ArrayList<Dog>
		//   cannot be converted to List<Animal>

		// Sample Problem 4: Object[] d = new String[1]; d[0] = 1;
		try {
			Object[] d = new String[1];
			d[0] = 1;
		} catch (ArrayStoreException e) {
			System.out.println("ArrayStoreException: " + e.getMessage());   // ArrayStoreException: java.lang.Integer
		}
	}
}

/* Expected output:
first assignment done
java.lang.ArrayStoreException: polymorphism.ExampleHierarchy$Cat
ArrayStoreException: java.lang.Integer
*/
