// Order in chained catch blocks: the specific exception must come before the general one,
// otherwise the specific catch can never be reached and the compiler reports an error.
public class OrderError {
	public static void main(String[] args) {
		// Wrong order:
		// try {
		//   int result = 10 / 0;
		// } catch (Exception e) {
		//   System.out.println("General error");
		// } catch (ArithmeticException e) {
		//   System.out.println("Arithmetic error");
		// }
		// compile error: exception ArithmeticException has already been caught

		// Correct order:
		try {
			int result = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic error");   // Arithmetic error
		} catch (Exception e) {
			System.out.println("General error");
		}
	}
}

/* Expected output:
Arithmetic error
*/
