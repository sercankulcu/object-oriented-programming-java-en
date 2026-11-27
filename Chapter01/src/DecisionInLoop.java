import java.util.Scanner;

// Decision in a loop: a counter (passed) and an accumulator (sum).
// Input from the slides: 45 70 50 30 88.
public class DecisionInLoop {
	public static void main(String[] args) {
		Scanner input = new Scanner("45 70 50 30 88");
		int passed = 0, sum = 0;
		for (int k = 1; k <= 5; k++) {
			int grade = input.nextInt();
			sum += grade;
			if (grade >= 50) {
				passed++;
			}
		}
		System.out.println(passed + " passed, average "
				+ sum / 5.0);  // 3 passed, average 56.6
		input.close();
	}
}

/* Expected output:
3 passed, average 56.6
*/
