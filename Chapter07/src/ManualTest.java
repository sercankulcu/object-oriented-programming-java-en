// Manual test: we print the result and decide ourselves whether it is correct.
public class ManualTest {
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		System.out.println("2 + 3 = " + calc.add(2, 3));       // 2 + 3 = 5
		System.out.println("2 * -3 = " + calc.multiply(2, -3));   // 2 * -3 = -6
		// Correct? We look at the screen and decide.
	}
}

/* Expected output:
2 + 3 = 5
2 * -3 = -6
*/
