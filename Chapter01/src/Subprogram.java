import java.util.Scanner;

// Subprogram: the average is computed in a separate method (midterm 40%, final 60%).
// Input from the slides: 40 70.
public class Subprogram {

	static double average(int mid, int fin) {
		double avg = mid * 0.4 + fin * 0.6;
		return avg;
	}

	public static void main(String[] args) {
		Scanner input = new Scanner("40 70");
		int mid = input.nextInt();
		int fin = input.nextInt();
		double avg = average(mid, fin);
		if (avg >= 50) System.out.println(avg + " passed");  // 58.0 passed
		else System.out.println(avg + " failed");
		input.close();
	}
}

/* Expected output:
58.0 passed
*/
