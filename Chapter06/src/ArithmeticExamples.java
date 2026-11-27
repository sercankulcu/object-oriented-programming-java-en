import java.math.BigDecimal;
import java.util.Random;

// Arithmetic examples: integer division by zero, NaN/Infinity with double
// (no error), Math.addExact overflow, Random.nextInt(0), BigDecimal division by zero.
public class ArithmeticExamples {
	public static void main(String[] args) {
		try {
			int result = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println(e);   // java.lang.ArithmeticException: / by zero
		}
		double dresult = Math.sqrt(-1);
		System.out.println(dresult);     // NaN
		System.out.println(10.0 / 0);    // Infinity
		try {
			int t = Math.addExact(Integer.MAX_VALUE, 1);
		} catch (ArithmeticException e) {
			System.out.println(e);   // java.lang.ArithmeticException: integer overflow
		}
		Random random = new Random(42);
		try {
			int randomNumber = random.nextInt(0);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: bound must be positive
		}
		BigDecimal num1 = new BigDecimal("10");
		BigDecimal num2 = BigDecimal.ZERO;
		try {
			BigDecimal bresult = num1.divide(num2);
		} catch (ArithmeticException e) {
			System.out.println(e);   // java.lang.ArithmeticException: Division by zero
		}
	}
}

/* Expected output:
java.lang.ArithmeticException: / by zero
NaN
Infinity
java.lang.ArithmeticException: integer overflow
java.lang.IllegalArgumentException: bound must be positive
java.lang.ArithmeticException: Division by zero
*/
