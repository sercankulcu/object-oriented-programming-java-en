// Infinite Recursion: sum(0) never reaches the base case n == 1, the stack overflows.
// The StackOverflowError is caught and its message printed.
public class Sum {
	static int sum(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n + sum(n - 1);
		}
	}
	public static void main(String[] args) {
		try {
			System.out.println(sum(0));
		} catch (StackOverflowError e) {
			System.out.println(e);   // java.lang.StackOverflowError
		}
	}
}

/* Expected output:
java.lang.StackOverflowError
*/
