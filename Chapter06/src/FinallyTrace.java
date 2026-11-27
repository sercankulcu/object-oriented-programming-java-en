// finally trace: the finally block runs even before a return;
// when an error occurs, the return value of the catch is used.
public class FinallyTrace {
	static int divide(int a, int b) {
		try {
			System.out.println("try started");
			int s = a / b;
			System.out.println("try ended");
			return s;
		} catch (ArithmeticException e) {
			System.out.println("catch: " + e.getMessage());
			return -1;
		} finally {
			System.out.println("finally");
		}
	}
	public static void main(String[] args) {
		System.out.println("Result = " + divide(10, 2));   // try started, try ended, finally, Result = 5
		System.out.println("Result = " + divide(10, 0));   // try started, catch: / by zero, finally, Result = -1
	}
}

/* Expected output:
try started
try ended
finally
Result = 5
try started
catch: / by zero
finally
Result = -1
*/
