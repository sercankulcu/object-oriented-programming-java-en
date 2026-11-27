import java.util.Objects;
import java.util.Optional;

// NullPointerException and ways to work safely with null:
// Objects.requireNonNull, Optional, requireNonNullElse, a null check, "Ali".equals(str).
public class NullExamples {
	public static void main(String[] args) {
		// NullPointerException
		String str = null;
		int length = 0;
		try {
			length = str.length();
		} catch (NullPointerException e) {
			System.out.println(e);   // java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null (javac without -g does not keep the variable name)
		}

		// Working Safely with null
		try {
			Objects.requireNonNull(str, "str must not be null");
		} catch (NullPointerException e) {
			System.out.println(e);   // java.lang.NullPointerException: str must not be null
		}
		Optional<String> optionalStr = Optional.ofNullable(str);
		length = optionalStr.map(String::length).orElse(0);
		System.out.println(length);                    // 0
		String defaultValue = Objects.requireNonNullElse(str, "0");
		System.out.println(defaultValue);              // 0
		if (str != null) {
			System.out.println(str.length());
		}
		System.out.println("Ali".equals(str));         // false
	}
}

/* Expected output:
java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null
java.lang.NullPointerException: str must not be null
0
0
false
*/
