// A simple calculator to be tested by hand and with JUnit.
public class Calculator {
	public int add(int a, int b) {
		return a + b;
	}

	public int multiply(int a, int b) {
		return a * b;
	}

	public static void main(String[] args) {
		Calculator calc = new Calculator();
		System.out.println(calc.add(2, 3));        // 5
		System.out.println(calc.multiply(2, -3));  // -6
	}
}

/* Expected output:
5
-6
*/
