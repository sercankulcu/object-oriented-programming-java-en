// Propagation trace: the exception raised in divide also cuts compute short and is carried
// up the stack to the catch in main.
public class Propagation {
	static int divide(int a, int b) {
		System.out.println("divide started");
		int s = a / b;
		System.out.println("divide ended");
		return s;
	}
	static int compute(int x) {
		System.out.println("compute started");
		int r = divide(x, 0);
		System.out.println("compute ended");
		return r;
	}
	public static void main(String[] args) {
		try {
			int result = compute(10);                  // compute started, divide started
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			System.out.println("main: " + e.getMessage()); // main: / by zero
		}
		System.out.println("Program ended");           // Program ended
	}
}

/* Expected output:
compute started
divide started
main: / by zero
Program ended
*/
