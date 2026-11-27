// Methods: Example Problems. Pass by value, nested calls and overload resolution.
public class MethodExampleProblems {

	// Example Problems (1)
	static int f(int x) {
		x = x * 2;
		return x + 1;
	}

	static int square(int n) { return n * n; }
	static int cube(int n) { return n * square(n); }

	// Example Problems (2)
	static int sum(int a, int b) { return a + b; }
	static double sum(double a, double b) { return a + b; }

	public static void main(String[] args) {
		// Example Problems (1)
		int a = 3;
		int b = f(a);
		System.out.println(a + " " + b);                       // 3 7
		System.out.println(f(f(1)));                           // 7
		// inside main:
		System.out.println(cube(2) + square(3));               // 17

		// Example Problems (2)
		// inside main:
		System.out.println(sum(2, 3.0));                       // 5.0
		System.out.println(sum(2, 3));                         // 5
		System.out.println(Math.max(Math.abs(-8), Math.sqrt(49)));   // 8.0
	}
}

/* Expected output:
3 7
7
17
5.0
5
8.0
*/
