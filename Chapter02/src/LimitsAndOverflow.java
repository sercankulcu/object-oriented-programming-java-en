// Limits of primitive types and overflow: beyond the limit the value wraps around.
public class LimitsAndOverflow {

	// Printing the Limits
	static void printLimits() {
		System.out.println("byte  : " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
		System.out.println("short : " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
		System.out.println("int   : " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
		System.out.println("long  : " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
		System.out.println("float : " + Float.MIN_VALUE + " .. " + Float.MAX_VALUE);
		System.out.println("double: " + Double.MIN_VALUE + " .. " + Double.MAX_VALUE);
		System.out.println("char  : " + (int) Character.MIN_VALUE + " .. "
				+ (int) Character.MAX_VALUE);
		// byte  : -128 .. 127
		// short : -32768 .. 32767
		// int   : -2147483648 .. 2147483647
		// long  : -9223372036854775808 .. 9223372036854775807
		// float : 1.4E-45 .. 3.4028235E38
		// double: 4.9E-324 .. 1.7976931348623157E308
		// char  : 0 .. 65535
	}

	// Overflow
	static void overflow() {
		int largest = Integer.MAX_VALUE;
		System.out.println(largest);       // 2147483647
		System.out.println(largest + 1);   // overflow! -> -2147483648
		byte number1 = 80;
		byte number2 = 50;
		byte sum = (byte) (number1 + number2);
		System.out.println(sum);           // not 130 -> -126
		long correct = (long) largest + 1;
		System.out.println(correct);       // 2147483648
	}

	// Overflow: Code Tracing
	static void overflowTrace() {
		byte b = 125;
		for (int i = 1; i <= 4; i++) {
			b++;
			System.out.println(b);  // 126 / 127 / -128 / -127
		}
	}

	public static void main(String[] args) {
		printLimits();
		overflow();
		overflowTrace();
	}
}

/* Expected output:
byte  : -128 .. 127
short : -32768 .. 32767
int   : -2147483648 .. 2147483647
long  : -9223372036854775808 .. 9223372036854775807
float : 1.4E-45 .. 3.4028235E38
double: 4.9E-324 .. 1.7976931348623157E308
char  : 0 .. 65535
2147483647
-2147483648
-126
2147483648
126
127
-128
-127
*/
