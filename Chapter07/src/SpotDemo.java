import java.util.Scanner;

// Static analysis (SpotBugs) example: the result of trim() is not used, a String is compared with ==.
// A fixed input instead of the keyboard: even if "yes" is typed, == makes it print "Rejected".
public class SpotDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner("yes\n");   // on the slide: new Scanner(System.in)
		String answer = sc.nextLine();
		// result ignored:
		answer.trim();
		// String compared with ==:
		if (answer == "yes") {
			System.out.println("Approved");
		} else {
			System.out.println("Rejected");   // Rejected
		}
	}
}

/* Expected output:
Rejected
*/
