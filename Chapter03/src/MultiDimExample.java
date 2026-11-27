// Example: MultiDimExample. Fills a 3x3 matrix with nested loops and prints it.
public class MultiDimExample {
	public static void main(String[] args) {
		// a two-dimensional array (matrix) of size 3x3
		int[][] matrix = new int[3][3];
		// Assigning initial values to the elements of the matrix
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 3; col++) {
				matrix[row][col] = row * 3 + col + 1;
			}
		}
		// Printing the matrix to the screen
		System.out.println("Matrix contents:");
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 3; col++) {
				System.out.print(matrix[row][col] + " ");
			}
			System.out.println(); // Moving to a new line
		}
		// Matrix contents:
		// 1 2 3
		// 4 5 6
		// 7 8 9
	}
}

/* Expected output:
Matrix contents:
1 2 3 
4 5 6 
7 8 9 
*/
