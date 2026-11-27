// Prime check: primality test with a flag and an early exit.
// Java version of the pseudocode; runs with the inputs from the slides (7 and 21).
public class IsPrime {

	static void run(int num) {
		// Flag: 0 and 1 are not prime
		boolean isPrime;
		if (num < 2) isPrime = false;
		else isPrime = true;
		// Try the divisors from 2 up to half of the number
		for (int divisor = 2; divisor <= num / 2; divisor++) {
			if (num % divisor == 0) {
				// If it divides evenly, the number is not prime
				isPrime = false;
				break;
			}
		}
		// Print the result according to the flag
		if (isPrime) {
			System.out.println(num + " is a prime number.");
		} else {
			System.out.println(num + " is not a prime number.");
		}
	}

	public static void main(String[] args) {
		run(7);   // 7 is a prime number.
		run(21);  // 21 is not a prime number.
	}
}

/* Expected output:
7 is a prime number.
21 is not a prime number.
*/
