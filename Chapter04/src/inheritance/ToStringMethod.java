package inheritance;

// The Object class and toString: every class derives from Object. If toString is not
// written, Object's version gives "ClassName@hash"; once written, the object prints readably.
public class ToStringMethod {

	// The Object Class
	static class Empty {
		static class Point { }
		// what the compiler sees:
		// class Point extends Object { }
	}

	// Point without toString
	static class Plain {
		static class Point {
			private int x, y;
			Point(int x, int y) {
				this.x = x; this.y = y;
			}
			int getX() { return x; }
			int getY() { return y; }
		}
	}

	static class Point {
		private int x, y;
		Point(int x, int y) {
			this.x = x; this.y = y;
		}
		@Override
		public String toString() {
			return "Point[x=" + x + ", y=" + y + "]";
		}
	}

	public static void main(String[] args) {
		System.out.println(Empty.Point.class.getSuperclass().getSimpleName());   // Object

		System.out.println(new Plain.Point(3, 4));
		// inheritance.ToStringMethod$Plain$Point@28a418fc   (on the slide Point@28a418fc;
		// the package and outer class name are added, the value after @ can change on every run)

		Point n = new Point(3, 4);
		System.out.println(n);                 // Point[x=3, y=4]
		System.out.println("Position: " + n);  // Position: Point[x=3, y=4]
	}
}

/* Expected output:
Object
inheritance.ToStringMethod$Plain$Point@28a418fc
Point[x=3, y=4]
Position: Point[x=3, y=4]
*/
