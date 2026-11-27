package inheritance;

// Substitution principle (Liskov): Square breaks the contract of Rectangle;
// code that expects a Rectangle gets a wrong result with a Square.
public class Substitution {

	static class Rectangle {
		protected int width, height;
		void setWidth(int width) { this.width = width; }
		void setHeight(int height) { this.height = height; }
		int area() { return width * height; }
	}

	static class Square extends Rectangle {
		@Override void setWidth(int k) { width = k; height = k; }
		@Override void setHeight(int k) { width = k; height = k; }
	}

	static void widen(Rectangle d) {
		d.setWidth(5);
		d.setHeight(4);
		System.out.println("Expected 20, got "
			+ d.area());
	}

	public static void main(String[] args) {
		widen(new Rectangle());   // Expected 20, got 20
		widen(new Square());      // Expected 20, got 16

		// Sample Problems (2): when the order changes, the last call wins
		Rectangle d = new Square();
		d.setHeight(4);
		d.setWidth(5);
		System.out.println(d.area());   // 25
	}
}

/* Expected output:
Expected 20, got 20
Expected 20, got 16
25
*/
