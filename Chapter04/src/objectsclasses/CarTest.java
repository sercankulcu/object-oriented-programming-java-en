package objectsclasses;

// Defining and using a class: the fields and methods of the Car class,
// creating two separate objects and calling their methods.
public class CarTest {

	static class Car {
		// Fields
		String brand;
		String model;
		int year;
		String color;

		// Methods
		void drive() {
			System.out.println(brand + " is moving.");
		}

		void stop() {
			System.out.println(brand + " stopped.");
		}

		void signal() {
			System.out.println(brand + " is signaling.");
		}
	}

	public static void main(String[] args) {
		Car car1 = new Car();
		car1.brand = "Toyota";
		car1.model = "Corolla";
		car1.year = 2022;
		car1.color = "Gray";

		Car car2 = new Car();
		car2.brand = "Ford";
		car2.model = "Mustang";
		car2.year = 2023;
		car2.color = "Blue";

		car1.drive();       // Toyota is moving.
		car2.signal();      // Ford is signaling.
		car1.stop();        // Toyota stopped.
	}
}

/* Expected output:
Toyota is moving.
Ford is signaling.
Toyota stopped.
*/
