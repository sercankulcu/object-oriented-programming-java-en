// Matrix Transpose: the rows of a 2x3 matrix become the columns of a 3x2 matrix, T[j][i] = M[i][j].
public class MatrixTranspose {
	public static void main(String[] args) {
		int[][] matrix = {
			{1, 2, 3},
			{4, 5, 6}
		};
		System.out.println("Original matrix:");
		printMatrix(matrix);                      // 1 2 3 / 4 5 6
		int rows = matrix.length;
		int cols = matrix[0].length;
		int[][] transposed = new int[cols][rows];
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				transposed[j][i] = matrix[i][j];
			}
		}
		System.out.println("Transposed matrix:");
		printMatrix(transposed);                  // 1 4 / 2 5 / 3 6
	}

	// Helper Method: printMatrix
	public static void printMatrix(int[][] matrix) {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
	}
}

/* Expected output:
Original matrix:
1 2 3 
4 5 6 
Transposed matrix:
1 4 
2 5 
3 6 
*/
