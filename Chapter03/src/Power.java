import java.util.Scanner;

// Power (for): computes base^exponent with a loop and with Math.pow.
// The input (3 4) is read from a fixed string instead of the keyboard.
public class Power {
	public static void main(String[] args) {
		Scanner sc = new Scanner("3 4");
		System.out.print("Enter base and exponent: ");
		int base = sc.nextInt();
		int exp = sc.nextInt();
		long result = 1;
		for (int i = 1; i <= exp; i++) {
			result = result * base;
		}
		System.out.println("Result: " + result);                // Enter base and exponent: Result: 81
		System.out.println("Math.pow: " + Math.pow(base, exp)); // Math.pow: 81.0
		sc.close();
	}
}

/* Expected output:
Enter base and exponent: Result: 81
Math.pow: 81.0
*/
