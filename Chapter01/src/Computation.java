// Building blocks of computation: math, logic and decision.
public class Computation {
	public static void main(String[] args) {
		int a = 7, b = 3;
		int sum = a + b;         // math
		int product = a * b;     // math
		boolean sunny = true;    // logic
		System.out.println("Sum: " + sum);          // Sum: 10
		System.out.println("Product: " + product);  // Product: 21
		if (sunny) {             // decision
			System.out.println("Go outside");       // Go outside
		}
	}
}

/* Expected output:
Sum: 10
Product: 21
Go outside
*/
