// NumberFormatException: parse methods that cannot convert text to a number;
// safeParse catches the error and returns a default value.
public class NumberFormatExamples {

	// Safe Conversion and Safe Conversion: Code Trace (the same method)
	static int safeParse(String text, int fallback) {
		try {
			return Integer.parseInt(text.trim());
		} catch (NumberFormatException e) {
			return fallback;
		}
	}

	public static void main(String[] args) {
		// NumberFormatException: each conversion in its own try
		String strNumber = "abc";
		int number;
		try {
			number = Integer.parseInt(strNumber);
		} catch (NumberFormatException e) {
			System.out.println(e);   // java.lang.NumberFormatException: For input string: "abc"
		}
		strNumber = "123abc";
		try {
			number = Integer.parseInt(strNumber);
		} catch (NumberFormatException e) {
			System.out.println(e);   // java.lang.NumberFormatException: For input string: "123abc"
		}
		String strDouble = "12.34abc";
		try {
			double doubleValue = Double.parseDouble(strDouble);
		} catch (NumberFormatException e) {
			System.out.println(e);   // java.lang.NumberFormatException: For input string: "12.34abc"
		}
		String strShort = "45xyz";
		try {
			short shortValue = Short.parseShort(strShort);
		} catch (NumberFormatException e) {
			System.out.println(e);   // java.lang.NumberFormatException: For input string: "45xyz"
		}

		System.out.println(safeParse(" 42 ", 0));      // 42
		System.out.println(safeParse("forty", 0));     // 0
		System.out.println(safeParse("10.5", -1));     // -1

		System.out.println(safeParse(" 7 ", 0));       // 7
		System.out.println(safeParse("seven", 0));     // 0
		System.out.println(safeParse("7.5", -1));      // -1
	}
}

/* Expected output:
java.lang.NumberFormatException: For input string: "abc"
java.lang.NumberFormatException: For input string: "123abc"
java.lang.NumberFormatException: For input string: "12.34abc"
java.lang.NumberFormatException: For input string: "45xyz"
42
0
-1
7
0
-1
*/
