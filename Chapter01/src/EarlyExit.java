import java.util.Scanner;

// Early exit from a loop: finds the position of the first negative number.
// Two versions: with a flag (single exit) and with break. Input: 4 9 -2.
public class EarlyExit {

	// Single-exit, structured version: a flag
	static void withFlag(Scanner input) {
		int pos = 0;
		boolean found = false;
		for (int i = 1; i <= 5 && !found; i++) {
			int x = input.nextInt();
			if (x < 0) {
				pos = i;
				found = true;
			}
		}
		System.out.println("Position: " + pos);
	}

	// A second exit with break
	static void withBreak(Scanner input) {
		int pos = 0;
		for (int i = 1; i <= 5; i++) {
			int x = input.nextInt();
			if (x < 0) {
				pos = i;
				break;
			}
		}
		System.out.println("Position: " + pos);
	}

	public static void main(String[] args) {
		withFlag(new Scanner("4 9 -2"));   // Position: 3
		withBreak(new Scanner("4 9 -2"));  // Position: 3
	}
}

/* Expected output:
Position: 3
Position: 3
*/
