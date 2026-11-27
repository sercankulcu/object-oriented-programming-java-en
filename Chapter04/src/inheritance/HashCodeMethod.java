package inheritance;

import java.util.HashSet;
import java.util.Objects;

// equals and hashCode together: equal objects must give the same hash code so
// that a HashSet finds them in the same bucket and does not add them again.
public class HashCodeMethod {

	public static class Point {
		private int x, y;
		public Point(int x, int y) {
			this.x = x; this.y = y;
		}
		@Override public boolean equals(Object o) {
			return (o instanceof Point n)
				   && x == n.x && y == n.y;
		}
		@Override public int hashCode() {
			return Objects.hash(x, y);
		}
		@Override public String toString() {
			return "Point[x=" + x + ", y=" + y + "]";
		}
	}

	// HashSet, equals and hashCode: code tracing version
	static class Trace {
		static class Point {
			private int x, y;
			Point(int x, int y) {
				this.x = x; this.y = y;
			}
			public boolean equals(Object o) {
				if (!(o instanceof Point)) return false;
				Point n = (Point) o;
				return x == n.x && y == n.y;
			}
			public int hashCode() {
				return Objects.hash(x, y);  // 31*(31 + x) + y
			}
		}
	}

	public static void main(String[] args) {
		HashSet<Point> set = new HashSet<>();
		set.add(new Point(3, 4));
		set.add(new Point(3, 4));
		System.out.println(set.size() + " "
			+ set.contains(new Point(3, 4)));   // 1 true

		HashSet<Trace.Point> set2 = new HashSet<>();
		set2.add(new Trace.Point(3, 4));
		set2.add(new Trace.Point(4, 3));
		set2.add(new Trace.Point(3, 4));
		System.out.println(set2.size());                              // 2
		System.out.println(set2.contains(new Trace.Point(4, 3)));     // true
		System.out.println(new Trace.Point(3, 4).hashCode());         // 1058 = 31*(31+3)+4
	}
}

/* Expected output:
1 true
2
true
1058
*/
