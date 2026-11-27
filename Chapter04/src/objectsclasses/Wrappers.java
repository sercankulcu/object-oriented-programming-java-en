package objectsclasses;

// Autoboxing and unboxing: automatic conversion between int and
// Integer, and the helper methods of wrapper classes.
public class Wrappers {
	public static void main(String[] args) {
		// an int variable
		int num = 42;
		// using the Integer wrapper class
		Integer w1 = Integer.valueOf(num);
		// Autoboxing (automatic)
		Integer w2 = num;
		// Unboxing (explicit and automatic)
		int n2 = w2.intValue();
		int n3 = w2;
		System.out.println(n2 + n3);                       // 84
		System.out.println(w1.equals(w2));                 // true
		System.out.println(Integer.parseInt("123") + 1);   // 124
		System.out.println(Integer.MAX_VALUE);             // 2147483647
		System.out.println(Character.isDigit('7'));        // true
		System.out.println(Double.parseDouble("2.5") * 2); // 5.0
		Integer empty = null;      // int empty = null; does not compile
		System.out.println(empty);                         // null
	}
}

/* Expected output:
84
true
124
2147483647
true
5.0
null
*/
