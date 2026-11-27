// The fixed max after the failing test: it starts from the first element.
// The faulty version is in ArrayUtils.java; the fixed version stays here as a nested class.
public class ArrayUtilsFixed {

	static class ArrayUtils {
		public static int max(int[] arr) {
			int best = arr[0];               // first element
			for (int i = 1; i < arr.length; i++) {
				if (arr[i] > best) {
					best = arr[i];
				}
			}
			return best;
		}
	}

	public static void main(String[] args) {
		int[] arr = {-5, -2, -8};
		// the first version (ArrayUtils.java) returned 0 here
		System.out.println("Max: " + ArrayUtils.max(arr));               // Max: -2
		System.out.println("Max: " + ArrayUtils.max(new int[] {3, 9, 4}));   // Max: 9
	}
}

/* Expected output:
Max: -2
Max: 9
*/
