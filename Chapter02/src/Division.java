// Reading Error Messages: division by zero compiles but throws
// ArithmeticException at run time. Here it is caught and the message is printed.
public class Division {
	public static void main(String[] args) {
		int a = 10, b = 0;
		try {
			System.out.println(a / b);
		} catch (ArithmeticException e) {
			// In the slides: Exception in thread "main" java.lang.ArithmeticException: / by zero
			//                    at Division.main(Division.java:4)
			System.out.println(e);  // java.lang.ArithmeticException: / by zero
		}
	}
}

/* Expected output:
java.lang.ArithmeticException: / by zero
*/
