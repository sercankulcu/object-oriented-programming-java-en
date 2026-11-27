// What Is a Program? Order Matters: swapping two variables needs a
// temporary variable; otherwise the first value is lost.
public class OrderMatters {
	public static void main(String[] args) {
		int a = 3, b = 5;
		a = b;
		b = a;
		System.out.println(a + " " + b);  // 5 5

		int c = 3, d = 5;
		int temp = c;
		c = d;
		d = temp;
		System.out.println(c + " " + d);  // 5 3
	}
}

/* Expected output:
5 5
5 3
*/
