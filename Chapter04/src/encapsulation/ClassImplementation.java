package encapsulation;

// Interface and implementation: the Car interface defines WHAT is done,
// the SportsCar class defines HOW it is done.
public class ClassImplementation {

	public interface Car {
		// Class interface: WHAT is done?
		public void drive();

		public void stop();
	}

	public static class SportsCar implements Car {
		// Class implementation: HOW is it done?
		private String brand;
		private int speed;

		public SportsCar(String brand) {
			this.brand = brand;
		}

		public void drive() {
			speed = 100;
			System.out.println(brand + " is moving: "
					+ speed + " km/h");
		}

		public void stop() {
			speed = 0;
			System.out.println(brand + " stopped.");
		}
	}

	public static void main(String[] args) {
		// in main:
		Car car = new SportsCar("Rüzgar");
		car.drive();   // Rüzgar is moving: 100 km/h
		car.stop();    // Rüzgar stopped.
	}
}

/* Expected output:
Rüzgar is moving: 100 km/h
Rüzgar stopped.
*/
