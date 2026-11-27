package inheritance;

// is-a (inheritance) and has-a (composition): a Car is a Vehicle and has an Engine.
// Multiple inheritance: Java extends a single class, but can implement several interfaces.
public class IsAHasA {

	public static class Vehicle {
		protected int speed;
		public void accelerate(int amount) {
			speed += amount;
		}
	}

	public static class Engine {
		private int horsepower;
		public Engine(int horsepower) { this.horsepower = horsepower; }
		public void start() {
			System.out.println("Engine started: " + horsepower + " HP");
		}
	}

	// Is-a relationship (inheritance)
	public static class Car extends Vehicle {
		// Has-a relationship (composition)
		private Engine engine;

		public Car(int horsepower) {
			engine = new Engine(horsepower);
		}
		public void drive() {
			engine.start();     // delegate to Engine
			accelerate(50);     // inherited from Vehicle
			System.out.println("Speed: " + speed
							   + " km/h");
		}
	}

	// Multiple inheritance
	// class D extends B, C { }   // invalid
	// compile error: '{' expected

	interface Chargeable { void charge(); }

	static class ElectricCar extends Car
						  implements Chargeable {
		ElectricCar(int horsepower) { super(horsepower); }
		@Override
		public void charge() {
			System.out.println("Charging.");
		}
	}

	public static void main(String[] args) {
		new Car(110).drive();
		// Engine started: 110 HP
		// Speed: 50 km/h

		ElectricCar e = new ElectricCar(150);
		e.charge();    // Charging.
		e.drive();
		// Engine started: 150 HP
		// Speed: 50 km/h
	}
}

/* Expected output:
Engine started: 110 HP
Speed: 50 km/h
Charging.
Engine started: 150 HP
Speed: 50 km/h
*/
