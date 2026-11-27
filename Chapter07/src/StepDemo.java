// Trying Step Into / Over / Out: square is called from sumSquares.
public class StepDemo {
	static int square(int x) {
		return x * x;
	}

	static int sumSquares(int a, int b) {
		int sq1 = square(a);
		int sq2 = square(b);
		return sq1 + sq2;
	}

	public static void main(String[] args) {
		int s = sumSquares(3, 4);
		System.out.println("s = " + s);   // s = 25
	}
}

/* Expected output:
s = 25
*/
