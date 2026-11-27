import java.util.Arrays;

// General-purpose and goal-oriented languages: the matrix product that is one line
// in MATLAB (C = A * B;) is written in Java by hand with three nested loops.
public class MatrixMultiplication {
	public static void main(String[] args) {
		int n = 2;
		int[][] A = {{1, 2}, {3, 4}};
		int[][] B = {{5, 6}, {7, 8}};
		int[][] C = new int[n][n];

		// MATLAB: C = A * B;   % one line
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n; j++)
				for (int k = 0; k < n; k++)
					C[i][j] += A[i][k] * B[k][j];

		System.out.println(Arrays.deepToString(C));  // [[19, 22], [43, 50]]
	}
}

/* Expected output:
[[19, 22], [43, 50]]
*/
