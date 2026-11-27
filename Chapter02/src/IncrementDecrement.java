// Increment and decrement: a++ yields the value first, then increments; ++a increments first.
public class IncrementDecrement {
	public static void main(String[] args) {
		int a = 5;
		int b = a++;
		System.out.println(a + " " + b);  // 6 5
		int c = ++a;
		System.out.println(a + " " + c);  // 7 7
		int d = a--;
		System.out.println(a + " " + d);  // 6 7
	}
}

/* Expected output:
6 5
7 7
6 7
*/
