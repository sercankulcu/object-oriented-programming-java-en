// Example Methods: methods that return a value (int, double) and ones that do not (void).
public class ExampleMethods {
	// Addition method
	public static int add(int num1, int num2) {
		return num1 + num2;
	}
	// Squaring method
	public static double square(double num) {
		return num * num;
	}
	// Hello world method
	public static void helloWorld() {
		System.out.println("Hello, World!");
	}

	public static void main(String[] args) {
		System.out.println(add(2, 7));            // 9
		System.out.println(square(1.5));          // 2.25
		helloWorld();                             // Hello, World!
	}
}

/* Expected output:
9
2.25
Hello, World!
*/
