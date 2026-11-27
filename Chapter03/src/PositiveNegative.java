import java.util.Scanner;

// else-if chain: finds out whether a number is positive, negative or zero.
// The three inputs from the slides (4, -2, 0) are read from fixed strings.
public class PositiveNegative {

	// The body of main from the slides; the Scanner reads from the given string instead of the keyboard
	static void run(String input) {
		Scanner scanner = new Scanner(input);
		System.out.print("Enter a number: ");
		double num = scanner.nextDouble();
		if (num > 0) {
			System.out.println("Positive.");
		} else if (num < 0) {
			System.out.println("Negative.");
		} else {
			System.out.println("Zero.");
		}
		scanner.close();
	}

	public static void main(String[] args) {
		run("4");     // Enter a number: Positive.
		run("-2");    // Enter a number: Negative.
		run("0");     // Enter a number: Zero.
	}
}

/* Expected output:
Enter a number: Positive.
Enter a number: Negative.
Enter a number: Zero.
*/
