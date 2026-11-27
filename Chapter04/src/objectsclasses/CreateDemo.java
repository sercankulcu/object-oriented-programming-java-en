package objectsclasses;

import java.util.Scanner;

// Creating objects: Scanner, StringBuilder and String objects with new.
// Instead of the keyboard, the Scanner reads from the fixed string "21".
public class CreateDemo {

	// Example classes from the "How Is an Object Created?" slide
	static class Car {
		String brand;
		String model;
		int year;
		Car(String brand, String model, int year) {
			this.brand = brand;
			this.model = model;
			this.year = year;
		}
	}

	static class Book {
	}

	public static void main(String[] args) {
		Scanner in = new Scanner("21");       // input: 21 (instead of System.in)
		StringBuilder text = new StringBuilder("Java");
		String title = "Objects";             // shortcut
		String author = new String("Sercan"); // long way
		text.append(" 21");
		System.out.println(text + " / " + title);   // Java 21 / Objects
		System.out.println(author.length());        // 6
		System.out.println(in.nextInt() * 2);       // 42
		in.close();

		// ClassName objectName = new ClassName(arguments);
		Car corolla = new Car("Toyota", "Corolla", 2022);
		Book book = new Book();
		System.out.println(corolla.brand + " " + corolla.model + " " + corolla.year);  // Toyota Corolla 2022
		System.out.println(book != null);             // true
	}
}

/* Expected output:
Java 21 / Objects
6
42
Toyota Corolla 2022
true
*/
