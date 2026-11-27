// try-catch flow: when an error occurs the rest of the try is skipped, the catch runs,
// and the program continues after the catch.
public class DivideDemo {
	public static void main(String[] args) {
		int num = 10, den = 0;
		System.out.println("Start");                   // Start
		try {
			System.out.println("Before divide");       // Before divide
			int result = num / den;
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			System.out.println("Error: " + e.getMessage()); // Error: / by zero
		}
		System.out.println("Done");                    // Done
	}
}

/* Expected output:
Start
Before divide
Error: / by zero
Done
*/
