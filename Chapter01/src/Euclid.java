// Euclid algorithm: GCD(48, 18) found with remainders.
public class Euclid {
	public static void main(String[] args) {
		int a = 48, b = 18;   // a >= b
		int r = a % b;        // remainder
		while (r != 0) {
			a = b;
			b = r;
			r = a % b;
		}
		System.out.println("GCD = " + b);  // GCD = 6
	}
}

/* Expected output:
GCD = 6
*/
