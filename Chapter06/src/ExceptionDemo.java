// The exception object: getMessage, toString, getClass().getSimpleName()
// and the stack trace with printStackTrace (writes to System.err).
public class ExceptionDemo {
	public static void main(String[] args) {
		try {
			int[] arr = new int[3];
			arr[5] = 7;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());                  // Index 5 out of bounds for length 3
			System.out.println(e);                               // java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
			System.out.println(e.getClass().getSimpleName());    // ArrayIndexOutOfBoundsException
			e.printStackTrace();                                 // the same line + "at ExceptionDemo.main(ExceptionDemo.java:7)"
		}
	}
}

/* Expected output:
Index 5 out of bounds for length 3
java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
ArrayIndexOutOfBoundsException
java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
	at ExceptionDemo.main(ExceptionDemo.java:7)
*/
