// Classic Mistake: a loop with <=. When i == length the array is overrun.
// The thrown ArrayIndexOutOfBoundsException is caught and its message printed.
public class BoundsLoop {

	// Classic Mistake: Loop with <=
	static void classicMistake() {
		int[] arr = new int[3];
		for (int i = 0; i <= arr.length; i++) {
			arr[i] = i * 10;
		}
	}

	// Out-of-Bounds Loop: Code Tracing; "done" is never printed
	static void codeTrace() {
		int[] square = new int[4];
		for (int i = 0; i <= square.length; i++) {
			square[i] = i * i;
		}
		System.out.println("done");
	}

	public static void main(String[] args) {
		try {
			classicMistake();
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
			// java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
		}
		try {
			codeTrace();
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
			// java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
		}
	}
}

/* Expected output:
java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
*/
