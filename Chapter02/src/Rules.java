/* Multi-line comment:
   the compiler ignores this.
   Basic syntax rules: statements end with ;, case sensitivity,
   line splitting. */
public class Rules {
	// Single-line comment
	public static void main(String[] args) {
		int number = 5;  // ends with ;
		int Number = 7;  // number != Number
		System.out.println(number
				+ Number);   // a line can be split -> 12
	}
}

/* Expected output:
12
*/
