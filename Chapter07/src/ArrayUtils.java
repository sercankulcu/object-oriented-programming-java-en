// A failing test example: the first version of max starts with best = 0,
// so it gives a wrong result for an array whose elements are all negative.
// The fixed version: ArrayUtilsFixed.java
public class ArrayUtils {
	public static int max(int[] arr) {
		int best = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > best) {
				best = arr[i];
			}
		}
		return best;
	}

	public static void main(String[] args) {
		System.out.println(max(new int[] {3, 9, 4}));      // 9
		System.out.println(max(new int[] {-5, -2, -8}));   // 0 (wrong, should be -2)
	}
}

/* Expected output:
9
0
*/
