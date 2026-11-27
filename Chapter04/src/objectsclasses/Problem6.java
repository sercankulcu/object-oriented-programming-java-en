package objectsclasses;

// Sample problem 6: in a class without equals, Object.equals compares
// references; int fields are compared by value with ==.
public class Problem6 {

	static class Point {
		int x, y;
		Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}

	public static void main(String[] args) {
		Point a = new Point(1, 2);
		Point b = new Point(1, 2);
		System.out.println(a.equals(b));   // false
		System.out.println(a.x == b.x);    // true
	}
}

/* Expected output:
false
true
*/
