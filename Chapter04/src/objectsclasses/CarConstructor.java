package objectsclasses;

// Constructor example: the Car(model, color) constructor gives two
// objects different initial values (new Car(...): step by step).
public class CarConstructor {

	static class Car {
		private String model;
		private String color;

		public Car(String model, String color) {
			this.model = model;
			this.color = color;
		}

		public void printInfo() {
			System.out.println(model + " - " + color);
		}

		public static void main(String[] args) {
			Car sportsCar = new Car("2022", "RED");
			Car classicCar = new Car("2023", "WHITE");
			sportsCar.printInfo();    // 2022 - RED
			classicCar.printInfo();   // 2023 - WHITE
		}
	}

	public static void main(String[] args) {
		Car.main(args);
	}
}

/* Expected output:
2022 - RED
2023 - WHITE
*/
