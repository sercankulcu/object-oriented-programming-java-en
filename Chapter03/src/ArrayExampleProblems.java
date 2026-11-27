import java.util.Arrays;

// Arrays: Example Problems. Skipping sum, array parameter, matrix trace,
// filling based on the previous element and reference sharing.
public class ArrayExampleProblems {

	static int mystery(int[] d) {
		int s = 0;
		for (int i = 0; i < d.length; i += 2) {
			s += d[i];
		}
		return s;
	}

	static void modify(int[] d, int x) {
		d[0] = 100;
		x = 100;
	}

	public static void main(String[] args) {
		// Example Problems (1)
		int[] d = {4, 8, 15, 16, 23, 42};
		System.out.println(mystery(d));                        // 42
		int[] a = {1, 2, 3};
		int x = 1;
		modify(a, x);
		System.out.println(Arrays.toString(a) + " " + x);      // [100, 2, 3] 1

		// Example Problems (2)
		int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		int trace = 0;
		for (int i = 0; i < m.length; i++) {
			trace += m[i][i];
		}
		System.out.println(trace);                             // 15
		// ---
		int[] b = new int[5];
		for (int i = 1; i < b.length; i++) {
			b[i] = b[i - 1] + i;
		}
		System.out.println(Arrays.toString(b));                // [0, 1, 3, 6, 10]
		// ---
		int[] p = {3, 1, 2};
		int[] q = p;
		q[2] = q[0] + q[1];
		System.out.println(Arrays.toString(p));                // [3, 1, 4]
	}
}

/* Expected output:
42
[100, 2, 3] 1
15
[0, 1, 3, 6, 10]
[3, 1, 4]
*/
