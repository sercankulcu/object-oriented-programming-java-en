package objectsclasses;

// Reference assignment: car2 = car1 does not create a new object; both
// variables point to the same object.
public class ReferenceAssignment {

	static class Car {
		private String brand;

		public Car(String brand) {
			this.brand = brand;
		}

		public String getBrand() {
			return brand;
		}

		public void setBrand(String brand) {
			this.brand = brand;
		}
	}

	public static void main(String[] args) {
		Car car1 = new Car("Toyota");
		Car car2 = car1;
		System.out.println("Car 1: " + car1.getBrand());   // Car 1: Toyota
		System.out.println("Car 2: " + car2.getBrand());   // Car 2: Toyota
		car2.setBrand("Ford");
		System.out.println("Car 1: " + car1.getBrand());   // Car 1: Ford
		car1 = null;
		System.out.println("Car 2: " + car2.getBrand());   // Car 2: Ford
	}
}

/* Expected output:
Car 1: Toyota
Car 2: Toyota
Car 1: Ford
Car 2: Ford
*/
