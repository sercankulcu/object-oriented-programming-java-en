// static and Calling Through an Object: a non-static method is called through an object.
public class Calculator {
	int add(int num1, int num2) {
		return num1 + num2;
	}
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		int result = calc.add(5, 3);
		System.out.println(result);  // 8
	}
}

/* Expected output:
8
*/
