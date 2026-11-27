// Assignment compatibility and type conversion: widening is implicit, narrowing is explicit
// (cast); a cast truncates the fractional part.
public class TypeConversion {

	// Assignment Compatibility
	static void assignmentCompatibility() {
		char character = 'A';
		int integer;
		integer = character;   // possible: 65
		System.out.println(integer);  // 65
		// compile error: character = integer;   // error
		// Compat.java:5: error: incompatible types: possible lossy conversion from int to char
		character = (char) integer;
		System.out.println(character);  // A
	}

	// Type Conversion
	static void typeConversion() {
		double decimalVariable = 5;     // implicit: 5.0
		System.out.println(decimalVariable);  // 5.0
		double d = 5.0;
		int integerVariable = (int) d;   // explicit: 5
		System.out.println(integerVariable);  // 5
		System.out.println((int) 3.99);       // 3
		System.out.println((int) -3.99);      // -3
		System.out.println(Math.round(3.99)); // 4
		System.out.println((byte) 130);       // -126
	}

	// Type Conversion: Code Tracing
	static void typeConversionTrace() {
		int a = 9, b = 4;
		double d1 = a / b;
		double d2 = (double) a / b;
		double d3 = (double) (a / b);
		int k = (int) 9.75;
		long r = Math.round(9.75);
		byte y = (byte) 200;
		System.out.println(d1 + " " + d2 + " " + d3);  // 2.0 2.25 2.0
		System.out.println(k + " " + r + " " + y);     // 9 10 -56
	}

	public static void main(String[] args) {
		assignmentCompatibility();
		typeConversion();
		typeConversionTrace();
	}
}

/* Expected output:
65
A
5.0
5
3
-3
4
-126
2.0 2.25 2.0
9 10 -56
*/
