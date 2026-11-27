// return and void: return in a void method leaves the method early.
public class EarlyReturn {
	static void printQuotient(int dividend, int divisor) {
		if (divisor == 0) {
			System.out.println("Cannot divide by zero!");
			return;                      // leave the method at once
		}
		System.out.println(dividend / divisor);
	}
	public static void main(String[] args) {
		printQuotient(10, 2);                // 5
		printQuotient(7, 0);                 // Cannot divide by zero!
	}
}

/* Expected output:
5
Cannot divide by zero!
*/
