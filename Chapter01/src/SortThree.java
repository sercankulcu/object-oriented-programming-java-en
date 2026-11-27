import java.util.Scanner;

// Three integers: prints three numbers from smallest to largest (Java form of the pseudocode).
// Instead of the keyboard, the trace input "7 3 5" from the slides is read.
public class SortThree {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("7 3 5");
		System.out.print("Enter three integers: ");
		int first = scanner.nextInt();
		int second = scanner.nextInt();
		int third = scanner.nextInt();
		if (first <= second && first <= third) {
			System.out.print(first + " ");
			if (second <= third) System.out.println(second + " " + third);
			else                 System.out.println(third + " " + second);
		} else if (second <= first && second <= third) {
			System.out.print(second + " ");
			if (first <= third) System.out.println(first + " " + third);
			else                System.out.println(third + " " + first);
		} else {
			System.out.print(third + " ");
			if (first <= second) System.out.println(first + " " + second);
			else                 System.out.println(second + " " + first);
		}
		// Enter three integers: 3 5 7
		scanner.close();
	}
}

/* Expected output:
Enter three integers: 3 5 7
*/
