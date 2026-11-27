// Operators: comparison, logical, short-circuit, ternary (?:) and nested ternary.
public class Operators {

	// Comparison Operators (x = 10, y = 20)
	static void comparison() {
		int x = 10, y = 20;
		boolean isGreater = y > x;
		System.out.println((x == y) + " " + (x != y) + " " + isGreater + " "
				+ (x < y) + " " + (x >= 30) + " " + (x <= y));  // false true true true false true
		// compile error: if (x = 5) { ... }
		// error: incompatible types: int cannot be converted to boolean
	}

	// Logical Operators
	static void logical() {
		int x = 10, y = 20, z = 30;
		System.out.println(x < y && y < z);  // true
		System.out.println(x > y || y < z);  // true
		System.out.println(!(x < y));        // false
		int age = 20;
		boolean license = true;
		System.out.println(age >= 18 && license);  // true
	}

	// Short Circuit: if the left side is false, the right side (division by zero) is never evaluated
	static void shortCircuit() {
		int divisor = 0;
		int number = 10;
		if (divisor != 0 && number / divisor > 1) {
			System.out.println("Ratio is greater than 1");
		} else {
			System.out.println("Cannot divide or too small");  // Cannot divide or too small
		}
	}

	// Ternary Operator: result = (condition) ? value1 : value2;
	static void ternary() {
		int number = -5;
		String result = (number > 0) ? "Positive" : "Negative";
		System.out.println("Number is " + result);  // Number is Negative
	}

	// The same decision with if-else
	static void withIfElse() {
		int number = -5;
		String result;
		if (number > 0) {
			result = "Positive";
		} else {
			result = "Negative";
		}
		System.out.println("Number is " + result);  // Number is Negative
	}

	// Nested Ternary Operator: the table in the slides (0, 7, -5)
	static void nestedTernary(int number) {
		String result = (number == 0) ? "Zero" : (number > 0) ? "Positive" : "Negative";
		System.out.println("Number is " + result);
	}

	public static void main(String[] args) {
		comparison();
		logical();
		shortCircuit();
		ternary();
		withIfElse();
		nestedTernary(-5);  // Number is Negative
		nestedTernary(0);   // Number is Zero
		nestedTernary(7);   // Number is Positive
	}
}

/* Expected output:
false true true true false true
true
true
false
true
Cannot divide or too small
Number is Negative
Number is Negative
Number is Negative
Number is Zero
Number is Positive
*/
