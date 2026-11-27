import java.util.Scanner;

// Exercise: sum from 1 to n (accumulator). Runs with n = 5 from the slides and
// the "Testing the Diagram" cases (0, 1, 4, -3).
public class SumOneToN {

	static void run(Scanner input) {
		System.out.print("n: ");
		int n = input.nextInt();
		int sum = 0;
		int i = 1;
		while (i <= n) {
			sum += i;
			i += 1;
		}
		System.out.println("Sum: " + sum);
	}

	public static void main(String[] args) {
		run(new Scanner("5"));   // n: Sum: 15
		run(new Scanner("0"));   // n: Sum: 0
		run(new Scanner("1"));   // n: Sum: 1
		run(new Scanner("4"));   // n: Sum: 10
		run(new Scanner("-3"));  // n: Sum: 0
	}
}

/* Expected output:
n: Sum: 15
n: Sum: 0
n: Sum: 1
n: Sum: 10
n: Sum: 0
*/
