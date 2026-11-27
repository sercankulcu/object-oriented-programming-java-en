import java.util.Scanner;

// Factorial: Java version of the pseudocode with a loop (num = 5).
public class Factorial {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("5");
		// Enter a number
		int num = scanner.nextInt();
		// Initialize a variable to hold the result
		long factorial = 1;
		// Loop for the factorial computation
		for (int i = 1; i <= num; i++) {
			factorial = factorial * i;
		}
		System.out.println("Factorial of the number: " + factorial);  // Factorial of the number: 120
		scanner.close();
	}
}

/* Expected output:
Factorial of the number: 120
*/
