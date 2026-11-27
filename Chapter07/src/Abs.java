// Sample problem 3: at least two tests are needed for 100% branch coverage (negative and zero/positive).
public class Abs {
	static int abs(int x) {
		if (x < 0) {
			return -x;
		}
		return x;
	}

	public static void main(String[] args) {
		System.out.println(abs(-3));   // 3
		System.out.println(abs(5));    // 5
		System.out.println(abs(0));    // 0
	}
}

/* Expected output:
3
5
0
*/
