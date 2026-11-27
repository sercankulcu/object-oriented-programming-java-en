// Throwing with throw, check with CustomException, the throw/throws
// mix-up and forgetting to declare a checked exception.
public class ThrowExamples {

	// Choosing the Right Type and throw: Code Trace (the same method)
	public static void check(int value)
			throws CustomException {
		if (value < 0) {
			// Check a condition and throw
			throw new CustomException("Value cannot be negative!");
		}
		// Value is OK: carry on
		System.out.println("Value OK: " + value);
	}

	// throw and throws
	// if (x < 0) {
	//   throws new IllegalArgumentException("negative");
	// }
	// compile error: illegal start of expression (it must be throw, not throws)
	static void g(int x) {
		if (x < 0) {
			throw new IllegalArgumentException("negative");
		}
	}

	// static void f(int x) {
	//   if (x < 0) throw new Exception("negative");
	// }
	// compile error: unreported exception Exception;
	//   must be caught or declared to be thrown
	// Fix: declare it with throws Exception
	static void f(int x) throws Exception {
		if (x < 0) throw new Exception("negative");
	}

	public static void main(String[] args) {
		// Throwing with throw
		// throw new Exception("This is an exception!");  (alone: it is checked, it must be declared)
		try {
			throw new Exception("This is an exception!");
		} catch (Exception e) {
			System.out.println(e);   // java.lang.Exception: This is an exception!
		}

		try {
			check(5);    // Value OK: 5
			check(-3);
			check(8);
		} catch (CustomException e) {
			System.out.println("Caught: " + e.getMessage());   // Caught: Value cannot be negative!
		}

		try {
			g(-1);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: negative
		}
		try {
			f(-1);
		} catch (Exception e) {
			System.out.println(e);   // java.lang.Exception: negative
		}
	}
}

/* Expected output:
java.lang.Exception: This is an exception!
Value OK: 5
Caught: Value cannot be negative!
java.lang.IllegalArgumentException: negative
java.lang.Exception: negative
*/
