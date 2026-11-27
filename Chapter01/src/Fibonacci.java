import java.util.Scanner;

// Fibonacci: prints the first n terms; Java version of the pseudocode (n = 5).
public class Fibonacci {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("5");
		// Enter how many terms are wanted
		int n = scanner.nextInt();
		// Initialize the first two Fibonacci numbers
		int a = 0;
		int b = 1;
		if (n >= 1) System.out.print(a + " ");
		if (n >= 2) System.out.print(b + " ");
		// Compute the remaining terms: i = 2 to n - 1
		for (int i = 2; i <= n - 1; i++) {
			int result = a + b;
			a = b;
			b = result;
			System.out.print(result + " ");
		}
		System.out.println();  // 0 1 1 2 3
		scanner.close();
	}
}

/* Expected output:
0 1 1 2 3
*/
