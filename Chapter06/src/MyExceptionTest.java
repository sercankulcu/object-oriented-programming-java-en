// Using the custom exception: doWork throws MyException, main catches it.
public class MyExceptionTest {
	public static void main(String[] args) {
		try {
			doWork();
		} catch (MyException e) {
			System.out.println("Caught: " + e.getMessage());   // Caught: Custom error occurred.
		}
	}
	public static void doWork() throws MyException {
		if (true) {
			throw new MyException("Custom error occurred.");
		}
	}
}

/* Expected output:
Caught: Custom error occurred.
*/
