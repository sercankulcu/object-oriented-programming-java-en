import java.util.Scanner;

// Prime Check: flag and break. When a divisor is found the flag becomes false and the loop is broken.
// The two inputs from the slides (21 and 97) are read from fixed strings.
public class PrimeCheck {

	// The body of main from the slides; the Scanner reads from the given string instead of the keyboard
	static void run(String input) {
		Scanner scanner = new Scanner(input);
		System.out.print("Enter a number: ");
		int num = scanner.nextInt();
		boolean isPrime = true;           // flag
		if (num < 2) isPrime = false;     // 0 and 1 are not prime
		for (int divisor = 2; divisor <= num / 2; divisor++) {
			if (num % divisor == 0) {     // divides evenly
				isPrime = false;
				break;                    // break out of the loop
			}
		}
		if (isPrime) {
			System.out.println(num + " is prime.");
		} else {
			System.out.println(num + " is not prime.");
		}
		scanner.close();
	}

	public static void main(String[] args) {
		run("21");    // Enter a number: 21 is not prime.
		run("97");    // Enter a number: 97 is prime.
	}
}

/* Expected output:
Enter a number: 21 is not prime.
Enter a number: 97 is prime.
*/
