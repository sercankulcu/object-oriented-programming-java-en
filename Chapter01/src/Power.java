import java.util.Scanner;

// Power: computes a power by multiplying the base exp times (base = 3, exp = 4).
public class Power {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("3 4");
		// Enter a number
		int base = scanner.nextInt();
		// Enter an exponent
		int exp = scanner.nextInt();
		// Initialize a variable to hold the result
		int result = 1;
		// Compute the result using the exponent
		for (int i = 1; i <= exp; i++) {
			result = result * base;
		}
		System.out.println("Result: " + result);  // Result: 81
		scanner.close();
	}
}

/* Expected output:
Result: 81
*/
