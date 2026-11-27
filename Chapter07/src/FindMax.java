// Tracing with a debugger: starting with best = 0 gives a wrong result for a negative array.
// Put a breakpoint on the best = arr[i] line and watch the variables.
public class FindMax {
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
		int[] temps = {-5, -2, -8};
		int result = max(temps);
		System.out.println("Max: " + result);   // Max: 0
	}
}

/* Expected output:
Max: 0
*/
