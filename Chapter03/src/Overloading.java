// Method Overloading: same name, different parameter list; the compiler chooses by the arguments.
public class Overloading {
	static int sum(int a, int b) {
		return a + b;
	}
	static double sum(double a, double b) {
		return a + b;
	}
	static int sum(int a, int b, int c) {
		return a + b + c;
	}

	public static void main(String[] args) {
		System.out.println(sum(2, 3));          // 5
		System.out.println(sum(2.5, 1.2));      // 3.7
		System.out.println(sum(1, 2, 3));       // 6

		// Overloading: Code Tracing
		System.out.println(sum(4, 6));          // 10
		System.out.println(sum(4, 2.5));        // 6.5  (4 -> 4.0, the double version)
		System.out.println(sum(7, 1, 2));       // 10
		System.out.println(sum('A', 1));        // 66   ('A' -> 65, the int version)
	}
}

/* Expected output:
5
3.7
6
10
6.5
10
66
*/
