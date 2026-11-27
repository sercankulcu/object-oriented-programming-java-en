import java.util.Scanner;

// Conditional flow: if (K) { P } else { Q }. Whether a number is odd or even.
// The Mermaid diagram on the Flowchart Tools slide draws this program too.
public class OddOrEven {
	public static void main(String[] args) {
		Scanner input = new Scanner("7");
		System.out.print("Number: ");  // Number: (on the slides 7 is echoed from the keyboard)
		int num = input.nextInt();
		int result = num % 2;
		if (result == 0) {
			System.out.println("even");
		} else {
			System.out.println("odd");  // odd
		}
		input.close();
	}
}

/* Expected output:
Number: odd
*/
