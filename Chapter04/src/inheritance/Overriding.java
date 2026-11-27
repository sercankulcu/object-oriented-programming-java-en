package inheritance;

// Method overriding and overloading, and the mistakes caught
// by the @Override annotation.
public class Overriding {

	static class Shape {
		public void draw() {
			System.out.println("Drawing a shape.");
		}
	}

	static class Rectangle extends Shape {
		// override the inherited method
		@Override
		public void draw() {             // overriding
			System.out.println("Drawing a rectangle.");
		}
		public void draw(String color) {  // overloading
			System.out.println("Drawing a " + color + " rectangle.");
		}

		// in the subclass: void draw()
		// compile error: draw() in Rectangle cannot override
		//   draw() in Shape
		//   attempting to assign weaker access
		//   privileges; was public

		// in the subclass: public int draw()
		// compile error: draw() in Rectangle cannot override
		//   draw() in Shape
		//   return type int is not compatible
		//   with void

		//     @Override
		//     public void Draw() { ... }
		// compile error: method does not override or implement
		//   a method from a supertype
	}

	public static void main(String[] args) {
		new Shape().draw();        // Drawing a shape.
		new Rectangle().draw();    // Drawing a rectangle.

		Rectangle r = new Rectangle();
		r.draw("Blue");            // Drawing a Blue rectangle.
	}
}

/* Expected output:
Drawing a shape.
Drawing a rectangle.
Drawing a Blue rectangle.
*/
