// String comparison: == compares references, equals compares content; the string pool, intern,
// equals with null, startsWith/endsWith/equalsIgnoreCase/contains and compareTo.
public class StringComparison {

	// Comparing with == / The Pool: Step by Step
	static void doubleEquals() {
		String str1 = "Giresun";
		String str2 = "Giresun";
		String str3 = new String("Giresun");
		System.out.println(str1 == str2);        // true
		System.out.println(str1 == "Giresun");   // true
		System.out.println(str1 == str3);        // false
		System.out.println(str3 == "Giresun");   // false
	}

	// Comparing with equals()
	static void withEquals() {
		String str1 = "Giresun";
		String str2 = "Giresun";
		String str3 = new String("Giresun");
		System.out.println(str1.equals(str2));                 // true
		System.out.println(str1.equals("Giresun"));            // true
		System.out.println(str1.equals(str3));                 // true
		System.out.println(str3.equals("Giresun"));            // true
		System.out.println(str3.intern() == str1);             // true
		String a = "Gire";
		String b = a + "sun";  // new object
		System.out.println(b == str1);                         // false
		System.out.println(b.equals(str1));                    // true

		String answer = null;
		System.out.println("yes".equals(answer)); // false
		try {
			System.out.println(answer.equals("yes")); // exception!
		} catch (NullPointerException e) {
			System.out.println(e);
			// java.lang.NullPointerException: Cannot invoke "String.equals(Object)" because "<local5>" is null
		}
	}

	// Comparison Methods: Example
	static void comparisonMethods() {
		String s = "Giresun Üni.";
		System.out.println(s.startsWith("Gir"));                // true
		System.out.println(s.startsWith("Gır"));           // false
		System.out.println(s.endsWith("Üni."));            // true
		System.out.println(s.endsWith("Üni"));             // false
		System.out.println(s.equalsIgnoreCase("Giresun Üni."));       // true
		System.out.println(s.equalsIgnoreCase("Gıresun üni."));  // true
		System.out.println(s.equalsIgnoreCase("GIresun Uni."));            // false
		System.out.println(s.contains("Üni"));             // true
	}

	// compareTo: Dictionary Order
	static void compareTo() {
		System.out.println("egg".compareTo("apple"));           // 4
		System.out.println("apple".compareTo("egg"));           // -4
		System.out.println("egg".compareTo("egg"));             // 0
		System.out.println("Egg".compareTo("egg"));             // -32
		System.out.println("Egg".compareToIgnoreCase("egg"));   // 0
		System.out.println("do".compareTo("door"));             // -2
		System.out.println("çay".compareTo("dut"));        // 131
	}

	// compareTo: Code Tracing
	static void compareToTrace() {
		String a = "case", b = "cave";
		int r1 = a.compareTo(b);
		int r2 = "car".compareTo("cargo");
		int r3 = "Zeki".compareTo("ali");
		System.out.println(r1 + " " + r2 + " " + r3);           // -3 -2 -7
	}

	public static void main(String[] args) {
		doubleEquals();
		withEquals();
		comparisonMethods();
		compareTo();
		compareToTrace();
	}
}

/* Expected output:
true
true
false
false
true
true
true
true
true
false
true
false
java.lang.NullPointerException: Cannot invoke "String.equals(Object)" because "<local5>" is null
true
false
true
false
true
true
false
true
4
-4
0
-32
0
-2
131
-3 -2 -7
*/
