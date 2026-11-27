import java.util.Scanner;

// Java version of the sum flowchart: sequential flow (read, compute, print).
// Instead of the keyboard, the input "7 5" from the slides is read.
public class AddTwoNumbers {
	public static void main(String[] args) {
		Scanner input = new Scanner("7 5");
		System.out.print("First number: ");
		int num1 = input.nextInt();
		System.out.print("Second number: ");
		int num2 = input.nextInt();
		int result = num1 + num2;
		System.out.println("Result: " + result);  // First number: Second number: Result: 12 (on the slides 7 and 5 are echoed from the keyboard)
		input.close();
	}
}

/* Expected output:
First number: Second number: Result: 12
*/
