// Nested loop: in each iteration of the outer loop, the inner loop runs from start to end.
public class NestedLoop {
	public static void main(String[] args) {
		for (int i = 1; i <= 2; i++) {
			for (int j = 1; j <= 3; j++) {
				System.out.print(i * j + " ");
			}
			System.out.println();
		}
		// 1 2 3
		// 2 4 6
	}
}

/* Expected output:
1 2 3
2 4 6
*/
