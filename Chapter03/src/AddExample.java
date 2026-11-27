// Calling a Method: main calls the add method and prints the returned value.
public class AddExample {
	public static int add(int num1, int num2) {
		int result = num1 + num2;
		return result;
	}

	public static void main(String[] args) {
		int result = add(5, 3);
		System.out.println("Sum: " + result);   // Sum: 8
	}
}

/* Expected output:
Sum: 8
*/
