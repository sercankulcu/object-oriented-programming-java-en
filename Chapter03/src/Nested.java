// Method Inside a Method: sumOfSquares calls the square and sum methods.
// Call stack: main -> sumOfSquares -> square(3), square(4) -> sum(9, 16).
public class Nested {
	public static int square(int num) {
		return num * num;
	}
	public static int sum(int num1, int num2) {
		return num1 + num2;
	}
	public static int sumOfSquares(int num1, int num2) {
		return sum(square(num1), square(num2));
	}
	public static void main(String[] args) {
		int result = sumOfSquares(3, 4);
		System.out.println(result);               // 25
	}
}

/* Expected output:
25
*/
