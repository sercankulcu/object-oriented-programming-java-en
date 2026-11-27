import java.util.Scanner;

// Addition: reads two decimal numbers and adds them.
// Instead of the keyboard, the fixed input "3 5" is read; the input is not echoed to the screen.
public class Addition {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("3 5");
		System.out.print("Enter the first number: ");
		double num1 = scanner.nextDouble();
		System.out.print("Enter the second number: ");
		double num2 = scanner.nextDouble();
		double sum = num1 + num2;
		System.out.println(num1 + " + " + num2
				+ " = " + sum);  // Enter the first number: Enter the second number: 3.0 + 5.0 = 8.0 (on the slides 3 and 5 are echoed from the keyboard)
		scanner.close();
	}
}

/* Expected output:
Enter the first number: Enter the second number: 3.0 + 5.0 = 8.0
*/
