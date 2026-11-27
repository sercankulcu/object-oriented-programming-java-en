package objectsclasses;

// Rectangle class: a constructor and methods that compute the area and
// perimeter; two objects give different results with the same methods.
public class RectangleTest {

	static class Rectangle {
		private double length;     // length of the rectangle
		private double width;      // width of the rectangle

		// Constructor
		public Rectangle(double length, double width) {
			this.length = length;
			this.width = width;
		}

		public double area() {      // computes the area
			return length * width;
		}

		public double perimeter() {     // computes the perimeter
			return 2 * (length + width);
		}
	}

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(5.0, 3.0);
		Rectangle square = new Rectangle(5.0, 5.0);
		double area = rectangle.area();
		double perimeter = rectangle.perimeter();
		System.out.println("Area: " + area
				+ " Perimeter: " + perimeter);   // Area: 15.0 Perimeter: 16.0
		area = square.area();
		perimeter = square.perimeter();
		System.out.println("Area: " + area
				+ " Perimeter: " + perimeter);   // Area: 25.0 Perimeter: 20.0
	}
}

/* Expected output:
Area: 15.0 Perimeter: 16.0
Area: 25.0 Perimeter: 20.0
*/
