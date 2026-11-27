import java.util.Scanner;

// Sentinel value: reads numbers until 0 is entered, then prints the average.
// Input from the slides: 12 7 5 0. Empty input (just 0) gives "No numbers".
public class SentinelValue {

	static void run(Scanner input) {
		int sum = 0, count = 0;
		int num = input.nextInt();
		while (num != 0) {
			sum += num;
			count++;
			num = input.nextInt();
		}
		if (count > 0) {
			System.out.println("Average: "
					+ (double) sum / count);
		} else {
			System.out.println("No numbers");
		}
	}

	public static void main(String[] args) {
		run(new Scanner("12 7 5 0"));  // Average: 8.0
		run(new Scanner("0"));         // No numbers
	}
}

/* Expected output:
Average: 8.0
No numbers
*/
