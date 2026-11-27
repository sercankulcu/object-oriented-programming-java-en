// Limits in Java: overflow, decimal precision and integer division.
public class Limits {
	public static void main(String[] args) {
		int max = Integer.MAX_VALUE;
		System.out.println(max);      // 2147483647
		System.out.println(max + 1);  // overflow -> -2147483648
		System.out.println(0.1 + 0.2);    // precision -> 0.30000000000000004
		System.out.println(5 / 2);        // integer division -> 2
	}
}

/* Expected output:
2147483647
-2147483648
0.30000000000000004
2
*/
