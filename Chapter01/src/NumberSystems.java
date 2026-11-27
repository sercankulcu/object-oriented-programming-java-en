// Number systems: type limits, conversion to binary, bases in Java,
// two's complement representation and overflow.
public class NumberSystems {

	// Base and Limits
	static void baseAndLimits() {
		System.out.println(Byte.MAX_VALUE);    // 8 bit   -> 127
		System.out.println(Short.MAX_VALUE);   // 16 bit  -> 32767
		System.out.println(Integer.MAX_VALUE); // 32 bit  -> 2147483647
		System.out.println(Long.MAX_VALUE);    // 64 bit  -> 9223372036854775807
		// all 64 bits 1, read unsigned:
		System.out.println(Long.toUnsignedString(-1L));  // 18446744073709551615
	}

	// Conversion to binary: trace (13 -> 1101)
	static void toBinary() {
		int num = 13;
		String bits = "";
		while (num > 0) {
			int rem = num % 2;
			System.out.println(num + " % 2 = " + rem);  // 13 % 2 = 1 / 6 % 2 = 0 / 3 % 2 = 1 / 1 % 2 = 1
			bits = rem + bits;
			num = num / 2;
		}
		System.out.println("Result: " + bits);  // Result: 1101
	}

	// Bases in Java
	static void basesInJava() {
		System.out.println(Integer.toBinaryString(13));  // binary -> 1101
		System.out.println(Integer.toOctalString(135));  // octal -> 207
		System.out.println(Integer.toHexString(255));    // hex -> ff
		System.out.println(Integer.parseInt("1101", 2)); // 2 -> 10: 13
		System.out.println(Integer.parseInt("207", 8));  // 8 -> 10: 135
		System.out.println(0b1101 + " " + 0207 + " " + 0xFF);  // 13 135 255
	}

	// Two's complement and overflow
	static void twosComplement() {
		int num = 3;
		int neg = ~num + 1; // invert, add 1
		System.out.println(neg);  // -3
		byte b = (byte) 0b11111101;
		System.out.println(b);  // -3
		System.out.println(Integer.toBinaryString(-3));  // 11111111111111111111111111111101
		System.out.println(Byte.MIN_VALUE + " .. "
				+ Byte.MAX_VALUE);  // -128 .. 127
	}

	static void overflow() {
		byte b = 127;
		b++;
		System.out.println(b);  // -128
		int m = Integer.MAX_VALUE;
		System.out.println(m + 1);  // -2147483648
		try {
			System.out.println(Math.addExact(m, 1));
		} catch (ArithmeticException e) {
			// On the slides: Exception in thread "main" java.lang.ArithmeticException: integer overflow
			System.out.println("java.lang.ArithmeticException: " + e.getMessage());  // ... integer overflow
		}
	}

	public static void main(String[] args) {
		baseAndLimits();
		toBinary();
		basesInJava();
		twosComplement();
		overflow();
	}
}

/* Expected output:
127
32767
2147483647
9223372036854775807
18446744073709551615
13 % 2 = 1
6 % 2 = 0
3 % 2 = 1
1 % 2 = 1
Result: 1101
1101
207
ff
13
135
13 135 255
-3
-3
11111111111111111111111111111101
-128 .. 127
-128
-2147483648
java.lang.ArithmeticException: integer overflow
*/
