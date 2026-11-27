package encapsulation;

import java.util.Scanner;
import static java.lang.Math.sqrt;

// Import: class import, static import and use with the full name
// (java.util.Random). The Scanner reads from the fixed string "49".
public class ImportDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner("49");   // input: 49 (instead of System.in)
		int n = sc.nextInt();
		java.util.Random rnd =
				new java.util.Random(42);
		System.out.println(sqrt(n) + " "
				+ Math.max(n, 10) + " "
				+ rnd.nextInt(100));    // 7.0 49 30
		sc.close();
	}
}

/* Expected output:
7.0 49 30
*/
