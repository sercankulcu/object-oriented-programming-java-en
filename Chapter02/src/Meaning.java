// Meaning (semantics): the syntax can be correct while the meaning is wrong.
// Integer division and operator precedence (Integer Division: Code Tracing).
public class Meaning {
	public static void main(String[] args) {
		int a = 7, b = 8;
		int average = (a + b) / 2;
		System.out.println(average);        // expected 7.5 -> 7
		System.out.println(a + b / 2);      // precedence -> 11
		System.out.println((a + b) / 2.0);  // correct -> 7.5
	}
}

/* Expected output:
7
11
7.5
*/
