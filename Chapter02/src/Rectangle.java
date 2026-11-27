// The object-oriented paradigm: data (width, height) and behavior (area) in one class.
// The Prolog example on the same slide (parent/grandparent rule) shows the logic
// paradigm; Java has no equivalent, so it is only mentioned here.
public class Rectangle {
	double width, height;    // data (state)

	Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}

	double area() {          // behavior
		return width * height;
	}

	public static void main(String[] args) {
		Rectangle r = new Rectangle(3, 4);
		System.out.println("Area: " + r.area());  // Area: 12.0
	}
}

/* Expected output:
Area: 12.0
*/
