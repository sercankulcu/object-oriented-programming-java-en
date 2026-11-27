import java.util.Scanner;

// Two integers: Java version of the sorting algorithm in the pseudocode.
// Runs with the two trace inputs from the slides (4 11 and 13 11).
public class SortTwo {

	// Start ... End
	static void run(Scanner scanner) {
		System.out.print("Enter the first integer: ");
		int first = scanner.nextInt();
		System.out.print("Enter the second integer: ");
		int second = scanner.nextInt();
		if (first < second) {
			System.out.println(first + " " + second);
		} else {
			System.out.println(second + " " + first);
		}
	}

	public static void main(String[] args) {
		run(new Scanner("4 11"));   // Enter the first integer: Enter the second integer: 4 11
		run(new Scanner("13 11"));  // Enter the first integer: Enter the second integer: 11 13
	}
}

/* Expected output:
Enter the first integer: Enter the second integer: 4 11
Enter the first integer: Enter the second integer: 11 13
*/
