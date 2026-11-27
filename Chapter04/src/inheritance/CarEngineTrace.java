package inheritance;

// Car and Engine: code tracing. Inheritance (speed, accelerate) and
// composition (engine) work together in the same class.
public class CarEngineTrace {

	static class Vehicle {
		protected int speed;
		void accelerate(int amount) { speed += amount; }
	}

	static class Engine {
		private int hp;
		Engine(int hp) { this.hp = hp; }
		void start() {
			System.out.println("Engine: " + hp + " hp");
		}
	}

	static class Car extends Vehicle {        // is-a
		private Engine engine;           // has-a
		Car(int hp) { engine = new Engine(hp); }
		void drive() {
			engine.start();  accelerate(50);
			System.out.println("Speed: " + speed);
		}
	}

	public static void main(String[] args) {
		new Car(90).drive();
		// Engine: 90 hp
		// Speed: 50
	}
}

/* Expected output:
Engine: 90 hp
Speed: 50
*/
