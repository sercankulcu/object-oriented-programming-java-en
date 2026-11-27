package polymorphism;

// equals and inheritance: the symmetry trap. When ColoredPoint narrows
// equals with instanceof, p.equals(k) is true but k.equals(p) is false.
public class EqualsSymmetry {

	static class Point {
		final int x, y;
		Point(int x, int y) { this.x = x; this.y = y; }
		@Override public boolean equals(Object o) {
			if (!(o instanceof Point)) return false;
			Point n = (Point) o;
			return x == n.x && y == n.y;
		}
		@Override public int hashCode() { return 31 * x + y; }
	}

	// hashCode is inherited from Point; the faulty equals on the slide is left as it is
	static class ColoredPoint extends Point {
		final String color;
		ColoredPoint(int x, int y, String color) {
			super(x, y);
			this.color = color;
		}
		@Override public boolean equals(Object o) {
			if (!(o instanceof ColoredPoint)) return false;
			ColoredPoint r = (ColoredPoint) o;
			return super.equals(r) && color.equals(r.color);
		}
	}

	public static void main(String[] args) {
		Point p = new Point(1, 2);
		ColoredPoint k =
			new ColoredPoint(1, 2, "red");
		System.out.println(p.equals(k)
			+ " " + k.equals(p));   // true false
	}
}

/* Expected output:
true false
*/
