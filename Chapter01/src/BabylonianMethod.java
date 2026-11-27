// Babylonian method: finds a square root by successive guesses (x = 16, y0 = 1).
public class BabylonianMethod {
	public static void main(String[] args) {
		double x = 16;   // the number whose square root is sought
		double y = 1;    // initial guess y0
		while (Math.abs(y * y - x) > 0.001) {
			y = (y + x / y) / 2;   // new guess
			System.out.println(y);
		}
		// 8.5
		// 5.1911764705882355
		// 4.136664722546242
		// 4.002257524798522
		// 4.000000636692939
		System.out.println("Square root ~ " + y);  // Square root ~ 4.000000636692939
	}
}

/* Expected output:
8.5
5.1911764705882355
4.136664722546242
4.002257524798522
4.000000636692939
Square root ~ 4.000000636692939
*/
