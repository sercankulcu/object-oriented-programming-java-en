package polymorphism;

// Example: shape hierarchy. The abstract Shape gives the subclasses a common interface;
// each object in the array runs its own area() and draw() version.
public class ShapeHierarchy {

	abstract static class Shape {
		private String name;

		public Shape(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}

		public abstract double area();

		public abstract double perimeter();

		public void draw() {
			System.out.println(name + " drawn.");
		}
	}

	static class Square extends Shape {
		private double side;
		public Square(double side) {
			super("Square");
			this.side = side;
		}
		@Override
		public double area() {
			return side * side;
		}
		@Override
		public double perimeter() {
			return 4 * side;
		}
		@Override
		public void draw() {
			System.out.println("Square drawn: side " + side);
		}
	}

	static class Rectangle extends Shape {
		private double width;
		private double height;
		public Rectangle(double width, double height) {
			super("Rectangle");
			this.width = width;
			this.height = height;
		}
		@Override
		public double area() {
			return width * height;
		}
		@Override
		public double perimeter() {
			return 2 * (width + height);
		}
		// draw() is not overridden -> Shape's is used
	}

	static class Circle extends Shape {
		private double radius;
		public Circle(double radius) {
			super("Circle");
			this.radius = radius;
		}
		@Override
		public double area() {
			return Math.PI * radius * radius;
		}
		@Override
		public double perimeter() {
			return 2 * Math.PI * radius;
		}
		@Override
		public void draw() {
			System.out.println("Circle drawn: radius " + radius);
		}
	}

	// Why Polymorphism? The bad way: a separate branch for each kind
	static double badArea(Shape s) {
		double area;
		if (s instanceof Square) {
			area = ((Square) s).area();
		} else if (s instanceof Rectangle) {
			area = ((Rectangle) s).area();
		} else if (s instanceof Circle) {
			area = ((Circle) s).area();
		} else {
			area = 0; // a new kind was forgotten!
		}
		return area;
	}

	// The good way: dynamic binding
	static double totalArea(Shape[] array) {
		double total = 0;
		for (Shape shape : array) {
			// each object its own area
			total += shape.area();
		}
		return total;
	}

	public static void main(String[] args) {
		Shape[] shapes = new Shape[3];
		shapes[0] = new Square(5);
		shapes[1] = new Rectangle(4, 6);
		shapes[2] = new Circle(7);

		for (Shape shape : shapes) {
			System.out.println(shape.getName()
				+ " area: " + shape.area());
			shape.draw();
		}
		// Square area: 25.0
		// Square drawn: side 5.0
		// Rectangle area: 24.0
		// Rectangle drawn.
		// Circle area: 153.93804002589985
		// Circle drawn: radius 7.0

		System.out.println(badArea(shapes[1]));       // 24.0
		System.out.println(totalArea(shapes));        // 202.93804002589985
		System.out.println(shapes[0].perimeter() + " " + shapes[1].perimeter());   // 20.0 20.0
	}
}

/* Expected output:
Square area: 25.0
Square drawn: side 5.0
Rectangle area: 24.0
Rectangle drawn.
Circle area: 153.93804002589985
Circle drawn: radius 7.0
24.0
202.93804002589985
20.0 20.0
*/
