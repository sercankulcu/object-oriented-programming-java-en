import java.util.Scanner;

// Nested decision: positive / negative / zero. Runs with the inputs from the slides
// (5, -4, 0) and the boundary values from the test cases (1, -1).
public class NestedDecision {

	static void run(Scanner input) {
		int num = input.nextInt();
		if (num > 0) {
			System.out.println("positive");
		} else if (num < 0) {
			System.out.println("negative");
		} else {
			System.out.println("zero");
		}
	}

	public static void main(String[] args) {
		run(new Scanner("5"));   // positive
		run(new Scanner("-4"));  // negative
		run(new Scanner("0"));   // zero
		run(new Scanner("1"));   // positive
		run(new Scanner("-1"));  // negative
	}
}

/* Expected output:
positive
negative
zero
positive
negative
*/
