// Generalization: making a method with fixed behavior general by adding parameters.
public class Generalization {
	// Specific: prints exactly 10 '-' characters
	static void drawLine() {
		System.out.println("----------");
	}
	// General: length and character are parameters
	static void drawLine(int length, char ch) {
		for (int i = 0; i < length; i++) {
			System.out.print(ch);
		}
		System.out.println();
	}
	public static void main(String[] args) {
		drawLine();              // ----------
		drawLine(5, '*');        // *****
		drawLine(12, '=');       // ============
	}
}

/* Expected output:
----------
*****
============
*/
