import java.util.Scanner;

// do-while: Input Validation. Asks again until a valid number arrives.
// The inputs (15 0 7) are read from a fixed string instead of the keyboard.
public class DoWhileInput {
	public static void main(String[] args) {
		Scanner input = new Scanner("15 0 7");
		int num;
		do {
			System.out.print("Enter a number (1-10): ");
			num = input.nextInt();
		} while (num < 1 || num > 10);
		System.out.println("Accepted number: " + num);
		// Enter a number (1-10): (three times) Accepted number: 7
		input.close();
	}
}

/* Expected output:
Enter a number (1-10): Enter a number (1-10): Enter a number (1-10): Accepted number: 7
*/
