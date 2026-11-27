package abstractclasses;

// Abstract class: concrete and abstract methods can live together; no object can
// be created from an abstract class, a subclass must implement the abstract methods.
public class AbstractClass {

	public abstract static class Shape {
		// Non-abstract (concrete) method
		void move(int x, int y) {
			System.out.println("Moved to (" + x + ", " + y + ")");
		}
		// Abstract method (must be implemented by subclasses)
		abstract void draw();
	}

	// Concrete subclass that implements draw()
	static class Triangle extends Shape {
		void draw() { System.out.println("Drawing a triangle"); }
	}

	// Abstract Methods: draw() is public abstract
	static class Separate {
		public abstract static class Shape {
			// Abstract method
			public abstract void draw();
		}

		// In a separate file:
		public static class Circle extends Shape {
			// implementing draw is mandatory
			public void draw() {
				System.out.println("Drawing a circle");
			}
		}
	}

	// No Object from an Abstract Class / new Square(3) Trace
	static class NamedShape {
		static abstract class Shape {
			private String name;
			Shape(String name) {
				this.name = name;
				System.out.println(name + " created");
			}
			abstract double area();
		}
		static class Square extends Shape {
			private double side;
			Square(double side) {
				super("Square");
				this.side = side;
			}
			double area() { return side * side; }
		}
	}

	public static void main(String[] args) {
		Shape u = new Triangle();
		u.draw();         // Drawing a triangle
		u.move(3, 4);     // Moved to (3, 4)

		Separate.Shape c = new Separate.Circle();
		c.draw();         // Drawing a circle

		// NamedShape.Shape s1 = new NamedShape.Shape("?");     // ERROR
		// compile error: Shape is abstract; cannot be instantiated
		NamedShape.Shape s2 = new NamedShape.Square(3);        // Square created   (the variable type may be abstract)
		NamedShape.Shape[] array = new NamedShape.Shape[3];    // the array holds only references
		System.out.println(array[0] + " " + s2.area());        // null 9.0

		NamedShape.Shape s = new NamedShape.Square(3);
		System.out.println(s.area());
		// Square created
		// 9.0
	}
}

/* Expected output:
Drawing a triangle
Moved to (3, 4)
Drawing a circle
Square created
null 9.0
Square created
9.0
*/
