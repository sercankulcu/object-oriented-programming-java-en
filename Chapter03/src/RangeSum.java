import java.util.Scanner;

// Range Sum: sum of the numbers from a to b (for). If a > b the loop never runs.
// The two inputs from the slides (3 7 and 7 3) are read from fixed strings.
public class RangeSum {

	// The body of main from the slides; the Scanner reads from the given string instead of the keyboard
	static void run(String input) {
		Scanner keyboard = new Scanner(input);
		System.out.print("Start value (a): ");
		int a = keyboard.nextInt();
		System.out.print("End value (b): ");
		int b = keyboard.nextInt();
		int sum = 0;
		for (int i = a; i <= b; i++) {
			sum += i;
		}
		System.out.println("Sum of the numbers: " + sum);
		keyboard.close();
	}

	public static void main(String[] args) {
		run("3 7");   // Start value (a): End value (b): Sum of the numbers: 25
		run("7 3");   // Start value (a): End value (b): Sum of the numbers: 0
	}
}

/* Expected output:
Start value (a): End value (b): Sum of the numbers: 25
Start value (a): End value (b): Sum of the numbers: 0
*/
