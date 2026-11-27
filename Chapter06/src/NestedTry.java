// Nested try trace: if the inner catch cannot catch the exception, the inner finally runs
// and the exception passes to the outer catch.
public class NestedTry {
	public static void main(String[] args) {
		try {
			System.out.println("Outer try");              // Outer try
			try {
				System.out.println("Inner try");          // Inner try
				String s = null;
				System.out.println(s.length());
			} catch (ArithmeticException e) {
				System.out.println("Inner catch");
			} finally {
				System.out.println("Inner finally");      // Inner finally
			}
			System.out.println("Outer try cont.");
		} catch (NullPointerException e) {
			System.out.println("Outer catch: NPE");       // Outer catch: NPE
		} finally {
			System.out.println("Outer finally");          // Outer finally
		}
		System.out.println("Program goes on");            // Program goes on
	}
}

/* Expected output:
Outer try
Inner try
Inner finally
Outer catch: NPE
Outer finally
Program goes on
*/
