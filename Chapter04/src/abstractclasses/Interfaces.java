package abstractclasses;

// Defining an interface, implementing it, and inheritance between interfaces.
// Interface methods are silently public abstract, fields are public static final.
public class Interfaces {

	public interface GeometricShape {
		// Abstract method (public abstract)
		void draw();
		// Constant (public static final)
		int SIDES = 4;
	}

	// The equivalent form the compiler sees
	static class Explicit {
		public interface GeometricShape {
			public abstract void draw();
			public static final int SIDES = 4;
		}
	}

	public static class Square implements GeometricShape {
		// implementing draw is mandatory
		public void draw() {
			System.out.println("Drawing a square");
		}
	}

	// Inheritance Between Interfaces
	public interface SquareShape extends GeometricShape {
		// may add methods or constants
		void special();
	}

	static class SpecialSquare implements SquareShape {
		public void draw() {
			System.out.println("Drawing a special square");
		}
		public void special() {
			System.out.println("Diagonal: " + Math.sqrt(2));
		}
	}

	public static void main(String[] args) {
		GeometricShape g = new Square();
		g.draw();                                           // Drawing a square
		System.out.println(GeometricShape.SIDES);           // 4
		System.out.println(Explicit.GeometricShape.SIDES);  // 4

		SquareShape k = new SpecialSquare();
		k.draw();               // Drawing a special square
		k.special();            // Diagonal: 1.4142135623730951
		GeometricShape g2 = k;  // can be assigned to the parent interface
		g2.draw();              // Drawing a special square
	}
}

/* Expected output:
Drawing a square
4
4
Drawing a special square
Diagonal: 1.4142135623730951
Drawing a special square
*/
