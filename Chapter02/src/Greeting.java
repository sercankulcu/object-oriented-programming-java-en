// Reading Error Messages: a missing semicolon is a compile error.
// The faulty line is in a comment; the corrected version runs.
public class Greeting {
	public static void main(String[] args) {
		// compile error: System.out.println("Hello")
		// Greeting.java:3: error: ';' expected
		System.out.println("Hello");  // Hello
	}
}

/* Expected output:
Hello
*/
